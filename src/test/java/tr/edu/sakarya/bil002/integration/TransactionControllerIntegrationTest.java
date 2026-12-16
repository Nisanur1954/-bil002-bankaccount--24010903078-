package tr.edu.sakarya.bil002.integration;

import static org.hamcrest.Matchers.closeTo;
import static org.hamcrest.Matchers.hasSize;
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

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.JsonPath;

/**
 * TransactionController entegrasyon testleri: transfer ve alternatif işlem geçmişi endpoint'i.
 * Endpoint ve durum kodları için docs/API.md belgesine bakın.
 *
 * <p>Her test kendi hesaplarını POST /api/accounts ile oluşturur; testler birbirinden ve çalışma sırasından
 * bağımsızdır. Kasıtlı bir hatayı yakalayan testler {@code @Tag("hata")} taşır ve gereksinimdeki doğru
 * davranışı bekler.</p>
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class TransactionControllerIntegrationTest {

    private static final double TOLERANS = 0.001;
    private static final String TRANSFER_YOLU = "/api/transactions/transfer";

    /** Hesap numaraları 0 ile başlamaz; bu numara hiçbir koşulda mevcut olamaz. */
    private static final String OLMAYAN_HESAP_NO = "0000000000";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    // ============ Transfer ============

    // API-41
    @Test
    void transfer_ikiAktifHesap_200Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);
        String hedef = hesapOlustur("Hedef", 200.0);

        transferIstegi(kaynak, hedef, 300.0)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.fromAccount").value(kaynak))
                .andExpect(jsonPath("$.toAccount").value(hedef))
                .andExpect(jsonPath("$.amount", closeTo(300.0, TOLERANS)));

        hesabiDogrula(kaynak, 700.0, "ACTIVE");
        hesabiDogrula(hedef, 500.0, "ACTIVE");
    }

    // API-42
    @Test
    void transfer_negatifTutar_400Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);
        String hedef = hesapOlustur("Hedef", 200.0);

        hataGovdesiniDogrula(transferIstegi(kaynak, hedef, -50.0), HttpStatus.BAD_REQUEST);

        hesabiDogrula(kaynak, 1000.0, "ACTIVE");
        hesabiDogrula(hedef, 200.0, "ACTIVE");
    }

    // API-43 | R-4.4 | H-06
    @Tag("hata")
    @Test
    void transfer_ayniHesap_400Donmeli() throws Exception {
        String hesap = hesapOlustur("Kendine", 1000.0);

        hataGovdesiniDogrula(transferIstegi(hesap, hesap, 100.0), HttpStatus.BAD_REQUEST);

        hesabiDogrula(hesap, 1000.0, "ACTIVE");
    }

    // API-44
    @Test
    void transfer_hedefHesapAlaniEksik_400Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);

        hataGovdesiniDogrula(transferIstegi(Map.of("fromAccount", kaynak, "amount", 100.0)),
                HttpStatus.BAD_REQUEST);

        hesabiDogrula(kaynak, 1000.0, "ACTIVE");
    }

    // API-45
    @Test
    void transfer_bulunmayanHedefHesap_404Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);

        hataGovdesiniDogrula(transferIstegi(kaynak, OLMAYAN_HESAP_NO, 100.0), HttpStatus.NOT_FOUND);

        hesabiDogrula(kaynak, 1000.0, "ACTIVE");
    }

    // API-46
    @Test
    void transfer_dondurulmusKaynakHesap_409Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);
        String hedef = hesapOlustur("Hedef", 200.0);
        islemYap(kaynak, "freeze");

        hataGovdesiniDogrula(transferIstegi(kaynak, hedef, 300.0), HttpStatus.CONFLICT);

        hesabiDogrula(kaynak, 1000.0, "FROZEN");
        hesabiDogrula(hedef, 200.0, "ACTIVE");
    }

    // API-47 | R-4.3 | H-05
    @Tag("hata")
    @Test
    void transfer_dondurulmusHedefHesap_409Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);
        String hedef = hesapOlustur("Hedef", 200.0);
        islemYap(hedef, "freeze");

        hataGovdesiniDogrula(transferIstegi(kaynak, hedef, 300.0), HttpStatus.CONFLICT);

        hesabiDogrula(kaynak, 1000.0, "ACTIVE");
        hesabiDogrula(hedef, 200.0, "FROZEN");
    }

    // API-48 | R-4.3 | H-05
    @Tag("hata")
    @Test
    void transfer_kapaliHedefHesap_409Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 1000.0);
        String hedef = hesapOlustur("Hedef", 0.0);
        islemYap(hedef, "close");

        hataGovdesiniDogrula(transferIstegi(kaynak, hedef, 300.0), HttpStatus.CONFLICT);

        hesabiDogrula(kaynak, 1000.0, "ACTIVE");
        hesabiDogrula(hedef, 0.0, "CLOSED");
    }

    // API-49
    @Test
    void transfer_yetersizBakiye_422Donmeli() throws Exception {
        String kaynak = hesapOlustur("Kaynak", 100.0);
        String hedef = hesapOlustur("Hedef", 200.0);

        hataGovdesiniDogrula(transferIstegi(kaynak, hedef, 500.0), HttpStatus.UNPROCESSABLE_ENTITY);

        hesabiDogrula(kaynak, 100.0, "ACTIVE");
        hesabiDogrula(hedef, 200.0, "ACTIVE");
    }

    // ============ İşlem geçmişi (alternatif endpoint) ============

    // API-53
    @Test
    void getHistory_mevcutGecmis_200Donmeli() throws Exception {
        String no = hesapOlustur("Gecmis", 1000.0);
        mockMvc.perform(post("/api/accounts/{no}/deposit", no)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(Map.of("amount", 500.0))))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/transactions/{no}", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].accountNumber").value(no))
                .andExpect(jsonPath("$[0].type").value("DEPOSIT"))
                .andExpect(jsonPath("$[0].amount", closeTo(500.0, TOLERANS)))
                .andExpect(jsonPath("$[0].balanceAfter", closeTo(1500.0, TOLERANS)))
                .andExpect(jsonPath("$[0].status").value("SUCCESS"));
    }

    // API-54
    @Test
    void getHistory_bulunmayanHesap_404Donmeli() throws Exception {
        ResultActions sonuc = mockMvc.perform(get("/api/transactions/{no}", OLMAYAN_HESAP_NO));

        sonuc.andExpect(status().isNotFound())
                .andExpect(jsonPath("$.timestamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.error").value(HttpStatus.NOT_FOUND.getReasonPhrase()))
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.path").value("/api/transactions/" + OLMAYAN_HESAP_NO));
    }

    // ============ Yardımcı metotlar ============

    private String json(Object govde) throws Exception {
        return objectMapper.writeValueAsString(govde);
    }

    private ResultActions transferIstegi(String kaynak, String hedef, double tutar) throws Exception {
        return transferIstegi(Map.of("fromAccount", kaynak, "toAccount", hedef, "amount", tutar));
    }

    private ResultActions transferIstegi(Map<String, Object> govde) throws Exception {
        return mockMvc.perform(post(TRANSFER_YOLU)
                .contentType(MediaType.APPLICATION_JSON)
                .content(json(govde)));
    }

    /** Hazırlık adımı: hesabı API üzerinden açar ve numarasını döndürür. */
    private String hesapOlustur(String onEk, double bakiye) throws Exception {
        Map<String, Object> govde = Map.of(
                "ownerName", onEk + "-" + UUID.randomUUID(),
                "accountType", "STANDARD",
                "initialBalance", bakiye);
        String yanit = mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(govde)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8);
        return JsonPath.read(yanit, "$.accountNumber");
    }

    /** Hazırlık adımı: freeze veya close işleminin başarılı olduğunu doğrular. */
    private void islemYap(String no, String islem) throws Exception {
        mockMvc.perform(post("/api/accounts/{no}/{islem}", no, islem)).andExpect(status().isOk());
    }

    /** Hesabın güncel bakiyesini ve durumunu GET isteğiyle doğrular. */
    private void hesabiDogrula(String no, double bakiye, String durum) throws Exception {
        mockMvc.perform(get("/api/accounts/{no}", no))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.balance", closeTo(bakiye, TOLERANS)))
                .andExpect(jsonPath("$.status").value(durum));
    }

    /** Hata yanıtının durum kodunu ve ApiError alanlarını doğrular; mesaj metnine bağımlı değildir. */
    private void hataGovdesiniDogrula(ResultActions sonuc, HttpStatus beklenen) throws Exception {
        sonuc.andExpect(status().is(beklenen.value()))
                .andExpect(jsonPath("$.timestamp").isNotEmpty())
                .andExpect(jsonPath("$.status").value(beklenen.value()))
                .andExpect(jsonPath("$.error").value(beklenen.getReasonPhrase()))
                .andExpect(jsonPath("$.message").isNotEmpty())
                .andExpect(jsonPath("$.path").value(TRANSFER_YOLU));
    }
}
