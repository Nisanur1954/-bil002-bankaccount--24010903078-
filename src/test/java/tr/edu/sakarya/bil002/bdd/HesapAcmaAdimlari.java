package tr.edu.sakarya.bil002.bdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.AccountStatus;
import tr.edu.sakarya.bil002.service.AccountService;

/**
 * hesap_acma.feature için adım tanımları.
 */
public class HesapAcmaAdimlari {

    private static final double TOLERANS = 0.001;

    @Autowired
    private AccountService accountService;

    private int oncekiHesapSayisi;
    private Account olusanHesap;
    private Exception yakalananHata;

    @Given("hesap açmak isteyen bir müşteri var")
    public void hesapAcmakIsteyenBirMusteriVar() {
        oncekiHesapSayisi = accountService.getAllAccounts().size();
    }

    @When("müşteri {string} adıyla {string} türünde {double} TL bakiyeli hesap açar")
    public void musteriHesapAcar(String ad, String tur, double bakiye) {
        olusanHesap = accountService.createAccount(ad, tur, bakiye);
    }

    @When("müşteri {string} adıyla {string} türünde {double} TL bakiyeli hesap açmaya çalışır")
    public void musteriHesapAcmayaCalisir(String ad, String tur, double bakiye) {
        hesapAcmayiDene(ad, tur, bakiye);
    }

    @When("müşteri adını boş bırakarak {string} türünde {double} TL bakiyeli hesap açmaya çalışır")
    public void musteriAdiniBosBirakarakHesapAcmayaCalisir(String tur, double bakiye) {
        hesapAcmayiDene("", tur, bakiye);
    }

    @Then("açılan hesabın sahibi {string} olmalı")
    public void acilanHesabinSahibiOlmali(String beklenenAd) {
        assertEquals(beklenenAd, guncelHesap().getOwnerName());
    }

    @Then("açılan hesabın türü {string} olmalı")
    public void acilanHesabinTuruOlmali(String beklenenTur) {
        assertEquals(beklenenTur, guncelHesap().getAccountType());
    }

    @Then("açılan hesap {word} durumunda olmalı")
    public void acilanHesapDurumundaOlmali(String durum) {
        assertEquals(durumunuBul(durum), guncelHesap().getStatus());
    }

    @Then("açılan hesabın bakiyesi {double} TL olmalı")
    public void acilanHesabinBakiyesiOlmali(double beklenenBakiye) {
        assertEquals(beklenenBakiye, guncelHesap().getBalance(), TOLERANS);
    }

    @Then("açılan hesabın numarası 10 haneli olmalı")
    public void acilanHesabinNumarasi10HaneliOlmali() {
        String numara = guncelHesap().getAccountNumber();
        assertTrue(numara.matches("[1-9][0-9]{9}"), "Hesap numarası 10 haneli olmalı: " + numara);
    }

    @Then("hesap açma talebi reddedilmeli")
    public void hesapAcmaTalebiReddedilmeli() {
        assertNotNull(yakalananHata, "Hesap açma talebinin reddedilmesi bekleniyordu ama hesap açıldı");
    }

    @Then("sistemde yeni hesap oluşmamalı")
    public void sistemdeYeniHesapOlusmamali() {
        assertEquals(oncekiHesapSayisi, accountService.getAllAccounts().size());
    }

    private void hesapAcmayiDene(String ad, String tur, double bakiye) {
        try {
            olusanHesap = accountService.createAccount(ad, tur, bakiye);
        } catch (Exception e) {
            yakalananHata = e;
        }
    }

    private Account guncelHesap() {
        assertNotNull(olusanHesap, "Hesap açılmamış");
        return accountService.getAccount(olusanHesap.getAccountNumber());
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
