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
 * hesap_durumu.feature için adım tanımları.
 */
public class HesapDurumuAdimlari {

    private static final double TOLERANS = 0.001;

    @Autowired
    private AccountService accountService;

    private String hesapNo;
    private double oncekiBakiye;
    private AccountStatus oncekiDurum;
    private Exception yakalananHata;

    @Given("hesap durumu {word} ve bakiyesi {double} TL olan bir hesap kayıtlı")
    public void hesapKayitli(String durum, double bakiye) {
        Account hesap;
        if ("aktif".equals(durum)) {
            hesap = accountService.createAccount("Durum Müşterisi", "STANDARD", bakiye);
        } else if ("dondurulmuş".equals(durum)) {
            hesap = accountService.createAccount("Durum Müşterisi", "STANDARD", bakiye);
            hesap = accountService.freezeAccount(hesap.getAccountNumber());
        } else if ("kapalı".equals(durum)) {
            if (Math.abs(bakiye) > TOLERANS) {
                throw new IllegalArgumentException("Kapalı hesap sıfır bakiyeyle hazırlanmalıdır");
            }
            hesap = accountService.createAccount("Durum Müşterisi", "STANDARD", 0.0);
            hesap = accountService.closeAccount(hesap.getAccountNumber());
        } else {
            throw new IllegalArgumentException("Bilinmeyen hesap durumu: " + durum);
        }
        hesapNo = hesap.getAccountNumber();
        oncekiBakiye = hesap.getBalance();
        oncekiDurum = hesap.getStatus();
    }

    @When("hesaba {word} işlemi uygulanır")
    public void islemUygulanir(String islem) {
        islemiCalistir(islem);
    }

    @When("hesaba {word} işlemi denenir")
    public void islemDenenir(String islem) {
        try {
            islemiCalistir(islem);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    @Then("hesabın yeni durumu {word} olmalı")
    public void yeniDurumOlmali(String durum) {
        assertEquals(durumunuBul(durum), accountService.getAccount(hesapNo).getStatus());
    }

    @Then("hesabın bakiyesi {double} TL olarak korunmalı")
    public void bakiyeKorunmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, accountService.getAccount(hesapNo).getBalance(), TOLERANS);
    }

    @Then("durum değişikliği reddedilmeli")
    public void durumDegisikligiReddedilmeli() {
        assertNotNull(yakalananHata, "Durum değişikliğinin reddedilmesi bekleniyordu ama işlem başarılı oldu");
    }

    @Then("hesabın durumu ve bakiyesi işlemden önceki gibi kalmalı")
    public void durumVeBakiyeDegismemeli() {
        Account hesap = accountService.getAccount(hesapNo);
        assertEquals(oncekiDurum, hesap.getStatus());
        assertEquals(oncekiBakiye, hesap.getBalance(), TOLERANS);
    }

    private void islemiCalistir(String islem) {
        if ("dondurma".equals(islem)) {
            accountService.freezeAccount(hesapNo);
        } else if ("aktifleştirme".equals(islem)) {
            accountService.unfreezeAccount(hesapNo);
        } else if ("kapatma".equals(islem)) {
            accountService.closeAccount(hesapNo);
        } else {
            throw new IllegalArgumentException("Bilinmeyen hesap işlemi: " + islem);
        }
    }

    private AccountStatus durumunuBul(String durum) {
        if ("aktif".equals(durum)) {
            return AccountStatus.ACTIVE;
        } else if ("dondurulmuş".equals(durum)) {
            return AccountStatus.FROZEN;
        } else if ("kapalı".equals(durum)) {
            return AccountStatus.CLOSED;
        }
        throw new IllegalArgumentException("Bilinmeyen hesap durumu: " + durum);
    }
}
