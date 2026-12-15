package tr.edu.sakarya.bil002.blackbox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.service.AccountService;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import tr.edu.sakarya.bil002.model.Account;
import org.junit.jupiter.api.Tag;


/**
 * Kara kutu testleri: yalnızca docs/GEREKSINIMLER.md belgesine bakarak yazılmalıdır.
 * Kaynak kodu okumadan, girdi/çıktı davranışını test edin.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceBlackBoxTest {

    @Autowired
    private AccountService accountService;

    // ===================== EP TESTLERİ — Denklik Sınıfı Bölümleme =====================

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

    assertEquals(1500.0, guncelHesap.getBalance(), 0.001);
    assertEquals("ACTIVE", guncelHesap.getStatus().name());

    var gecmis = accountService.getTransactionHistory(
            hesap.getAccountNumber());

    assertEquals(1, gecmis.size());
    assertEquals("DEPOSIT", gecmis.get(0).getType().name());
    assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
    assertEquals(500.0, gecmis.get(0).getAmount(), 0.001);
    assertEquals(1500.0, gecmis.get(0).getBalanceAfter(), 0.001);

    }

    // EP-02 | R-2.2, R-2.7, G-4 | H-01
    @Tag("hata")
    @Test
    void deposit_sifirMiktar_reddedilmeli() {

    Account hesap = accountService.createAccount(
            "EP02 Musteri", "STANDARD", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 0.0));

    yatirmaRedKontrolu(hesap.getAccountNumber(),
            1000.0, "ACTIVE", 0.0);
    }

    // EP-03 | R-2.2, R-2.7, G-4 | H-02
    @Tag("hata")
    @Test
    void deposit_negatifMiktar_reddedilmeli() {

    Account hesap = accountService.createAccount(
            "EP03 Musteri", "STANDARD", 1000.0);

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), -500.0));

    yatirmaRedKontrolu(hesap.getAccountNumber(),
            1000.0, "ACTIVE", -500.0);
    }

    // EP-04 | R-2.3, R-2.7, G-4 | H-02
    @Tag("hata")
    @Test
    void deposit_dondurulmusHesap_reddedilmeli() {
            Account hesap = accountService.createAccount(
            "EP04 Musteri", "STANDARD", 1000.0);

    accountService.freezeAccount(hesap.getAccountNumber());

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 500.0));

    yatirmaRedKontrolu(hesap.getAccountNumber(),
            1000.0, "FROZEN", 500.0);
    }
    
    // EP-05 | R-2.3, R-2.7, G-4 | H-02
    @Tag("hata")
    @Test
    void deposit_kapaliHesap_reddedilmeli() {
            Account hesap = accountService.createAccount(
            "EP05 Musteri", "STANDARD", 0.0);

    accountService.closeAccount(hesap.getAccountNumber());

    assertThrows(RuntimeException.class,
            () -> accountService.deposit(
                    hesap.getAccountNumber(), 500.0));

    yatirmaRedKontrolu(hesap.getAccountNumber(),
            0.0, "CLOSED", 500.0);
    }

    // ===================== BVA TESTLERİ — Sınır Değer Analizi =====================
        // BVA-01 | H-02
        @Tag("hata")
        @Test
        void deposit_negatifBirKurus_reddedilmeli() {
        Account hesap = accountService.createAccount(
                "BVA01 Musteri", "STANDARD", 1000.0);

        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), -0.01));

        yatirmaRedKontrolu(hesap.getAccountNumber(),
                1000.0, "ACTIVE", -0.01);
        }

        // BVA-02 | H-01
        @Tag("hata")
        @Test
        void deposit_sifirTL_sinirDegeri() {
        Account hesap = accountService.createAccount(
                "BVA02 Musteri", "STANDARD", 1000.0);

        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 0.0));

        yatirmaRedKontrolu(hesap.getAccountNumber(),
                1000.0, "ACTIVE", 0.0);
        }

        // BVA-03
        @Test
        void deposit_birKurus_minimumGecerli() {
        yatirmaSinirKontrolu("STANDARD", 0.01);
        }

        // BVA-04
        @Test
        void deposit_standartMaksimumAlti() {
        yatirmaSinirKontrolu("STANDARD", 9999.99);
        }

        // BVA-05
        @Test
        void deposit_standartMaksimum_10000TL() {
        yatirmaSinirKontrolu("STANDARD", 10000.0);
        }

        // BVA-06 | H-02
        @Tag("hata")
        @Test
        void deposit_standartMaksimumUstu() {
        Account hesap = accountService.createAccount(
                "BVA06 Musteri", "STANDARD", 1000.0);

        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 10000.01));

        yatirmaRedKontrolu(hesap.getAccountNumber(),
                1000.0, "ACTIVE", 10000.01);
        }

        // BVA-07
        @Test
        void deposit_premiumMaksimumAlti() {
        yatirmaSinirKontrolu("PREMIUM", 49999.99);
        }

        // BVA-08
        @Test
        void deposit_premiumMaksimum() {
        yatirmaSinirKontrolu("PREMIUM", 50000.0);
        }

        // BVA-09 | H-02
        @Tag("hata")
        @Test
        void deposit_premiumMaksimumUstu() {
        Account hesap = accountService.createAccount(
                "BVA09 Musteri", "PREMIUM", 1000.0);

        assertThrows(RuntimeException.class,
                () -> accountService.deposit(
                        hesap.getAccountNumber(), 50000.01));

        yatirmaRedKontrolu(hesap.getAccountNumber(),
                1000.0, "ACTIVE", 50000.01);
}



    // ===================== PARA CEKME BVA TESTLERI =====================

    // BVA-10
    @Test
    void withdraw_bakiyeninBirKurusAlti() {
        cekmeSinirKontrolu("STANDARD", 1000.0, 999.99);
    }

    // BVA-11
    @Tag("hata")
    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        cekmeSinirKontrolu("STANDARD", 1000.0, 1000.0);
    }

    // BVA-12
    @Tag("hata")
    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        cekmeRedKontrolu("STANDARD", 1000.0, 1000.01);
    }

    // BVA-13
    @Test
    void withdraw_standartGunlukLimitAlti() {
        cekmeSinirKontrolu("STANDARD", 10000.0, 4999.99);
    }

    // BVA-14
    @Test
    void withdraw_standartGunlukLimit() {
        cekmeSinirKontrolu("STANDARD", 10000.0, 5000.0);
    }

    // BVA-15
    @Tag("hata")
    @Test
    void withdraw_standartGunlukLimitUstu() {
        cekmeRedKontrolu("STANDARD", 10000.0, 5000.01);
    }

    // BVA-16
    @Test
    void withdraw_premiumGunlukLimitAlti() {
        cekmeSinirKontrolu("PREMIUM", 30000.0, 19999.99);
    }

    // BVA-17
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimit() {
        cekmeSinirKontrolu("PREMIUM", 30000.0, 20000.0);
    }

    // BVA-18
    @Tag("hata")
    @Test
    void withdraw_premiumGunlukLimitUstu() {
        cekmeRedKontrolu("PREMIUM", 30000.0, 20000.01);
    }

    // ===================== BIRIKIMLI GUNLUK LIMIT TESTLERI =====================

    // BVA-19
    @Test
    void withdraw_standartBirikimliLimitAlti() {
        birikimliLimitKontrolu("STANDARD", 3000.0, 1999.99, true);
    }

    // BVA-20
    @Test
    void withdraw_standartBirikimliLimitEsit() {
        birikimliLimitKontrolu("STANDARD", 3000.0, 2000.0, true);
    }

    // BVA-21
    @Tag("hata")
    @Test
    void withdraw_standartBirikimliLimitUstu() {
        birikimliLimitKontrolu("STANDARD", 3000.0, 2000.01, false);
    }

    // BVA-22
    @Test
    void withdraw_premiumBirikimliLimitAlti() {
        birikimliLimitKontrolu("PREMIUM", 12000.0, 7999.99, true);
    }

    // BVA-23
    @Tag("hata")
    @Test
    void withdraw_premiumBirikimliLimitEsit() {
        birikimliLimitKontrolu("PREMIUM", 12000.0, 8000.0, true);
    }

    // BVA-24
    @Tag("hata")
    @Test
    void withdraw_premiumBirikimliLimitUstu() {
        birikimliLimitKontrolu("PREMIUM", 12000.0, 8000.01, false);
    }


    // ===================== DURUM GEÇİŞ TESTLERİ =====================

    @Test
    void hesap_aktiftenDonduruldu() {
        // TODO
    }

    @Test
    void hesap_donduruldutanAktife() {
        // TODO
    }

    @Test
    void hesap_aktiftenKapali() {
        // TODO
    }

    @Test
    void hesap_kapaliHesapYenidenAcilamaz() {
        // TODO
    }

    @Test
    void hesap_dondurulmusHesapKapatma_bakiyeSifirsa() {
        // TODO
    }

    // ===================== KARAR TABLOSU — Transfer kuralları =====================

    @Test
    void transfer_ikisiDeAktif_basarili() {
        // TODO
    }

    @Test
    void transfer_kaynakDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_hedefDondurulmus_reddedilmeli() {
        // TODO
    }

    @Test
    void transfer_ayniHesap_reddedilmeli() {
        // TODO
    }


    private void yatirmaRedKontrolu(
        String hesapNo,
        double beklenenBakiye,
        String beklenenDurum,
        double istenenTutar) {

    Account guncelHesap = accountService.getAccount(hesapNo);

    assertEquals(beklenenBakiye,
            guncelHesap.getBalance(), 0.001);

    assertEquals(beklenenDurum,
            guncelHesap.getStatus().name());

    var gecmis = accountService.getTransactionHistory(hesapNo);

    assertEquals(1, gecmis.size());
    assertEquals("DEPOSIT", gecmis.get(0).getType().name());
    assertEquals("FAILED", gecmis.get(0).getStatus().name());

    assertEquals(istenenTutar,
            gecmis.get(0).getAmount(), 0.001);

    assertEquals(beklenenBakiye,
            gecmis.get(0).getBalanceAfter(), 0.001);
 }

 private void yatirmaSinirKontrolu(
        String hesapTuru, double tutar) {

    double baslangicBakiyesi = 1000.0;

    Account hesap = accountService.createAccount(
            "BVA Musteri", hesapTuru, baslangicBakiyesi);

    accountService.deposit(hesap.getAccountNumber(), tutar);

    Account guncelHesap =
            accountService.getAccount(hesap.getAccountNumber());

    double beklenenBakiye = baslangicBakiyesi + tutar;

    assertEquals(beklenenBakiye,
            guncelHesap.getBalance(), 0.001);

    assertEquals("ACTIVE", guncelHesap.getStatus().name());

    var gecmis = accountService.getTransactionHistory(
            hesap.getAccountNumber());

    assertEquals(1, gecmis.size());
    assertEquals("DEPOSIT", gecmis.get(0).getType().name());
    assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
    assertEquals(tutar, gecmis.get(0).getAmount(), 0.001);
    assertEquals(beklenenBakiye,
            gecmis.get(0).getBalanceAfter(), 0.001);
  }

    // ===================== PARA CEKME YARDIMCI METOTLARI =====================

    private void cekmeSinirKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double tutar) {

        Account hesap = accountService.createAccount(
                "BVA Cekme Musteri",
                hesapTuru,
                baslangicBakiyesi);

        accountService.withdraw(hesap.getAccountNumber(), tutar);

        Account guncelHesap =
                accountService.getAccount(hesap.getAccountNumber());

        double beklenenBakiye = baslangicBakiyesi - tutar;

        assertEquals(beklenenBakiye,
                guncelHesap.getBalance(), 0.001);

        assertEquals("ACTIVE", guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());
        assertEquals("WITHDRAWAL", gecmis.get(0).getType().name());
        assertEquals("SUCCESS", gecmis.get(0).getStatus().name());
        assertEquals(tutar, gecmis.get(0).getAmount(), 0.001);

        assertEquals(beklenenBakiye,
                gecmis.get(0).getBalanceAfter(), 0.001);
    }

    private void cekmeRedKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double tutar) {

        Account hesap = accountService.createAccount(
                "BVA Cekme Red Musteri",
                hesapTuru,
                baslangicBakiyesi);

        assertThrows(RuntimeException.class,
                () -> accountService.withdraw(
                        hesap.getAccountNumber(), tutar));

        Account guncelHesap =
                accountService.getAccount(hesap.getAccountNumber());

        assertEquals(baslangicBakiyesi,
                guncelHesap.getBalance(), 0.001);

        assertEquals("ACTIVE", guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(
                hesap.getAccountNumber());

        assertEquals(1, gecmis.size());
        assertEquals("WITHDRAWAL", gecmis.get(0).getType().name());
        assertEquals("FAILED", gecmis.get(0).getStatus().name());
        assertEquals(tutar, gecmis.get(0).getAmount(), 0.001);

        assertEquals(baslangicBakiyesi,
                gecmis.get(0).getBalanceAfter(), 0.001);
    }

        private void birikimliLimitKontrolu(
            String hesapTuru,
            double ilkTutar,
            double ikinciTutar,
            boolean basariliOlmali) {

        double baslangicBakiyesi = 40000.0;

        Account hesap = accountService.createAccount(
                "Birikimli Limit Musteri",
                hesapTuru,
                baslangicBakiyesi);

        String hesapNo = hesap.getAccountNumber();

        accountService.withdraw(hesapNo, ilkTutar);

        assertEquals(baslangicBakiyesi - ilkTutar,
                accountService.getAccount(hesapNo).getBalance(),
                0.001);

        double beklenenBakiye;
        String beklenenIslemDurumu;

        if (basariliOlmali) {

            accountService.withdraw(hesapNo, ikinciTutar);

            beklenenBakiye =
                    baslangicBakiyesi - ilkTutar - ikinciTutar;

            beklenenIslemDurumu = "SUCCESS";

        } else {

            assertThrows(RuntimeException.class,
                    () -> accountService.withdraw(
                            hesapNo, ikinciTutar));

            beklenenBakiye = baslangicBakiyesi - ilkTutar;

            beklenenIslemDurumu = "FAILED";
        }

        Account guncelHesap = accountService.getAccount(hesapNo);

        assertEquals(beklenenBakiye,
                guncelHesap.getBalance(), 0.001);

        assertEquals("ACTIVE",
                guncelHesap.getStatus().name());

        var gecmis = accountService.getTransactionHistory(hesapNo);

        assertEquals(2, gecmis.size());

        long ilkIslemSayisi = gecmis.stream()
                .filter(t -> "WITHDRAWAL".equals(t.getType().name()))
                .filter(t -> "SUCCESS".equals(t.getStatus().name()))
                .filter(t -> Math.abs(t.getAmount() - ilkTutar) < 0.001)
                .count();

        assertEquals(1L, ilkIslemSayisi);

        long ikinciIslemSayisi = gecmis.stream()
                .filter(t -> "WITHDRAWAL".equals(t.getType().name()))
                .filter(t -> beklenenIslemDurumu.equals(
                        t.getStatus().name()))
                .filter(t -> Math.abs(t.getAmount() - ikinciTutar) < 0.001)
                .filter(t -> Math.abs(
                        t.getBalanceAfter() - beklenenBakiye) < 0.001)
                .count();

        assertEquals(1L, ikinciIslemSayisi);
    }

}
