package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;

/**
 * transfer.feature için adım tanımları.
 */
public class TransferAdimlari {

    private static final double TOLERANS = 0.001;

    @Autowired
    private AccountService accountService;

    private String gonderenNo;
    private double gonderenOncekiBakiye;
    private AccountStatus gonderenOncekiDurum;

    private String aliciNo;
    private double aliciOncekiBakiye;
    private AccountStatus aliciOncekiDurum;

    private Exception yakalananHata;

    @Given("gönderen müşterinin {word} durumunda ve {double} TL bakiyeli bir hesabı var")
    public void gonderenHesapVar(String durum, double bakiye) {
        Account hesap = hesapHazirla("Gönderen Müşteri", durum, bakiye);
        gonderenNo = hesap.getAccountNumber();
        gonderenOncekiBakiye = hesap.getBalance();
        gonderenOncekiDurum = hesap.getStatus();
    }

    @Given("alıcı müşterinin {word} durumunda ve {double} TL bakiyeli bir hesabı var")
    public void aliciHesapVar(String durum, double bakiye) {
        Account hesap = hesapHazirla("Alıcı Müşteri", durum, bakiye);
        aliciNo = hesap.getAccountNumber();
        aliciOncekiBakiye = hesap.getBalance();
        aliciOncekiDurum = hesap.getStatus();
    }

    @When("gönderen hesaptan alıcı hesaba {double} TL transfer edilir")
    public void transferEdilir(double tutar) {
        accountService.transfer(gonderenNo, aliciNo, tutar);
    }

    @When("gönderen hesaptan alıcı hesaba {double} TL transfer edilmeye çalışılır")
    public void transferDenenir(double tutar) {
        transferiDene(gonderenNo, aliciNo, tutar);
    }

    @When("gönderen hesaptan kendi hesabına {double} TL transfer edilmeye çalışılır")
    public void kendiHesabinaTransferDenenir(double tutar) {
        transferiDene(gonderenNo, gonderenNo, tutar);
    }

    @Then("gönderen hesabın bakiyesi {double} TL olmalı")
    public void gonderenBakiyesiOlmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, accountService.getAccount(gonderenNo).getBalance(), TOLERANS);
    }

    @Then("alıcı hesabın bakiyesi {double} TL olmalı")
    public void aliciBakiyesiOlmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, accountService.getAccount(aliciNo).getBalance(), TOLERANS);
    }

    @Then("transfer reddedilmeli")
    public void transferReddedilmeli() {
        assertNotNull(yakalananHata, "Transferin reddedilmesi bekleniyordu ama işlem başarılı oldu");
    }

    @Then("iki hesabın bakiyesi de transferden önceki gibi kalmalı")
    public void ikiHesapDegismemeli() {
        gonderenDegismemeliKontrolu();
        Account alici = accountService.getAccount(aliciNo);
        assertEquals(aliciOncekiBakiye, alici.getBalance(), TOLERANS);
        assertEquals(aliciOncekiDurum, alici.getStatus());
    }

    @Then("gönderen hesabın bakiyesi transferden önceki gibi kalmalı")
    public void gonderenDegismemeli() {
        gonderenDegismemeliKontrolu();
    }

    private void gonderenDegismemeliKontrolu() {
        Account gonderen = accountService.getAccount(gonderenNo);
        assertEquals(gonderenOncekiBakiye, gonderen.getBalance(), TOLERANS);
        assertEquals(gonderenOncekiDurum, gonderen.getStatus());
    }

    private void transferiDene(String kaynakNo, String hedefNo, double tutar) {
        try {
            accountService.transfer(kaynakNo, hedefNo, tutar);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    private Account hesapHazirla(String ad, String durum, double bakiye) {
        if ("aktif".equals(durum)) {
            return accountService.createAccount(ad, "STANDARD", bakiye);
        } else if ("dondurulmuş".equals(durum)) {
            Account hesap = accountService.createAccount(ad, "STANDARD", bakiye);
            return accountService.freezeAccount(hesap.getAccountNumber());
        } else if ("kapalı".equals(durum)) {
            if (Math.abs(bakiye) > TOLERANS) {
                throw new IllegalArgumentException("Kapalı hesap sıfır bakiyeyle hazırlanmalıdır");
            }
            Account hesap = accountService.createAccount(ad, "STANDARD", 0.0);
            return accountService.closeAccount(hesap.getAccountNumber());
        }
        throw new IllegalArgumentException("Bilinmeyen hesap durumu: " + durum);
    }
}
