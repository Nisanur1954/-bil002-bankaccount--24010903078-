package tr.edu.sakarya.bil002.whitebox;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.exception.AccountNotFoundException;
import tr.edu.sakarya.bil002.exception.InvalidAccountStateException;
import tr.edu.sakarya.bil002.exception.LimitExceededException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Tag;
/**
 * Beyaz kutu testleri.
 * Kaynak kodundaki kosullar ve karar dallari esas alinmistir.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest
class AccountServiceWhiteBoxTest {

    @Autowired
    private AccountService accountService;

    // ==================== HESAP OLUSTURMA ====================

    // WB-01
    @Test
    void createAccount_nullSahip_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        null, "STANDARD", 1000.0));
    }

    // WB-02
    @Test
    void createAccount_bosSahip_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        "   ", "STANDARD", 1000.0));
    }

    // WB-03
    @Test
    void createAccount_gecersizTur_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        "WB Musteri", "INVALID", 1000.0));
    }

    // WB-04
    @Test
    void createAccount_nullBakiye_sifirOlmali() {
        Account hesap = accountService.createAccount(
                "WB Musteri", "STANDARD", null);

        assertEquals(0.0, hesap.getBalance(), 0.001);
        assertEquals("ACTIVE", hesap.getStatus().name());
    }

    // WB-05
    @Tag("hata")
    @Test
    void createAccount_negatifBakiye_reddedilmeli() {
        assertThrows(IllegalArgumentException.class,
                () -> accountService.createAccount(
                        "WB Musteri", "STANDARD", -100.0));
    }

    // ==================== PARA YATIRMA ====================

    // WB-06
    @Test
    void deposit_nullTutar_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.deposit(hesapNo, null));

        hesapKontrolu(hesapNo, 1000.0, "ACTIVE");
    }

    // ==================== PARA CEKME ====================

    // WB-07
    @Test
    void withdraw_nullTutar_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(hesapNo, null));

        hesapKontrolu(hesapNo, 1000.0, "ACTIVE");
    }

    // WB-08
    @Test
    void withdraw_sifirTutar_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(hesapNo, 0.0));

        hesapKontrolu(hesapNo, 1000.0, "ACTIVE");
    }

    // WB-09
    @Test
    void withdraw_negatifTutar_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.withdraw(hesapNo, -100.0));

        hesapKontrolu(hesapNo, 1000.0, "ACTIVE");
    }

    // WB-10
    @Tag("hata")
    @Test
    void withdraw_dondurulmusHesap_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        accountService.freezeAccount(hesapNo);

        hesapKontrolu(hesapNo, 1000.0, "FROZEN");

        assertThrows(InvalidAccountStateException.class,
                () -> accountService.withdraw(hesapNo, 100.0));

        hesapKontrolu(hesapNo, 1000.0, "FROZEN");
    }

    // WB-11
    @Tag("hata")
    @Test
    void withdraw_kapaliHesap_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        accountService.closeAccount(hesapNo);

        hesapKontrolu(hesapNo, 0.0, "CLOSED");

        assertThrows(InvalidAccountStateException.class,
                () -> accountService.withdraw(hesapNo, 100.0));

        hesapKontrolu(hesapNo, 0.0, "CLOSED");
    }

    // ==================== TRANSFER ====================

    // WB-12
    @Test
    void transfer_nullTutar_reddedilmeli() {
        String kaynak = hesapOlustur("STANDARD", 1000.0);
        String hedef = hesapOlustur("STANDARD", 500.0);

        assertThrows(IllegalArgumentException.class,
                () -> accountService.transfer(
                        kaynak, hedef, null));

        hesapKontrolu(kaynak, 1000.0, "ACTIVE");
        hesapKontrolu(hedef, 500.0, "ACTIVE");
    }

    // ==================== FAIZ HESAPLAMA ====================

    // WB-13
    @Tag("hata")
    @Test
    void calculateInterest_standartHesap_dogruFaiz() {
        faizKontrolu("STANDARD", 1000.0, 2.50);
    }

    // WB-14
    @Tag("hata")
    @Test
    void calculateInterest_premiumHesap_dogruFaiz() {
        faizKontrolu("PREMIUM", 1000.0, 4.17);
    }

    // WB-15
    @Test
    void calculateInterest_dondurulmusHesap_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        accountService.freezeAccount(hesapNo);

        assertThrows(InvalidAccountStateException.class,
                () -> accountService.calculateInterest(hesapNo));

        hesapKontrolu(hesapNo, 1000.0, "FROZEN");
    }

    // WB-16
    @Test
    void calculateInterest_kapaliHesap_reddedilmeli() {
        String hesapNo = hesapOlustur("STANDARD", 0.0);

        accountService.closeAccount(hesapNo);

        assertThrows(InvalidAccountStateException.class,
                () -> accountService.calculateInterest(hesapNo));

        hesapKontrolu(hesapNo, 0.0, "CLOSED");
    }

    // ==================== GUNLUK LIMIT ====================

    // WB-17
    @Test
    void withdraw_gunlukLimitKontrol_standart() {
        String hesapNo = hesapOlustur("STANDARD", 30000.0);

        accountService.withdraw(hesapNo, 4000.0);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(
                        hesapNo, 1000.01));

        hesapKontrolu(hesapNo, 26000.0, "ACTIVE");
    }

    // WB-18
    @Test
    void withdraw_gunlukLimitKontrol_premium() {
        String hesapNo = hesapOlustur("PREMIUM", 40000.0);

        accountService.withdraw(hesapNo, 15000.0);

        assertThrows(LimitExceededException.class,
                () -> accountService.withdraw(
                        hesapNo, 5000.01));

        hesapKontrolu(hesapNo, 25000.0, "ACTIVE");
    }

    // ==================== SORGULAMA ====================

    // WB-19
    @Test
    void getAccount_mevcutOlmayanHesap_reddedilmeli() {
        assertThrows(AccountNotFoundException.class,
                () -> accountService.getAccount("0000000000"));
    }

    // WB-20
    @Test
    void getAllAccounts_olusturulanHesabiIcermeli() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        boolean bulundu = accountService.getAllAccounts()
                .stream()
                .anyMatch(hesap ->
                        hesapNo.equals(hesap.getAccountNumber()));

        assertTrue(bulundu);
    }

    // WB-21
    @Test
    void getTransactionHistory_yeniHesap_bosOlmali() {
        String hesapNo = hesapOlustur("STANDARD", 1000.0);

        assertTrue(accountService
                .getTransactionHistory(hesapNo).isEmpty());
    }

    // WB-22
    @Test
    void getTransactionHistory_mevcutOlmayanHesap() {
        assertThrows(AccountNotFoundException.class,
                () -> accountService.getTransactionHistory(
                        "0000000000"));
    }

    // ==================== YARDIMCI METOTLAR ====================

    private String hesapOlustur(
            String hesapTuru, double bakiye) {

        return accountService.createAccount(
                "WB Musteri", hesapTuru, bakiye)
                .getAccountNumber();
    }

    private void hesapKontrolu(
            String hesapNo,
            double beklenenBakiye,
            String beklenenDurum) {

        Account hesap = accountService.getAccount(hesapNo);

        assertEquals(beklenenBakiye,
                hesap.getBalance(), 0.001);

        assertEquals(beklenenDurum,
                hesap.getStatus().name());
    }

    private void faizKontrolu(
            String hesapTuru,
            double baslangicBakiyesi,
            double beklenenFaiz) {

        String hesapNo = hesapOlustur(
                hesapTuru, baslangicBakiyesi);

        accountService.calculateInterest(hesapNo);

        double beklenenBakiye =
                baslangicBakiyesi + beklenenFaiz;

        hesapKontrolu(
                hesapNo, beklenenBakiye, "ACTIVE");

        var gecmis =
                accountService.getTransactionHistory(hesapNo);

        assertEquals(1, gecmis.size());

        assertEquals("INTEREST",
                gecmis.get(0).getType().name());

        assertEquals("SUCCESS",
                gecmis.get(0).getStatus().name());

        assertEquals(beklenenFaiz,
                gecmis.get(0).getAmount(), 0.001);

        assertEquals(beklenenBakiye,
                gecmis.get(0).getBalanceAfter(), 0.001);
    }
}