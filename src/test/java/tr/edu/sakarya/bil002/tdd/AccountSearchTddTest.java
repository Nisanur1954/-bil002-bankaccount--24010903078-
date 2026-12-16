package tr.edu.sakarya.bil002.tdd;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import tr.edu.sakarya.bil002.service.AccountService;

@SpringBootTest
@AutoConfigureMockMvc
class AccountSearchTddTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountService accountService;

    // TDD-01: Tam isimle arama
    @Test
    void searchOwner_tamIsim_hesapBulunmali() throws Exception {

        accountService.createAccount(
                "TddBir Ayse Yilmaz", "STANDARD", 1000.0);

        accountService.createAccount(
                "TddBir Mehmet Kaya", "STANDARD", 500.0);

        mockMvc.perform(get("/api/accounts")
                        .param("owner", "TddBir Ayse Yilmaz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].ownerName")
                        .value("TddBir Ayse Yilmaz"));
    }

    // TDD-02: Kismi isimle arama
    @Test
    void searchOwner_kismiIsim_hesapBulunmali() throws Exception {

        accountService.createAccount(
                "TddIki Zeynep Demir", "STANDARD", 1000.0);

        mockMvc.perform(get("/api/accounts")
                        .param("owner", "TddIki Zeynep"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].ownerName")
                        .value("TddIki Zeynep Demir"));
    }

    // TDD-03: Buyuk/kucuk harf duyarsiz arama
    @Test
    void searchOwner_harfFarkliligi_hesapBulunmali()
            throws Exception {

        accountService.createAccount(
                "TddUc Elif Kaya", "PREMIUM", 1000.0);

        mockMvc.perform(get("/api/accounts")
                        .param("owner", "tdduc elif kaya"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].ownerName")
                        .value("TddUc Elif Kaya"));
    }

    // TDD-04: Eslesmeyen isim
    @Test
    void searchOwner_eslesmeYok_bosListeDonmeli()
            throws Exception {

        accountService.createAccount(
                "TddDort Ali Demir", "STANDARD", 1000.0);

        mockMvc.perform(get("/api/accounts")
                        .param("owner", "TddEslesmeyenMusteri"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    // TDD-05: Birden fazla eslesme
    @Test
    void searchOwner_birdenFazlaEslesme_tumHesaplarDonmeli()
            throws Exception {

        accountService.createAccount(
                "TddBes Deniz Kaya", "STANDARD", 1000.0);

        accountService.createAccount(
                "TddBes Deniz Demir", "PREMIUM", 2000.0);

        accountService.createAccount(
                "TddBes Ahmet Yilmaz", "STANDARD", 500.0);

        mockMvc.perform(get("/api/accounts")
                        .param("owner", "TddBes Deniz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}