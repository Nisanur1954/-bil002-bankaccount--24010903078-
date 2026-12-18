package tr.edu.sakarya.bil002.integration;

import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.matchesPattern;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.http.MediaType;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

/**
 * Entegrasyon testleri: HTTP katmanından veritabanına kadar tüm akışı test edin.
 * Endpoint ve durum kodları için docs/API.md belgesine bakın.
 *
 * <p>Her test kendi hesaplarını POST /api/accounts ile oluşturur; testler birbirinden ve çalışma sırasından
 * bağımsızdır. Kasıtlı bir hatayı yakalayan testler {@code @Tag("hata")} taşır ve gereksinimdeki doğru
 * davranışı bekler.</p>
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class AccountControllerIntegrationTest {

    private static final double TOLERANS = 0.001;

    /** Hesap numaraları 0 ile başlamaz; bu numara hiçbir koşulda mevcut olamaz. */
    private static final String OLMAYAN_HESAP_NO = "0000000000";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ============ Hesap oluşturma ve sorgulama ============

    // API-01
    @Test
    void createAccount_gecerliIstek_201Donmeli() throws Exception {
        String ad = benzersizAd("Standard");

        ResultActions sonuc = hesapOlusturmaIstegi(hesapGovdesi(ad, "STANDARD", 1000.0));

        hesapYanitiniDogrula(sonuc.andExpect(status().isCreated()), ad, "STANDARD", 1000.0);
    }

    // API-02
    @Test
    void createAccount_premiumHesap_201Donmeli() throws Exception {
        String ad = benzersizAd("Premium");

        ResultActions sonuc = hesapOlusturmaIstegi(hesapGovdesi(ad, "PREMIUM", 2500.0));

        hesapYanitiniDogrula(sonuc.andExpect(status().isCreated()), ad, "PREMIUM", 2500.0);
    }

    // API-03
    @Test
    void createAccount_bosMusteriAdi_400Donmeli() throws Exception {
        ResultActions sonuc = hesapOlusturmaIstegi(hesapGovdesi("", "STANDARD", 100.0));

        hataGovdesiniDogrula(sonuc, HttpStatus.BAD_REQUEST, "/api/accounts");
    }

    // API-04
    @Test
    void createAccount_gecersizHesapTuru_400Donmeli() throws Exception {
        ResultActions sonuc = hesapOlusturmaIstegi(hesapGovdesi(benzersizAd("Gecersiz"), "GOLD", 100.0));

        hataGovdesiniDogrula(sonuc, HttpStatus.BAD_REQUEST, "/api/accounts");
    }

    // API-05 | R-1.4 | H-09
    @Tag("hata")
    @Test
    void createAccount_negatifBaslangicBakiyesi_400Donmeli() throws Exception {
        ResultActions sonuc = hesapOlusturmaIstegi(hesapGovdesi(benzersizAd("Negatif"), "STANDARD", -100.0));

        hataGovdesiniDogrula(sonuc, HttpStatus.BAD_REQUEST, "/api/accounts");
    }

    // API-06
    @Test
    void createAccount_bozukJson_400Donmeli() throws Exception {
        ResultActions sonuc = hesapOlusturmaIstegi("{\"ownerName\": \"Bozuk\", \"accountType\": ");

        hataGovdesiniDogrula(sonuc, HttpStatus.BAD_REQUEST, "/api/accounts");
    }

    // API-07
    @Test
    void getAllAccounts_hesaplarListelenmeli_200Donmeli() throws Exception {
        String birinci = hesapOlustur(benzersizAd("Liste1"), "STANDARD", 100.0);
        String ikinci = hesapOlustur(benzersizAd("Liste2"), "PREMIUM", 200.0);

        mockMvc.perform(get("/api/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].accountNumber", hasItem(birinci)))
                .andExpect(jsonPath("$[*].accountNumber", hasItem(ikinci)));
    }

    // API-08
    @Test
    void getAllAccounts_sahipFiltresi_200Donmeli() throws Exception {
        String belirtec = "Filtre" + UUID.randomUUID().toString().replace("-", "");
        String hedefNo = hesapOlustur(belirtec + " Yilmaz", "STANDARD", 100.0);
        hesapOlustur(benzersizAd("Diger"), "STANDARD", 100.0);

        mockMvc.perform(get("/api/accounts").param("owner", belirtec))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].accountNumber").value(hedefNo))
                .andExpect(jsonPath("$[0].ownerName").value(belirtec + " Yilmaz"));
    }

    // API-09
    @Test
    void getAccount_mevcutHesap_200Donmeli() throws Exception {
        String ad = benzersizAd("Sorgu");
        String no = hesapOlustur(ad, "PREMIUM", 750.0);

        hesapYanitiniDogrula(hesapGetir(no).andExpect(status().isOk()), ad, "PREMIUM", 750.0)
                .andExpect(jsonPath("$.accountNumber").value(no));
    }

    // API-10 | R-10.2 | H-13 (hata adayı)
    @Tag("hata")
    @Test
    void getAccount_bulunamayan_404Donmeli() throws Exception {
        ResultActions sonuc = hesapGetir(OLMAYAN_HESAP_NO);

        hataGovdesiniDogrula(sonuc, HttpStatus.NOT_FOUND, "/api/accounts/" + OLMAYAN_HESAP_NO);
    }

    // ============ Para yatırma ============

    // API-11
    @Test
    void deposit_aktifHesap_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Yatirma"), "STANDARD", 1000.0);

        yatirmaIstegi(no, tutarGovdesi(500.0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.balance", closeTo(1500.0, TOLERANS)))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        hesabiDogrula(no, 1500.0, "ACTIVE");
    }

    // API-12
    @Test
    void deposit_negatifMiktar_400Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("YatirmaNegatif"), "STANDARD", 1000.0);

        hataGovdesiniDogrula(yatirmaIstegi(no, tutarGovdesi(-50.0)), HttpStatus.BAD_REQUEST,
                "/api/accounts/" + no + "/deposit");

        hesabiDogrula(no, 1000.0, "ACTIVE");
    }

    // API-13 | R-2.2 | H-01
    @Tag("hata")
    @Test
    void deposit_sifirMiktar_400Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("YatirmaSifir"), "STANDARD", 1000.0);

        hataGovdesiniDogrula(yatirmaIstegi(no, tutarGovdesi(0.0)), HttpStatus.BAD_REQUEST,
                "/api/accounts/" + no + "/deposit");

        hesabiDogrula(no, 1000.0, "ACTIVE");
    }

    // API-14
    @Test
    void deposit_amountAlaniEksik_400Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("YatirmaEksik"), "STANDARD", 1000.0);

        hataGovdesiniDogrula(yatirmaIstegi(no, "{}"), HttpStatus.BAD_REQUEST, "/api/accounts/" + no + "/deposit");

        hesabiDogrula(no, 1000.0, "ACTIVE");
    }

    // API-15
    @Test
    void deposit_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(yatirmaIstegi(OLMAYAN_HESAP_NO, tutarGovdesi(100.0)), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/deposit");
    }

    // API-16
    @Test
    void deposit_dondurulmusHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("YatirmaDonuk"), "STANDARD", 1000.0);
        islemYap(no, "freeze");

        hataGovdesiniDogrula(yatirmaIstegi(no, tutarGovdesi(100.0)), HttpStatus.CONFLICT,
                "/api/accounts/" + no + "/deposit");

        hesabiDogrula(no, 1000.0, "FROZEN");
    }

    // API-17
    @Test
    void deposit_limitAsimi_422Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("YatirmaLimit"), "STANDARD", 100.0);

        hataGovdesiniDogrula(yatirmaIstegi(no, tutarGovdesi(10000.01)), HttpStatus.UNPROCESSABLE_ENTITY,
                "/api/accounts/" + no + "/deposit");

        hesabiDogrula(no, 100.0, "ACTIVE");
    }

    // ============ Para çekme ============

    // API-18
    @Test
    void withdraw_gecerliMiktar_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Cekme"), "STANDARD", 1000.0);

        cekmeIstegi(no, tutarGovdesi(300.0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.balance", closeTo(700.0, TOLERANS)))
                .andExpect(jsonPath("$.status").value("ACTIVE"));

        hesabiDogrula(no, 700.0, "ACTIVE");
    }

    // API-19
    @Test
    void withdraw_negatifMiktar_400Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("CekmeNegatif"), "STANDARD", 1000.0);

        hataGovdesiniDogrula(cekmeIstegi(no, tutarGovdesi(-50.0)), HttpStatus.BAD_REQUEST,
                "/api/accounts/" + no + "/withdraw");

        hesabiDogrula(no, 1000.0, "ACTIVE");
    }

    // API-20
    @Test
    void withdraw_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(cekmeIstegi(OLMAYAN_HESAP_NO, tutarGovdesi(100.0)), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/withdraw");
    }

    // API-21 | R-3.3 | H-10
    @Tag("hata")
    @Test
    void withdraw_dondurulmusHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("CekmeDonuk"), "STANDARD", 1000.0);
        islemYap(no, "freeze");

        hataGovdesiniDogrula(cekmeIstegi(no, tutarGovdesi(100.0)), HttpStatus.CONFLICT,
                "/api/accounts/" + no + "/withdraw");

        hesabiDogrula(no, 1000.0, "FROZEN");
    }

    // API-22 | R-3.3 | H-10
    @Tag("hata")
    @Test
    void withdraw_kapaliHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("CekmeKapali"), "STANDARD", 0.0);
        islemYap(no, "close");

        hataGovdesiniDogrula(cekmeIstegi(no, tutarGovdesi(100.0)), HttpStatus.CONFLICT,
                "/api/accounts/" + no + "/withdraw");

        hesabiDogrula(no, 0.0, "CLOSED");
    }

    // API-23
    @Test
    void withdraw_yetersizBakiye_422Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("CekmeYetersiz"), "STANDARD", 100.0);

        hataGovdesiniDogrula(cekmeIstegi(no, tutarGovdesi(500.0)), HttpStatus.UNPROCESSABLE_ENTITY,
                "/api/accounts/" + no + "/withdraw");

        hesabiDogrula(no, 100.0, "ACTIVE");
    }

    // API-24
    @Test
    void withdraw_gunlukLimitAsimi_422Donmeli() throws Exception {
        // Bakiye yeterli tutulur; red yalnızca günlük limitten (STANDARD 5.000 TL) kaynaklanmalıdır.
        String no = hesapOlustur(benzersizAd("CekmeLimit"), "STANDARD", 9000.0);
        cekmeIstegi(no, tutarGovdesi(3000.0)).andExpect(status().isOk());

        hataGovdesiniDogrula(cekmeIstegi(no, tutarGovdesi(2500.0)), HttpStatus.UNPROCESSABLE_ENTITY,
                "/api/accounts/" + no + "/withdraw");

        hesabiDogrula(no, 6000.0, "ACTIVE");
    }

    // API-25 | R-3.4 | H-03
    @Tag("hata")
    @Test
    void withdraw_bakiyeninTamami_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("CekmeTamami"), "STANDARD", 500.0);

        cekmeIstegi(no, tutarGovdesi(500.0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance", closeTo(0.0, TOLERANS)));

        hesabiDogrula(no, 0.0, "ACTIVE");
    }

    // API-26 | R-3.5 | H-04
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimitineEsit_200Donmeli() throws Exception {
        // Bakiye limitten yüksek tutulur; yetersiz bakiye limit kontrolünü maskelememelidir.
        String no = hesapOlustur(benzersizAd("CekmePremium"), "PREMIUM", 30000.0);

        cekmeIstegi(no, tutarGovdesi(20000.0))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance", closeTo(10000.0, TOLERANS)));

        hesabiDogrula(no, 10000.0, "ACTIVE");
    }

    // ============ Hesap durumu ============

    // API-27
    @Test
    void freeze_aktifHesap_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Dondur"), "STANDARD", 500.0);

        islemIstegi(no, "freeze")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.status").value("FROZEN"))
                .andExpect(jsonPath("$.balance", closeTo(500.0, TOLERANS)));

        hesabiDogrula(no, 500.0, "FROZEN");
    }

    // API-28
    @Test
    void freeze_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(islemIstegi(OLMAYAN_HESAP_NO, "freeze"), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/freeze");
    }

    // API-29 | R-5.1 | H-08
    @Tag("hata")
    @Test
    void freeze_dondurulmusHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("TekrarDondur"), "STANDARD", 400.0);
        islemYap(no, "freeze");

        hataGovdesiniDogrula(islemIstegi(no, "freeze"), HttpStatus.CONFLICT, "/api/accounts/" + no + "/freeze");

        hesabiDogrula(no, 400.0, "FROZEN");
    }

    // API-30
    @Test
    void unfreeze_dondurulmusHesap_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Coz"), "STANDARD", 400.0);
        islemYap(no, "freeze");

        islemIstegi(no, "unfreeze")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance", closeTo(400.0, TOLERANS)));

        hesabiDogrula(no, 400.0, "ACTIVE");
    }

    // API-31
    @Test
    void unfreeze_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(islemIstegi(OLMAYAN_HESAP_NO, "unfreeze"), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/unfreeze");
    }

    // API-32
    @Test
    void unfreeze_aktifHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("TekrarCoz"), "STANDARD", 300.0);

        hataGovdesiniDogrula(islemIstegi(no, "unfreeze"), HttpStatus.CONFLICT,
                "/api/accounts/" + no + "/unfreeze");

        hesabiDogrula(no, 300.0, "ACTIVE");
    }

    // API-33
    @Test
    void close_sifirBakiyeliHesap_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Kapat"), "STANDARD", 0.0);

        islemIstegi(no, "close")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.status").value("CLOSED"))
                .andExpect(jsonPath("$.balance", closeTo(0.0, TOLERANS)));

        hesabiDogrula(no, 0.0, "CLOSED");
    }

    // API-34
    @Test
    void close_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(islemIstegi(OLMAYAN_HESAP_NO, "close"), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/close");
    }

    // API-35 | R-7.2 | H-07
    @Tag("hata")
    @Test
    void close_bakiyeliHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("KapatBakiyeli"), "STANDARD", 250.0);

        hataGovdesiniDogrula(islemIstegi(no, "close"), HttpStatus.CONFLICT, "/api/accounts/" + no + "/close");

        hesabiDogrula(no, 250.0, "ACTIVE");
    }

    // API-36
    @Test
    void close_kapaliHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("TekrarKapat"), "STANDARD", 0.0);
        islemYap(no, "close");

        hataGovdesiniDogrula(islemIstegi(no, "close"), HttpStatus.CONFLICT, "/api/accounts/" + no + "/close");

        hesabiDogrula(no, 0.0, "CLOSED");
    }

    // ============ Faiz ============

    // API-37
    @Test
    void interest_standardHesap_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Faiz"), "STANDARD", 1200.0);

        islemIstegi(no, "interest")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accountNumber").value(no))
                .andExpect(jsonPath("$.balance", closeTo(1203.0, TOLERANS)));

        hesabiDogrula(no, 1203.0, "ACTIVE");
    }

    // API-38 | R-8.3 | H-11
    @Tag("hata")
    @Test
    void interest_kurusHassasiyeti_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("FaizKurus"), "STANDARD", 1000.0);

        islemIstegi(no, "interest")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance", closeTo(1002.50, TOLERANS)));

        hesabiDogrula(no, 1002.50, "ACTIVE");
    }

    // API-39
    @Test
    void interest_bulunmayanHesap_404Donmeli() throws Exception {
        hataGovdesiniDogrula(islemIstegi(OLMAYAN_HESAP_NO, "interest"), HttpStatus.NOT_FOUND,
                "/api/accounts/" + OLMAYAN_HESAP_NO + "/interest");
    }

    // API-40
    @Test
    void interest_dondurulmusHesap_409Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("FaizDonuk"), "STANDARD", 1000.0);
        islemYap(no, "freeze");

        hataGovdesiniDogrula(islemIstegi(no, "interest"), HttpStatus.CONFLICT,
                "/api/accounts/" + no + "/interest");

        hesabiDogrula(no, 1000.0, "FROZEN");
    }

    // ============ İşlem geçmişi ============

    // API-50
    @Test
    void getTransactions_mevcutGecmis_200Donmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("Gecmis"), "STANDARD", 1000.0);
        yatirmaIstegi(no, tutarGovdesi(500.0)).andExpect(status().isOk());
        cekmeIstegi(no, tutarGovdesi(200.0)).andExpect(status().isOk());

        mockMvc.perform(get("/api/accounts/{no}/transactions", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].accountNumber").value(no))
                .andExpect(jsonPath("$[0].type").value("WITHDRAWAL"))
                .andExpect(jsonPath("$[0].amount", closeTo(200.0, TOLERANS)))
                .andExpect(jsonPath("$[0].balanceAfter", closeTo(1300.0, TOLERANS)))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"))
                .andExpect(jsonPath("$[1].accountNumber").value(no))
                .andExpect(jsonPath("$[1].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[1].amount", closeTo(500.0, TOLERANS)))
                .andExpect(jsonPath("$[1].balanceAfter", closeTo(1500.0, TOLERANS)))
                .andExpect(jsonPath("$[1].status").value("SUCCESS"));
    }

    // API-51
    @Test
    void getTransactions_islemsizHesap_bosListeDonmeli() throws Exception {
        String no = hesapOlustur(benzersizAd("GecmisBos"), "STANDARD", 100.0);

        mockMvc.perform(get("/api/accounts/{no}/transactions", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    // API-52
    @Test
    void getTransactions_bulunmayanHesap_404Donmeli() throws Exception {
        ResultActions sonuc = mockMvc.perform(get("/api/accounts/{no}/transactions", OLMAYAN_HESAP_NO));

        hataGovdesiniDogrula(sonuc, HttpStatus.NOT_FOUND, "/api/accounts/" + OLMAYAN_HESAP_NO + "/transactions");
    }

    // ============ Yardımcı metotlar ============

    private String benzersizAd(String onEk) {
        return onEk + "-" + UUID.randomUUID();
    }

    private String json(Object govde) throws Exception {
        return govde instanceof String ? (String) govde : objectMapper.writeValueAsString(govde);
    }

    private Map<String, Object> hesapGovdesi(String ad, String tur, double bakiye) {
        return Map.of("ownerName", ad, "accountType", tur, "initialBalance", bakiye);
    }

    private Map<String, Object> tutarGovdesi(double tutar) {
        return Map.of("amount", tutar);
    }

    private ResultActions hesapOlusturmaIstegi(Object govde) throws Exception {
        return mockMvc.perform(post("/api/accounts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json(govde)));
    }

    private ResultActions yatirmaIstegi(String no, Object govde) throws Exception {
        return mockMvc.perform(post("/api/accounts/{no}/deposit", no)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json(govde)));
    }

    private ResultActions cekmeIstegi(String no, Object govde) throws Exception {
        return mockMvc.perform(post("/api/accounts/{no}/withdraw", no)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json(govde)));
    }

    /** freeze, unfreeze, close veya interest: gövdesiz POST isteği. */
    private ResultActions islemIstegi(String no, String islem) throws Exception {
        return mockMvc.perform(post("/api/accounts/{no}/{islem}", no, islem));
    }

    private ResultActions hesapGetir(String no) throws Exception {
        return mockMvc.perform(get("/api/accounts/{no}", no));
    }

    /** Hazırlık adımı: işlemin başarılı olduğunu doğrular. */
    private void islemYap(String no, String islem) throws Exception {
        islemIstegi(no, islem).andExpect(status().isOk());
    }

    /** Hazırlık adımı: hesabı API üzerinden açar ve numarasını döndürür. */
    private String hesapOlustur(String ad, String tur, double bakiye) throws Exception {
        String yanit = hesapOlusturmaIstegi(hesapGovdesi(ad, tur, bakiye))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        return JsonPath.read(yanit, "$.accountNumber");
    }

    private ResultActions hesapYanitiniDogrula(ResultActions sonuc, String ad, String tur, double bakiye)
            throws Exception {
        return sonuc
                .andExpect(jsonPath("$.accountNumber", matchesPattern("[1-9][0-9]{9}")))
                .andExpect(jsonPath("$.ownerName").value(ad))
                .andExpect(jsonPath("$.accountType").value(tur))
                .andExpect(jsonPath("$.status").value("ACTIVE"))
                .andExpect(jsonPath("$.balance", closeTo(bakiye, TOLERANS)));
    }

    /** Hesabın güncel bakiyesini ve durumunu GET isteğiyle doğrular. */
    private void hesabiDogrula(String no, double bakiye, String durum) throws Exception {
        hesapGetir(no)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance", closeTo(bakiye, TOLERANS)))
                .andExpect(jsonPath("$.status").value(durum));
    }

    /** Hata yanıtının durum kodunu ve ApiError alanlarını doğrular; mesaj metnine bağımlı değildir. */
    private void hataGovdesiniDogrula(ResultActions sonuc, HttpStatus beklenen, String yol) throws Exception {
        sonuc.andExpect(status().is(beklenen.value()))
                .andExpect(jsonPath("$.timestamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(beklenen.value()))
                .andExpect(jsonPath("$.error").value(beklenen.getReasonPhrase()))
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.path").value(yol));
    }

    @Test
    void getAllAccounts_desteklenmeyenFormat_406Donmeli() throws Exception {
        mockMvc.perform(get("/api/accounts")
                .accept(MediaType.APPLICATION_XML))
                .andExpect(status().isNotAcceptable());
    }
}
