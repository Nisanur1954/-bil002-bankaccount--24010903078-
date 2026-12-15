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

    @Test
    void deposit_sifirTL_sinirDegeri() {
        // TODO
    }

    @Test
    void deposit_birKurus_minimumGecerli() {
        // TODO
    }

    @Test
    void deposit_standartMaksimum_10000TL() {
        // TODO
    }

    @Test
    void deposit_standartMaksimumuAsan_10001TL() {
        // TODO
    }

    @Test
    void withdraw_tamBakiye_cekilebilmeli() {
        // TODO
    }

    @Test
    void withdraw_bakiyedenFazla_reddedilmeli() {
        // TODO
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

}
