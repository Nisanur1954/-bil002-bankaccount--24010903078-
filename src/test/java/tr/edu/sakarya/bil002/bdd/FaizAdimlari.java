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
 * faiz.feature için adım tanımları.
 */
public class FaizAdimlari {

    private static final double TOLERANS = 0.001;

    @Autowired
    private AccountService accountService;

    private String hesapNo;
    private double oncekiBakiye;
    private AccountStatus oncekiDurum;
    private Exception yakalananHata;

    @Given("faiz uygulanacak {word} türünde {word} durumunda ve {double} TL bakiyeli bir hesap var")
    public void faizHesabiVar(String tur, String durum, double bakiye) {
        Account hesap;
        if ("aktif".equals(durum)) {
            hesap = accountService.createAccount("Faiz Müşterisi", tur, bakiye);
        } else if ("dondurulmuş".equals(durum)) {
            hesap = accountService.createAccount("Faiz Müşterisi", tur, bakiye);
            hesap = accountService.freezeAccount(hesap.getAccountNumber());
        } else if ("kapalı".equals(durum)) {
            if (Math.abs(bakiye) > TOLERANS) {
                throw new IllegalArgumentException("Kapalı hesap sıfır bakiyeyle hazırlanmalıdır");
            }
            hesap = accountService.createAccount("Faiz Müşterisi", tur, 0.0);
            hesap = accountService.closeAccount(hesap.getAccountNumber());
        } else {
            throw new IllegalArgumentException("Bilinmeyen hesap durumu: " + durum);
        }
        hesapNo = hesap.getAccountNumber();
        oncekiBakiye = hesap.getBalance();
        oncekiDurum = hesap.getStatus();
    }

    @When("aylık faiz hesaplanıp hesaba işlenir")
    public void aylikFaizIslenir() {
        accountService.calculateInterest(hesapNo);
    }

    @When("aylık faizin uygulanması denenir")
    public void aylikFaizDenenir() {
        try {
            accountService.calculateInterest(hesapNo);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    @Then("faiz sonrası hesap bakiyesi {double} TL olmalı")
    public void faizSonrasiBakiyeOlmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, accountService.getAccount(hesapNo).getBalance(), TOLERANS);
    }

    @Then("faiz uygulaması reddedilmeli")
    public void faizUygulamasiReddedilmeli() {
        assertNotNull(yakalananHata, "Faiz uygulamasının reddedilmesi bekleniyordu ama işlem başarılı oldu");
    }

    @Then("hesabın bakiyesi ve durumu faiz denemesinden önceki gibi kalmalı")
    public void bakiyeVeDurumDegismemeli() {
        Account hesap = accountService.getAccount(hesapNo);
        assertEquals(oncekiBakiye, hesap.getBalance(), TOLERANS);
        assertEquals(oncekiDurum, hesap.getStatus());
    }
}
