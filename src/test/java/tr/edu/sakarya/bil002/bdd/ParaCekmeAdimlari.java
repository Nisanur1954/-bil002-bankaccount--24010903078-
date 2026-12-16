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
 * para_cekme.feature için adım tanımları.
 */
public class ParaCekmeAdimlari {

    private static final double TOLERANS = 0.001;

    @Autowired
    private AccountService accountService;

    private String hesapNo;
    private double oncekiBakiye;
    private AccountStatus oncekiDurum;
    private Exception yakalananHata;

    @Given("çekim yapacak {word} türünde aktif bir hesap var ve bakiyesi {double} TL")
    public void aktifHesapVar(String tur, double bakiye) {
        Account hesap = accountService.createAccount("Çekim Müşterisi", tur, bakiye);
        hesapNo = hesap.getAccountNumber();
    }

    @Given("çekim yapacak {word} türünde dondurulmuş bir hesap var ve bakiyesi {double} TL")
    public void dondurulmusHesapVar(String tur, double bakiye) {
        Account hesap = accountService.createAccount("Çekim Müşterisi", tur, bakiye);
        hesapNo = hesap.getAccountNumber();
        accountService.freezeAccount(hesapNo);
    }

    @When("müşteri hesaptan {double} TL çeker")
    public void musteriParaCeker(double tutar) {
        accountService.withdraw(hesapNo, tutar);
    }

    @When("müşteri hesaptan {double} TL çekmeye çalışır")
    public void musteriParaCekmeyeCalisir(double tutar) {
        Account hesap = accountService.getAccount(hesapNo);
        oncekiBakiye = hesap.getBalance();
        oncekiDurum = hesap.getStatus();
        try {
            accountService.withdraw(hesapNo, tutar);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    @Then("çekim sonrası hesap bakiyesi {double} TL olmalı")
    public void cekimSonrasiBakiyeOlmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, accountService.getAccount(hesapNo).getBalance(), TOLERANS);
    }

    @Then("çekim talebi reddedilmeli")
    public void cekimTalebiReddedilmeli() {
        assertNotNull(yakalananHata, "Çekim talebinin reddedilmesi bekleniyordu ama işlem başarılı oldu");
    }

    @Then("hesabın bakiyesi ve durumu çekim denemesinden önce olduğu gibi kalmalı")
    public void bakiyeVeDurumDegismemeli() {
        Account hesap = accountService.getAccount(hesapNo);
        assertEquals(oncekiBakiye, hesap.getBalance(), TOLERANS);
        assertEquals(oncekiDurum, hesap.getStatus());
    }
}
