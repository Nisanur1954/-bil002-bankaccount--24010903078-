package tr.edu.sakarya.bil002.whitebox;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import tr.edu.sakarya.bil002.model.Account;
import tr.edu.sakarya.bil002.model.Transaction;
import tr.edu.sakarya.bil002.model.TransactionType;
import tr.edu.sakarya.bil002.model.TransactionStatus;
import tr.edu.sakarya.bil002.repository.TransactionRepository;
import tr.edu.sakarya.bil002.service.AccountService;
import tr.edu.sakarya.bil002.service.TransactionService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Tag;

@SpringBootTest
class TransactionServiceWhiteBoxTest {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private TransactionRepository transactionRepository;

    // WB-23: Islem kaydinin dogru olusturulmasi
    @Test
    void record_islemDogruKaydedilmeli() {

        Account hesap = accountService.createAccount(
                "WB23 Musteri", "STANDARD", 1000.0);

        Transaction kayit = transactionService.record(
                hesap, TransactionType.DEPOSIT,
                100.0, "Test islemi");

        assertNotNull(kayit.getId());
        assertNotNull(kayit.getTimestamp());

        assertEquals(hesap.getAccountNumber(),
                kayit.getAccountNumber());

        assertEquals(TransactionType.DEPOSIT,
                kayit.getType());

        assertEquals(TransactionStatus.SUCCESS,
                kayit.getStatus());

        assertEquals(100.0, kayit.getAmount(), 0.001);
        assertEquals(1000.0, kayit.getBalanceAfter(), 0.001);
        assertEquals("Test islemi", kayit.getDescription());

        assertEquals(1, transactionService.getHistory(
                hesap.getAccountNumber()).size());
    }

    // WB-24: Islem gecmisinin tarih sirasi
    @Test
    void getHistory_yenidenEskiyeSiralanmali() {

        String hesapNo = hesapOlustur();

        LocalDateTime simdi = LocalDateTime.now();

        islemEkle(hesapNo, TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS,
                100.0, simdi.minusMinutes(10));

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                200.0, simdi.minusMinutes(5));

        islemEkle(hesapNo, TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS,
                300.0, simdi);

        var gecmis = transactionService.getHistory(hesapNo);

        assertEquals(3, gecmis.size());

        assertEquals(300.0, gecmis.get(0).getAmount(), 0.001);
        assertEquals(200.0, gecmis.get(1).getAmount(), 0.001);
        assertEquals(100.0, gecmis.get(2).getAmount(), 0.001);

        assertTrue(gecmis.get(0).getTimestamp()
                .isAfter(gecmis.get(1).getTimestamp()));

        assertTrue(gecmis.get(1).getTimestamp()
                .isAfter(gecmis.get(2).getTimestamp()));
    }

    // WB-25: Bos islem gecmisi
    @Test
    void getHistory_islemYoksaBosListeDonmeli() {

        String hesapNo = hesapOlustur();

        assertTrue(transactionService
                .getHistory(hesapNo).isEmpty());

        assertEquals(0.0, transactionService
                .getDailyWithdrawalTotal(hesapNo), 0.001);
    }

    // WB-26: Basarili cekimlerin toplanmasi
    @Test
    void getDailyWithdrawalTotal_basariliCekimleriToplamali() {

        String hesapNo = hesapOlustur();

        LocalDateTime simdi = LocalDateTime.now();

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS, 1000.0, simdi);

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS, 500.0, simdi);

        assertEquals(1500.0, transactionService
                .getDailyWithdrawalTotal(hesapNo), 0.001);
    }

    // WB-27: Diger islemlerin limite dahil edilmemesi
    @Test
    void getDailyWithdrawalTotal_digerIslemleriSaymamali() {

        String hesapNo = hesapOlustur();

        LocalDateTime simdi = LocalDateTime.now();

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS, 1000.0, simdi);

        islemEkle(hesapNo, TransactionType.DEPOSIT,
                TransactionStatus.SUCCESS, 2000.0, simdi);

        islemEkle(hesapNo, TransactionType.TRANSFER,
                TransactionStatus.SUCCESS, 500.0, simdi);

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.FAILED, 3000.0, simdi);

        assertEquals(1000.0, transactionService
                .getDailyWithdrawalTotal(hesapNo), 0.001);
    }

    // WB-28: Onceki gunun cekimleri sayilmamali
    @Tag("hata")
    @Test
    void getDailyWithdrawalTotal_oncekiGunuSaymamali() {

        String hesapNo = hesapOlustur();

        LocalDateTime simdi = LocalDateTime.now();

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                2000.0, simdi.minusDays(1));

        islemEkle(hesapNo, TransactionType.WITHDRAWAL,
                TransactionStatus.SUCCESS,
                1000.0, simdi);

        assertEquals(1000.0, transactionService
                .getDailyWithdrawalTotal(hesapNo), 0.001);
    }

    // ================= YARDIMCI METOTLAR =================

    private String hesapOlustur() {

        return accountService.createAccount(
                "Transaction WB Musteri",
                "STANDARD", 10000.0)
                .getAccountNumber();
    }

    private void islemEkle(
            String hesapNo,
            TransactionType tip,
            TransactionStatus durum,
            double tutar,
            LocalDateTime tarih) {

        Transaction islem = new Transaction(
                hesapNo, tip, tutar,
                10000.0, "Beyaz kutu test verisi", durum);

        islem.setTimestamp(tarih);

        transactionRepository.saveAndFlush(islem);
    }
}