package tr.edu.sakarya.bil002.blackbox;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.service.AccountService;

/**
 * Kara kutu testleri: yalnızca docs/GEREKSINIMLER.md belgesine bakarak yazılmalıdır.
 * Kaynak kodu okumadan, girdi/çıktı davranışını test edin.
 *
 * <p>Reddedilen işlemlerde iki ayrı davranış bağımsız test edilir:
 * (1) işlemin reddedilmesi, bakiye ve durumun korunması (G-4);
 * (2) reddedilen denemenin FAILED olarak kaydedilmesi (R-2.7, R-3.8, H-02).
 * İkinci gruptaki testlerin ID'si "B" ile biter ve {@code @Tag("hata")} taşır.</p>
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceBlackBoxTest {

    private static final double TOLERANS = 0.001;
    private static final double BIRIKIMLI_BASLANGIC_BAKIYESI = 40000.0;

    @Autowired
    private AccountService accountService;

    // ============ EP TESTLERİ — Denklik Sınıfı Bölümleme ============

    // EP-01 | R-2.5, R-2.6
    @Test
    void deposit_gecerliMiktar_basarili() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP01 Musteri", "STANDARD", 1000.0);

        // Act
        accountService.deposit(hesap.getAccountNumber(), 500.0);

        // Assert
        Account guncelHesap =
                accountService.getAccount(hesap.getAccountNumber());

        assertEquals(1500.0, guncelHesap.getBalance(), TOLERANS);
        assertEquals("ACTIVE", guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());
        assertEquals("DEPOSIT", gecmis.get(0).getType().name());
        assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
        assertEquals(500.0, gecmis.get(0).getAmount(), TOLERANS);
        assertEquals(1500.0, gecmis.get(0).getBalanceAfter(), TOLERANS);
    }

    // EP-02 | R-2.2, G-4 | H-01
    @Tag("hata")
    @Test
    void deposit_sifirMiktar_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP02 Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // EP-03 | R-2.2, G-4
    @Test
    void deposit_negatifMiktar_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP03 Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -500.0));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // EP-03B | R-2.2, R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_negatifMiktar_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP03B Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -500.0));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 1000.0, -500.0);
    }

    // EP-04 | R-2.3, G-4
    @Test
    void deposit_dondurulmusHesap_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP04 Musteri", "STANDARD", 1000.0);

        accountService.freezeAccount(hesap.getAccountNumber());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));

        // Assert
        hesapKontrolu(hesap.getAccountNumber(), 1000.0, "FROZEN");
    }

    // EP-04B | R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_dondurulmusHesap_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP04B Musteri", "STANDARD", 1000.0);

        accountService.freezeAccount(hesap.getAccountNumber());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 1000.0, 500.0);
    }

    // EP-05 | R-2.3, G-4
    @Test
    void deposit_kapaliHesap_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP05 Musteri", "STANDARD", 0.0);

        accountService.closeAccount(hesap.getAccountNumber());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 0.0, "CLOSED");
    }

    // EP-05B | R-2.3, R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_kapaliHesap_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "EP05B Musteri", "STANDARD", 0.0);

        accountService.closeAccount(hesap.getAccountNumber());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 500.0));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 0.0, 500.0);
    }

    // ============ BVA TESTLERİ — Para Yatırma Sınır Değerleri ============

    // BVA-01 | R-2.2, G-4
    @Test
    void deposit_negatifBirKurus_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA01 Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -0.01));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // BVA-01B | R-2.2, R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_negatifBirKurus_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA01B Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -0.01));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 1000.0, -0.01);
    }

    // BVA-02 | R-2.2, G-4 | H-01
    @Tag("hata")
    @Test
    void deposit_sifirTL_sinirDegeri() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA02 Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // BVA-03 | R-2.2, R-2.5
    @Test
    void deposit_birKurus_minimumGecerli() {
        yatirmaSinirKontrolu("STANDARD", 0.01);
    }

    // BVA-04 | R-2.4
    @Test
    void deposit_standartMaksimumAlti() {
        yatirmaSinirKontrolu("STANDARD", 9999.99);
    }

    // BVA-05 | R-2.4
    @Test
    void deposit_standartMaksimum_10000TL() {
        yatirmaSinirKontrolu("STANDARD", 10000.0);
    }

    // BVA-06 | R-2.4, G-4
    @Test
    void deposit_standartMaksimumUstu() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA06 Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 10000.01));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // BVA-06B | R-2.4, R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_standartMaksimumUstu_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA06B Musteri", "STANDARD", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 10000.01));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 1000.0, 10000.01);
    }

    // BVA-07 | R-2.4
    @Test
    void deposit_premiumMaksimumAlti() {
        yatirmaSinirKontrolu("PREMIUM", 49999.99);
    }

    // BVA-08 | R-2.4
    @Test
    void deposit_premiumMaksimum() {
        yatirmaSinirKontrolu("PREMIUM", 50000.0);
    }

    // BVA-09 | R-2.4, G-4
    @Test
    void deposit_premiumMaksimumUstu() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA09 Musteri", "PREMIUM", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 50000.01));

        // Assert
        yatirmaRedKontrolu(hesap.getAccountNumber(), 1000.0, "ACTIVE");
    }

    // BVA-09B | R-2.4, R-2.7 | H-02
    @Tag("hata")
    @Test
    void deposit_premiumMaksimumUstu_failedKaydiOlusturulmali() {
        // Arrange
        Account hesap = accountService.createAccount(
                "BVA09B Musteri", "PREMIUM", 1000.0);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 50000.01));

        // Assert
        yatirmaFailedKayitKontrolu(
                hesap.getAccountNumber(), 1000.0, 50000.01);
    }

    // ============ BVA TESTLERİ — Para Çekme Sınır Değerleri ============

    // BVA-10 | R-3.4
    @Test
    void withdraw_bakiyeninBirKurusAlti() {
        cekmeSinirKontrolu("STANDARD", 1000.0, 999.99);
    }

    // BVA-11 | R-3.4
    @Tag("hata")
    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        cekmeSinirKontrolu("STANDARD", 1000.0, 1000.0);
    }

    // BVA-12 | R-3.4, G-4
    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        cekmeRedKontrolu("STANDARD", 1000.0, 1000.01);
    }

    // BVA-12B | R-3.4, R-3.8 | H-02
    @Tag("hata")
    @Test
    void withdraw_bakiyedenFazla_failedKaydiOlusturulmali() {
        cekmeFailedKayitKontrolu("STANDARD", 1000.0, 1000.01);
    }

    // BVA-13 | R-3.5
    @Test
    void withdraw_standartGunlukLimitAlti() {
        cekmeSinirKontrolu("STANDARD", 10000.0, 4999.99);
    }

    // BVA-14 | R-3.5
    @Test
    void withdraw_standartGunlukLimit() {
        cekmeSinirKontrolu("STANDARD", 10000.0, 5000.0);
    }

    // BVA-15 | R-3.5, G-4
    @Test
    void withdraw_standartGunlukLimitUstu() {
        cekmeRedKontrolu("STANDARD", 10000.0, 5000.01);
    }

    // BVA-15B | R-3.5, R-3.8 | H-02
    @Tag("hata")
    @Test
    void withdraw_standartGunlukLimitUstu_failedKaydiOlusturulmali() {
        cekmeFailedKayitKontrolu("STANDARD", 10000.0, 5000.01);
    }

    // BVA-16 | R-3.5
    @Test
    void withdraw_premiumGunlukLimitAlti() {
        cekmeSinirKontrolu("PREMIUM", 30000.0, 19999.99);
    }

    // BVA-17 | R-3.5
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimit() {
        cekmeSinirKontrolu("PREMIUM", 30000.0, 20000.0);
    }

    // BVA-18 | R-3.5, G-4
    @Test
    void withdraw_premiumGunlukLimitUstu() {
        cekmeRedKontrolu("PREMIUM", 30000.0, 20000.01);
    }

    // BVA-18B | R-3.5, R-3.8 | H-02
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimitUstu_failedKaydiOlusturulmali() {
        cekmeFailedKayitKontrolu("PREMIUM", 30000.0, 20000.01);
    }

    // ============ BİRİKİMLİ GÜNLÜK LİMİT TESTLERİ ============

    // BVA-19 | R-3.5
    @Test
    void withdraw_standartBirikimliLimitAlti() {
        birikimliLimitBasariKontrolu("STANDARD", 3000.0, 1999.99);
    }

    // BVA-20 | R-3.5
    @Test
    void withdraw_standartBirikimliLimitEsit() {
        birikimliLimitBasariKontrolu("STANDARD", 3000.0, 2000.0);
    }

    // BVA-21 | R-3.5, G-4
    @Test
    void withdraw_standartBirikimliLimitUstu() {
        birikimliLimitRedKontrolu("STANDARD", 3000.0, 2000.01);
    }

    // BVA-21B | R-3.5, R-3.8 | H-02
    @Tag("hata")
    @Test
    void withdraw_standartBirikimliLimitUstu_failedKaydiOlusturulmali() {
        birikimliLimitFailedKayitKontrolu("STANDARD", 3000.0, 2000.01);
    }

    // BVA-22 | R-3.5
    @Test
    void withdraw_premiumBirikimliLimitAlti() {
        birikimliLimitBasariKontrolu("PREMIUM", 12000.0, 7999.99);
    }

    // BVA-23 | R-3.5
    @Tag("hata")
    @Test
    void withdraw_premiumBirikimliLimitEsit() {
        birikimliLimitBasariKontrolu("PREMIUM", 12000.0, 8000.0);
    }

    // BVA-24 | R-3.5, G-4
    @Test
    void withdraw_premiumBirikimliLimitUstu() {
        birikimliLimitRedKontrolu("PREMIUM", 12000.0, 8000.01);
    }

    // BVA-24B | R-3.5, R-3.8 | H-02
    @Tag("hata")
    @Test
    void withdraw_premiumBirikimliLimitUstu_failedKaydiOlusturulmali() {
        birikimliLimitFailedKayitKontrolu("PREMIUM", 12000.0, 8000.01);
    }

    // ============ DURUM GEÇİŞ TESTLERİ ============

    // ST-01
    @Test
    void hesap_aktiftenDonduruldu() {
        durumGecisKontrolu(
                "ACTIVE", "FREEZE", 1000.0, "FROZEN", true);
    }

    // ST-02
    @Test
    void hesap_aktifkenDondurmaKaldirilamaz() {
        durumGecisKontrolu(
                "ACTIVE", "UNFREEZE", 1000.0, "ACTIVE", false);
    }

    // ST-03
    @Test
    void hesap_aktiftenKapali() {
        durumGecisKontrolu(
                "ACTIVE", "CLOSE", 0.0, "CLOSED", true);
    }

    // ST-04
    @Tag("hata")
    @Test
    void hesap_aktifBakiyeliHesapKapatilamaz() {
        durumGecisKontrolu(
                "ACTIVE", "CLOSE", 1000.0, "ACTIVE", false);
    }

    // ST-05
    @Tag("hata")
    @Test
    void hesap_dondurulmusHesapTekrarDondurulamaz() {
        durumGecisKontrolu(
                "FROZEN", "FREEZE", 1000.0, "FROZEN", false);
    }

    // ST-06
    @Test
    void hesap_donduruldutanAktife() {
        durumGecisKontrolu(
                "FROZEN", "UNFREEZE", 1000.0, "ACTIVE", true);
    }

    // ST-07
    @Test
    void hesap_dondurulmusHesapKapatma_bakiyeSifirsa() {
        durumGecisKontrolu(
                "FROZEN", "CLOSE", 0.0, "CLOSED", true);
    }

    // ST-08
    @Tag("hata")
    @Test
    void hesap_dondurulmusBakiyeliHesapKapatilamaz() {
        durumGecisKontrolu(
                "FROZEN", "CLOSE", 1000.0, "FROZEN", false);
    }

    // ST-09
    @Test
    void hesap_kapaliHesapDondurulamaz() {
        durumGecisKontrolu(
                "CLOSED", "FREEZE", 0.0, "CLOSED", false);
    }

    // ST-10
    @Test
    void hesap_kapaliHesapYenidenAcilamaz() {
        durumGecisKontrolu(
                "CLOSED", "UNFREEZE", 0.0, "CLOSED", false);
    }

    // ST-11
    @Test
    void hesap_kapaliHesapTekrarKapatilamaz() {
        durumGecisKontrolu(
                "CLOSED", "CLOSE", 0.0, "CLOSED", false);
    }

    // ============ KARAR TABLOSU — Transfer Kuralları ============

    // DT-01 | R-4.6, R-4.7
    @Test
    void transfer_ikisiDeAktif_basarili() {
        transferBasariKontrolu(1000.0, 500.0, 250.0);
    }

    // DT-02 | R-4.3
    @Test
    void transfer_kaynakDondurulmus_reddedilmeli() {
        transferRedKontrolu(
                "FROZEN", "ACTIVE", 1000.0, 500.0, 250.0);
    }

    // DT-03 | R-4.3
    @Tag("hata")
    @Test
    void transfer_hedefDondurulmus_reddedilmeli() {
        transferRedKontrolu(
                "ACTIVE", "FROZEN", 1000.0, 500.0, 250.0);
    }

    // DT-04 | R-4.4
    @Tag("hata")
    @Test
    void transfer_ayniHesap_reddedilmeli() {
        // Arrange
        Account hesap = accountService.createAccount(
                "DT04 Musteri", "STANDARD", 1000.0);

        String hesapNo = hesap.getAccountNumber();

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.transfer(
                        hesapNo, hesapNo, 250.0));

        // Assert
        hesapKontrolu(hesapNo, 1000.0, "ACTIVE");
    }

    // DT-05 | R-4.1
    @Test
    void transfer_sifirTutar_reddedilmeli() {
        transferRedKontrolu(
                "ACTIVE", "ACTIVE", 1000.0, 500.0, 0.0);
    }

    // DT-06 | R-4.5
    @Test
    void transfer_yetersizBakiye_reddedilmeli() {
        transferRedKontrolu(
                "ACTIVE", "ACTIVE", 1000.0, 500.0, 1000.01);
    }

    // DT-07 | R-4.5
    @Test
    void transfer_tamBakiye_basarili() {
        transferBasariKontrolu(1000.0, 500.0, 1000.0);
    }

    // DT-08 | R-4.2
    @Test
    void transfer_kaynakBulunamadi_reddedilmeli() {
        // Arrange
        Account hedef = accountService.createAccount(
                "DT08 Hedef", "STANDARD", 500.0);

        String hedefNo = hedef.getAccountNumber();
        String olmayanNo = "0000000000";

        assertEquals(false,
                accountService.findAccount(olmayanNo).isPresent());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.transfer(
                        olmayanNo, hedefNo, 250.0));

        // Assert
        hesapKontrolu(hedefNo, 500.0, "ACTIVE");
    }

    // DT-09 | R-4.2
    @Test
    void transfer_hedefBulunamadi_reddedilmeli() {
        // Arrange
        Account kaynak = accountService.createAccount(
                "DT09 Kaynak", "STANDARD", 1000.0);

        String kaynakNo = kaynak.getAccountNumber();
        String olmayanNo = "0000000000";

        assertEquals(false,
                accountService.findAccount(olmayanNo).isPresent());

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.transfer(
                        kaynakNo, olmayanNo, 250.0));

        // Assert
        hesapKontrolu(kaynakNo, 1000.0, "ACTIVE");
    }

    // DT-10 | R-4.3
    @Test
    void transfer_kaynakKapali_reddedilmeli() {
        transferRedKontrolu(
                "CLOSED", "ACTIVE", 0.0, 500.0, 250.0);
    }

    // DT-11 | R-4.3
    @Tag("hata")
    @Test
    void transfer_hedefKapali_reddedilmeli() {
        transferRedKontrolu(
                "ACTIVE", "CLOSED", 1000.0, 0.0, 250.0);
    }

    // DT-12 | R-4.1
    @Test
    void transfer_negatifTutar_reddedilmeli() {
        transferRedKontrolu(
                "ACTIVE", "ACTIVE", 1000.0, 500.0, -250.0);
    }

    // DT-13 | R-4.8
    @Test
    void transfer_gunlukCekimLimitindenFazla_basarili() {
        transferBasariKontrolu(20000.0, 500.0, 10000.0);
    }

    // DT-14 | R-4.8
    @Test
    void transfer_gunlukCekimLimitiniEtkilememeli() {
        // Arrange
        Account kaynak = accountService.createAccount(
                "DT14 Kaynak", "STANDARD", 20000.0);

        Account hedef = accountService.createAccount(
                "DT14 Hedef", "STANDARD", 500.0);

        String kaynakNo = kaynak.getAccountNumber();
        String hedefNo = hedef.getAccountNumber();

        // Act
        accountService.transfer(kaynakNo, hedefNo, 3000.0);

        // Assert
        hesapKontrolu(kaynakNo, 17000.0, "ACTIVE");
        hesapKontrolu(hedefNo, 3500.0, "ACTIVE");

        // Act
        accountService.withdraw(kaynakNo, 5000.0);

        // Assert
        hesapKontrolu(kaynakNo, 12000.0, "ACTIVE");
        hesapKontrolu(hedefNo, 3500.0, "ACTIVE");

        assertEquals(2,
                accountService.getTransactionHistory(kaynakNo).size());

        assertEquals(1,
                accountService.getTransactionHistory(hedefNo).size());
    }

    // ============ LİMİT KARAR TABLOSU ============

    // DT-15 | R-3.5, G-4
    @Test
    void limit_standartBasarisizCekimLimitiEtkilememeli() {
        basarisizCekimLimitKontrolu(
                "STANDARD", 6000.0, 5000.0);
    }

    // DT-16 | R-3.5, G-4
    @Test
    void limit_premiumBasarisizCekimLimitiEtkilememeli() {
        basarisizCekimLimitKontrolu(
                "PREMIUM", 21000.0, 19999.99);
    }

    // ============ ORTAK YARDIMCI METOTLAR ============

    private void hesapKontrolu(
            String hesapNo,
            double beklenenBakiye,
            String beklenenDurum) {

        Account hesap = accountService.getAccount(hesapNo);

        assertEquals(beklenenBakiye, hesap.getBalance(), TOLERANS);
        assertEquals(beklenenDurum, hesap.getStatus().name());
    }

    private void hesapDurumuHazirla(String hesapNo, String durum) {
        if ("FROZEN".equals(durum)) {
            accountService.freezeAccount(hesapNo);
        } else if ("CLOSED".equals(durum)) {
            accountService.closeAccount(hesapNo);
        }
    }

    /** Hesaba ait, verilen tip ve durumdaki işlem kayıtlarının sayısı. */
    private long islemSayisi(String hesapNo, String tip, String durum) {
        return accountService.getTransactionHistory(hesapNo).stream()
                .filter(t -> tip.equals(t.getType().name()))
                .filter(t -> durum.equals(t.getStatus().name()))
                .count();
    }

    /** Tip, durum, tutar ve işlem sonrası bakiyesi eşleşen kayıtların sayısı. */
    private long islemSayisi(
            String hesapNo,
            String tip,
            String durum,
            double tutar,
            double islemSonrasiBakiye) {

        return accountService.getTransactionHistory(hesapNo).stream()
                .filter(t -> tip.equals(t.getType().name()))
                .filter(t -> durum.equals(t.getStatus().name()))
                .filter(t -> Math.abs(t.getAmount() - tutar) < TOLERANS)
                .filter(t -> Math.abs(
                        t.getBalanceAfter() - islemSonrasiBakiye) < TOLERANS)
                .count();
    }

    // ============ PARA YATIRMA YARDIMCI METOTLARI ============

    /**
     * Reddedilen yatırma sonrası bakiye ve durumun korunduğunu,
     * hiçbir başarılı DEPOSIT kaydı oluşmadığını doğrular (G-4).
     * FAILED kaydı bu metotta kontrol edilmez (bkz. yatirmaFailedKayitKontrolu).
     */
    private void yatirmaRedKontrolu(
            String hesapNo,
            double beklenenBakiye,
            String beklenenDurum) {

        hesapKontrolu(hesapNo, beklenenBakiye, beklenenDurum);

        assertEquals(0L, islemSayisi(hesapNo, "DEPOSIT", "SUCCESS"));
    }

    /**
     * Reddedilen yatırma denemesi için tek bir DEPOSIT / FAILED kaydı
     * oluştuğunu doğrular (R-2.7).
     */
    private void yatirmaFailedKayitKontrolu(
            String hesapNo,
            double beklenenBakiye,
            double istenenTutar) {

        var gecmis = accountService.getTransactionHistory(hesapNo);

        assertEquals(1, gecmis.size());
        assertEquals("DEPOSIT", gecmis.get(0).getType().name());
        assertEquals("FAILED", gecmis.get(0).getStatus().name());
        assertEquals(istenenTutar, gecmis.get(0).getAmount(), TOLERANS);
        assertEquals(beklenenBakiye,
                gecmis.get(0).getBalanceAfter(), TOLERANS);
    }

    private void yatirmaSinirKontrolu(String hesapTuru, double tutar) {
        // Arrange
        double baslangicBakiyesi = 1000.0;

        Account hesap = accountService.createAccount(
                "BVA Musteri", hesapTuru, baslangicBakiyesi);

        // Act
        accountService.deposit(hesap.getAccountNumber(), tutar);

        // Assert
        Account guncelHesap =
                accountService.getAccount(hesap.getAccountNumber());

        double beklenenBakiye = baslangicBakiyesi + tutar;

        assertEquals(beklenenBakiye, guncelHesap.getBalance(), TOLERANS);
        assertEquals("ACTIVE", guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());
        assertEquals("DEPOSIT", gecmis.get(0).getType().name());
        assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
        assertEquals(tutar, gecmis.get(0).getAmount(), TOLERANS);
        assertEquals(beklenenBakiye,
                gecmis.get(0).getBalanceAfter(), TOLERANS);
    }

    // ============ PARA ÇEKME YARDIMCI METOTLARI ============

    private void cekmeSinirKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double tutar) {

        // Arrange
        Account hesap = accountService.createAccount(
                "BVA Cekme Musteri", hesapTuru, baslangicBakiyesi);

        // Act
        accountService.withdraw(hesap.getAccountNumber(), tutar);

        // Assert
        Account guncelHesap =
                accountService.getAccount(hesap.getAccountNumber());

        double beklenenBakiye = baslangicBakiyesi - tutar;

        assertEquals(beklenenBakiye, guncelHesap.getBalance(), TOLERANS);
        assertEquals("ACTIVE", guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());
        assertEquals("WITHDRAWAL", gecmis.get(0).getType().name());
        assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
        assertEquals(tutar, gecmis.get(0).getAmount(), TOLERANS);
        assertEquals(beklenenBakiye,
                gecmis.get(0).getBalanceAfter(), TOLERANS);
    }

    /**
     * Reddedilen çekim sonrası bakiye ve durumun korunduğunu,
     * hiçbir başarılı WITHDRAWAL kaydı oluşmadığını doğrular (G-4).
     * FAILED kaydı bu metotta kontrol edilmez (bkz. cekmeFailedKayitKontrolu).
     */
    private void cekmeRedKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double tutar) {

        // Arrange
        Account hesap = accountService.createAccount(
                "BVA Cekme Red Musteri", hesapTuru, baslangicBakiyesi);

        String hesapNo = hesap.getAccountNumber();

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(hesapNo, tutar));

        // Assert
        hesapKontrolu(hesapNo, baslangicBakiyesi, "ACTIVE");

        assertEquals(0L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS"));
    }

    /**
     * Reddedilen çekim denemesi için tek bir WITHDRAWAL / FAILED kaydı
     * oluştuğunu doğrular (R-3.8).
     */
    private void cekmeFailedKayitKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double tutar) {

        // Arrange
        Account hesap = accountService.createAccount(
                "BVA Cekme Failed Musteri", hesapTuru, baslangicBakiyesi);

        String hesapNo = hesap.getAccountNumber();

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(hesapNo, tutar));

        // Assert
        var gecmis = accountService.getTransactionHistory(hesapNo);

        assertEquals(1, gecmis.size());
        assertEquals("WITHDRAWAL", gecmis.get(0).getType().name());
        assertEquals("FAILED", gecmis.get(0).getStatus().name());
        assertEquals(tutar, gecmis.get(0).getAmount(), TOLERANS);
        assertEquals(baslangicBakiyesi,
                gecmis.get(0).getBalanceAfter(), TOLERANS);
    }

    // ============ BİRİKİMLİ LİMİT YARDIMCI METOTLARI ============

    /**
     * Birikimli limit senaryosunun ortak hazırlığı: hesabı açar, ilk
     * çekimi yapar ve ilk çekimin başarılı olduğunu doğrular.
     * Hesap numarasını döndürür.
     */
    private String birikimliHesapHazirla(String hesapTuru, double ilkTutar) {
        Account hesap = accountService.createAccount(
                "Birikimli Limit Musteri",
                hesapTuru,
                BIRIKIMLI_BASLANGIC_BAKIYESI);

        String hesapNo = hesap.getAccountNumber();

        accountService.withdraw(hesapNo, ilkTutar);

        assertEquals(BIRIKIMLI_BASLANGIC_BAKIYESI - ilkTutar,
                accountService.getAccount(hesapNo).getBalance(),
                TOLERANS);

        return hesapNo;
    }

    /** İki çekimin de başarılı olması gereken birikimli limit senaryosu. */
    private void birikimliLimitBasariKontrolu(
            String hesapTuru,
            double ilkTutar,
            double ikinciTutar) {

        // Arrange
        String hesapNo = birikimliHesapHazirla(hesapTuru, ilkTutar);

        // Act
        accountService.withdraw(hesapNo, ikinciTutar);

        // Assert
        double ilkCekimSonrasiBakiye =
                BIRIKIMLI_BASLANGIC_BAKIYESI - ilkTutar;
        double beklenenBakiye = ilkCekimSonrasiBakiye - ikinciTutar;

        hesapKontrolu(hesapNo, beklenenBakiye, "ACTIVE");

        assertEquals(2,
                accountService.getTransactionHistory(hesapNo).size());

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS",
                ilkTutar, ilkCekimSonrasiBakiye));

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS",
                ikinciTutar, beklenenBakiye));
    }

    /**
     * İlk çekim başarılı, ikinci çekim reddedilmeli. Bakiye ve durumun
     * ilk çekimden sonraki hâliyle korunduğunu ve ikinci çekim için başarılı
     * kayıt oluşmadığını doğrular. FAILED kaydı kontrol edilmez.
     */
    private void birikimliLimitRedKontrolu(
            String hesapTuru,
            double ilkTutar,
            double ikinciTutar) {

        // Arrange
        String hesapNo = birikimliHesapHazirla(hesapTuru, ilkTutar);

        double ilkCekimSonrasiBakiye =
                BIRIKIMLI_BASLANGIC_BAKIYESI - ilkTutar;

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(hesapNo, ikinciTutar));

        // Assert
        hesapKontrolu(hesapNo, ilkCekimSonrasiBakiye, "ACTIVE");

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS"));

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS",
                ilkTutar, ilkCekimSonrasiBakiye));
    }

    /**
     * İlk çekim başarılı, ikinci çekim reddedilmeli. Geçmişte ilk çekim
     * için SUCCESS, ikinci çekim için FAILED kaydı bulunduğunu doğrular.
     */
    private void birikimliLimitFailedKayitKontrolu(
            String hesapTuru,
            double ilkTutar,
            double ikinciTutar) {

        // Arrange
        String hesapNo = birikimliHesapHazirla(hesapTuru, ilkTutar);

        double ilkCekimSonrasiBakiye =
                BIRIKIMLI_BASLANGIC_BAKIYESI - ilkTutar;

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(hesapNo, ikinciTutar));

        // Assert
        assertEquals(2,
                accountService.getTransactionHistory(hesapNo).size());

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS",
                ilkTutar, ilkCekimSonrasiBakiye));

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "FAILED",
                ikinciTutar, ilkCekimSonrasiBakiye));
    }

    private void basarisizCekimLimitKontrolu(
            String hesapTuru,
            double gecersizTutar,
            double gecerliTutar) {

        // Arrange
        double baslangicBakiyesi = 40000.0;

        Account hesap = accountService.createAccount(
                "Limit Kontrol Musteri",
                hesapTuru,
                baslangicBakiyesi);

        String hesapNo = hesap.getAccountNumber();

        // Act: limiti aşan ilk işlem reddedilmelidir.
        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(
                        hesapNo, gecersizTutar));

        // Assert
        hesapKontrolu(hesapNo, baslangicBakiyesi, "ACTIVE");

        // Act: başarısız işlem günlük limiti tüketmemelidir.
        accountService.withdraw(hesapNo, gecerliTutar);

        // Assert
        double beklenenBakiye = baslangicBakiyesi - gecerliTutar;

        hesapKontrolu(hesapNo, beklenenBakiye, "ACTIVE");

        assertEquals(1L, islemSayisi(hesapNo, "WITHDRAWAL", "SUCCESS",
                gecerliTutar, beklenenBakiye));
    }

    // ============ TRANSFER YARDIMCI METOTLARI ============

    private void transferBasariKontrolu(
            double kaynakBakiye,
            double hedefBakiye,
            double tutar) {

        // Arrange
        Account kaynak = accountService.createAccount(
                "Transfer Kaynak", "STANDARD", kaynakBakiye);

        Account hedef = accountService.createAccount(
                "Transfer Hedef", "STANDARD", hedefBakiye);

        String kaynakNo = kaynak.getAccountNumber();
        String hedefNo = hedef.getAccountNumber();

        // Act
        accountService.transfer(kaynakNo, hedefNo, tutar);

        // Assert
        double yeniKaynakBakiye = kaynakBakiye - tutar;
        double yeniHedefBakiye = hedefBakiye + tutar;

        hesapKontrolu(kaynakNo, yeniKaynakBakiye, "ACTIVE");
        hesapKontrolu(hedefNo, yeniHedefBakiye, "ACTIVE");

        var kaynakGecmis =
                accountService.getTransactionHistory(kaynakNo);

        var hedefGecmis =
                accountService.getTransactionHistory(hedefNo);

        assertEquals(1, kaynakGecmis.size());
        assertEquals(1, hedefGecmis.size());

        assertEquals("TRANSFER",
                kaynakGecmis.get(0).getType().name());

        assertEquals("TRANSFER",
                hedefGecmis.get(0).getType().name());

        assertEquals("SUCCESS",
                kaynakGecmis.get(0).getStatus().name());

        assertEquals("SUCCESS",
                hedefGecmis.get(0).getStatus().name());

        assertEquals(yeniKaynakBakiye,
                kaynakGecmis.get(0).getBalanceAfter(), TOLERANS);

        assertEquals(yeniHedefBakiye,
                hedefGecmis.get(0).getBalanceAfter(), TOLERANS);

        double toplamBakiye =
                accountService.getAccount(kaynakNo).getBalance()
                + accountService.getAccount(hedefNo).getBalance();

        assertEquals(kaynakBakiye + hedefBakiye, toplamBakiye, TOLERANS);
    }

    private void transferRedKontrolu(
            String kaynakDurum,
            String hedefDurum,
            double kaynakBakiye,
            double hedefBakiye,
            double tutar) {

        // Arrange
        Account kaynak = accountService.createAccount(
                "Transfer Red Kaynak", "STANDARD", kaynakBakiye);

        Account hedef = accountService.createAccount(
                "Transfer Red Hedef", "STANDARD", hedefBakiye);

        String kaynakNo = kaynak.getAccountNumber();
        String hedefNo = hedef.getAccountNumber();

        hesapDurumuHazirla(kaynakNo, kaynakDurum);
        hesapDurumuHazirla(hedefNo, hedefDurum);

        hesapKontrolu(kaynakNo, kaynakBakiye, kaynakDurum);
        hesapKontrolu(hedefNo, hedefBakiye, hedefDurum);

        // Act
        assertThrows(RuntimeException.class,
                () -> accountService.transfer(
                        kaynakNo, hedefNo, tutar));

        // Assert
        hesapKontrolu(kaynakNo, kaynakBakiye, kaynakDurum);
        hesapKontrolu(hedefNo, hedefBakiye, hedefDurum);
    }

    // ============ DURUM GEÇİŞ YARDIMCI METOTLARI ============

    private void durumGecisKontrolu(
            String baslangicDurumu,
            String islem,
            double bakiye,
            String beklenenDurum,
            boolean basariliOlmali) {

        // Arrange
        Account hesap = accountService.createAccount(
                "Durum Gecis Musteri",
                "STANDARD",
                bakiye);

        String hesapNo = hesap.getAccountNumber();

        hesapDurumuHazirla(hesapNo, baslangicDurumu);

        // Başlangıç koşullarının doğrulanması
        hesapKontrolu(hesapNo, bakiye, baslangicDurumu);

        // Act: durum geçişinin uygulanması
        if (basariliOlmali) {
            durumIslemiUygula(hesapNo, islem);
        } else {
            assertThrows(RuntimeException.class,
                    () -> durumIslemiUygula(hesapNo, islem));
        }

        // Assert: son durum ve bakiye kontrolü
        hesapKontrolu(hesapNo, bakiye, beklenenDurum);
    }

    private void durumIslemiUygula(String hesapNo, String islem) {
        switch (islem) {
            case "FREEZE":
                accountService.freezeAccount(hesapNo);
                break;

            case "UNFREEZE":
                accountService.unfreezeAccount(hesapNo);
                break;

            case "CLOSE":
                accountService.closeAccount(hesapNo);
                break;

            default:
                throw new AssertionError(
                        "Bilinmeyen durum islemi: " + islem);
        }
    }

}