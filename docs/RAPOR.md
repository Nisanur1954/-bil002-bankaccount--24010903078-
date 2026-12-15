# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:**
**Öğrenci No:**
**Tarih:**
**Repo URL:**

---

## 1. Statik Test Sonuçları

(SonarQube / Checkstyle bulguları)

| # | Araç | Dosya:Satır | Kural / Bulgu | Önem | Yorum |
|---|------|-------------|---------------|------|-------|
| 1 | Checkstyle | - | 0 ihlal | - | Denetim başarıyla tamamlandı. |

### Checkstyle Analizi

- Kullanılan komut: `mvn checkstyle:check`
- Analiz tarihi: 15.12.2026
- Tespit edilen ihlal sayısı: 0
- Analiz süresi: 15.488 saniye
- Maven sonucu: BUILD SUCCESS

Checkstyle tarafından denetlenen kodlarda tanımlı kod
yazım kurallarına ilişkin herhangi bir ihlal bulunmamıştır.

**Analiz kanıtı:**

![Checkstyle analiz sonucu](img/checkstyle-sonucu.png)

---

## 2. Kara Kutu Test Vakaları

### 2.1 Denklik Sınıfı Tablosu

| Test ID | Giriş | Beklenen | Gerçekleşen | Sonuç |
|---------|-------|----------|-------------|-------|
| EP-01 | ACTIVE, 1000 TL bakiye, 500 TL yatırma | 1500 TL bakiye ve SUCCESS kaydı | Beklenen sonuç sağlandı | ✓ |
| EP-02 | ACTIVE, 0 TL yatırma | İşlem reddedilmeli | İşlem sırasında istisna oluşmadı | ✗ (H-01) |
| EP-03 | ACTIVE, -500 TL yatırma | İşlem reddedilmeli ve FAILED kaydı oluşmalı | İşlem reddedildi ancak kayıt oluşmadı | ✗ (H-02) |
| EP-04 | FROZEN, 500 TL yatırma | İşlem reddedilmeli ve FAILED kaydı oluşmalı | İşlem reddedildi ancak kayıt oluşmadı | ✗ (H-02) |
| EP-05 | CLOSED, 500 TL yatırma | İşlem reddedilmeli ve FAILED kaydı oluşmalı | İşlem reddedildi ancak kayıt oluşmadı | ✗ (H-02) |

#### Test ID ve Metot Eşleştirmesi

| Test ID | Test Metodu | Gereksinim |
|---------|-------------|------------|
| EP-01 | deposit_gecerliMiktar_basarili | R-2.5, R-2.6 |
| EP-02 | deposit_sifirMiktar_reddedilmeli | R-2.2 |
| EP-03 | deposit_negatifMiktar_reddedilmeli | R-2.2, R-2.7 |
| EP-04 | deposit_dondurulmusHesap_reddedilmeli | R-2.3, R-2.7 |
| EP-05 | deposit_kapaliHesap_reddedilmeli | R-2.3, R-2.7 |

#### Test Sonuçları

| Çalıştırma | Test Sayısı | Başarılı | Başarısız | Maven Sonucu |
|------------|-------------|----------|-----------|--------------|
| İlk beş EP testi | 5 | 1 | 4 | BUILD FAILURE |
| excludedGroups=hata | 1 | 1 | 0 | BUILD SUCCESS |
| groups=hata | 4 | 0 | 4 | BUILD FAILURE |

#### Test Ekran Görüntüleri

**Şekil 1. İlk beş EP testinin sonuçları**

![EP test sonuçları](img/ep-ilk-test-sonuclari.png)

**Şekil 2. Hata etiketli testlerin hariç tutulması**

![Normal test sonuçları](img/ep-normal-testler.png)

**Şekil 3. Hata etiketli testlerin çalıştırılması**

![Hata testleri](img/ep-hata-testleri.png)

#### Ayrıntılı Test Çıktıları

- [İlk EP test sonuçları](test-sonuclari/ep-ilk-test-sonuclari.txt)
- [Hata testlerinin sonuçları](test-sonuclari/ep-hata-testleri.txt)

### 2.2 Sınır Değer Analizi Tablosu

### 2.2 Sınır Değer Analizi Tablosu

| Test ID | Değişken | Sınır | Test Değeri | Beklenen | Gerçekleşen | Sonuç |
|---------|----------|-------|-------------|----------|-------------|-------|
| BVA-01 | Minimum yatırma | 0 TL | -0,01 TL | Ret ve FAILED kaydı | Ret, kayıt oluşmadı | ✗ (H-02) |
| BVA-02 | Minimum yatırma | 0 TL | 0 TL | Ret | İstisna oluşmadı | ✗ (H-01) |
| BVA-03 | Minimum yatırma | 0 TL | 0,01 TL | Kabul | Kabul edildi | ✓ |
| BVA-04 | STANDARD yatırma limiti | 10000 TL | 9999,99 TL | Kabul | Kabul edildi | ✓ |
| BVA-05 | STANDARD yatırma limiti | 10000 TL | 10000 TL | Kabul | Kabul edildi | ✓ |
| BVA-06 | STANDARD yatırma limiti | 10000 TL | 10000,01 TL | Ret ve FAILED kaydı | Ret, kayıt oluşmadı | ✗ (H-02) |
| BVA-07 | PREMIUM yatırma limiti | 50000 TL | 49999,99 TL | Kabul | Kabul edildi | ✓ |
| BVA-08 | PREMIUM yatırma limiti | 50000 TL | 50000 TL | Kabul | Kabul edildi | ✓ |
| BVA-09 | PREMIUM yatırma limiti | 50000 TL | 50000,01 TL | Ret ve FAILED kaydı | Ret, kayıt oluşmadı | ✗ (H-02) |
| BVA-10 | Hesap bakiyesi | 1000 TL | 999,99 TL | Kabul | Kabul | PASS |
| BVA-11 | Hesap bakiyesi | 1000 TL | 1000 TL | Kabul | Yetersiz bakiye hatası | FAIL (H-03) |
| BVA-12 | Hesap bakiyesi | 1000 TL | 1000,01 TL | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| BVA-13 | STANDARD günlük çekim limiti | 5000 TL | 4999,99 TL | Kabul | Kabul | PASS |
| BVA-14 | STANDARD günlük çekim limiti | 5000 TL | 5000 TL | Kabul | Kabul | PASS |
| BVA-15 | STANDARD günlük çekim limiti | 5000 TL | 5000,01 TL | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| BVA-16 | PREMIUM günlük çekim limiti | 20000 TL | 19999,99 TL | Kabul | Kabul | PASS |
| BVA-17 | PREMIUM günlük çekim limiti | 20000 TL | 20000 TL | Kabul | Günlük limit aşıldı hatası | FAIL (H-04) |
| BVA-18 | PREMIUM günlük çekim limiti | 20000 TL | 20000,01 TL | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| BVA-19 | STANDARD birikimli çekim limiti | 5000 TL | 3000 + 1999,99 TL | Kabul | Kabul | PASS |
| BVA-20 | STANDARD birikimli çekim limiti | 5000 TL | 3000 + 2000 TL | Kabul | Kabul | PASS |
| BVA-21 | STANDARD birikimli çekim limiti | 5000 TL | 3000 + 2000,01 TL | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| BVA-22 | PREMIUM birikimli çekim limiti | 20000 TL | 12000 + 7999,99 TL | Kabul | Kabul | PASS |
| BVA-23 | PREMIUM birikimli çekim limiti | 20000 TL | 12000 + 8000 TL | Kabul | Günlük limit aşıldı hatası | FAIL (H-04) |
| BVA-24 | PREMIUM birikimli çekim limiti | 20000 TL | 12000 + 8000,01 TL | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |

#### Birikimli Günlük Limit Testleri

Günlük para çekme limitinin aynı hesap üzerinde gerçekleştirilen
birden fazla para çekme işleminin toplamına uygulanması test edilmiştir.
Yetersiz bakiye durumunun sonuçları etkilememesi için başlangıç
bakiyesi 40000 TL olarak belirlenmiştir.

- Toplam test sayısı: 6
- Başarılı test sayısı: 3
- Assertion başarısızlığı: 2
- Beklenmeyen istisna: 1
- Atlanan test sayısı: 0
- Test çalıştırma süresi: 12,336 saniye

STANDARD hesapta günlük limite eşit toplam çekim başarılı olurken,
PREMIUM hesapta günlük limite eşit toplam çekim reddedilmiştir.

Günlük limiti aşan işlemlerin reddedildiği ancak FAILED işlem
kayıtlarının oluşturulmadığı gözlemlenmiştir.

![Birikimli günlük limit testleri](img/bva-birikimli-limit-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/bva-birikimli-limit-testleri.txt)

#### Para Çekme Sınır Değer Analizi Sonuçları
- Toplam test sayısı: 9
- Başarılı test sayısı: 4
- Assertion başarısızlığı: 3
- Beklenmeyen istisna: 2
- Atlanan test sayısı: 0
- Test çalıştırma süresi: 12,104 saniye

![Para çekme BVA test sonuçları](img/bva-cekme-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/bva-cekme-testleri.txt)

#### Test ID ve Metot Eşleştirmesi

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu |
|---------|-------------|
| BVA-01 | deposit_negatifBirKurus_reddedilmeli |
| BVA-02 | deposit_sifirTL_sinirDegeri |
| BVA-03 | deposit_birKurus_minimumGecerli |
| BVA-04 | deposit_standartMaksimumAlti |
| BVA-05 | deposit_standartMaksimum_10000TL |
| BVA-06 | deposit_standartMaksimumUstu |
| BVA-07 | deposit_premiumMaksimumAlti |
| BVA-08 | deposit_premiumMaksimum |
| BVA-09 | deposit_premiumMaksimumUstu |

#### Para Yatırma Sınır Değer Testlerinin Sonuçları

Toplam 9 test gerçekleştirilmiştir. Testlerin 5'i başarılı,
4'ü başarısız olmuştur.

STANDARD ve PREMIUM hesapların para yatırma üst limitleri
doğru uygulanmıştır. Ancak sıfır tutarlı işlemin
reddedilmemesi ve reddedilen işlemlerin kaydedilmemesi
sorunları sınır değer analiziyle de gözlemlenmiştir.

**Test kanıtı:**

![Para yatırma BVA test sonuçları](img/bva-yatirma-testleri.png)

[Ayrıntılı test çıktıları](test-sonuclari/bva-yatirma-testleri.txt)

### 2.3 Karar Tablosu

| Koşul / Eylem | K1 | K2 | K3 | K4 | ... |
|---------------|----|----|----|----|-----|
| **Koşul:** | | | | | |
| **Eylem:** | | | | | |
| Test ID | | | | | |
| Sonuç | | | | | |

### 2.4 Durum Geçiş Tablosu

| Test ID | Başlangıç Durumu | Olay | Beklenen Durum | Gerçekleşen Durum | Sonuç |
|---------|------------------|------|----------------|-------------------|-------|
| ST-01 | | | | | ✔ / ✘ |

---

## 3. Beyaz Kutu Test Sonuçları
(JaCoCo ekran görüntüsü ve açıklama)

- Branch Coverage: %
- Statement Coverage: %

| Metot | Dal (koşul) | Test Metodu | Kapsandı mı? |
|-------|-------------|-------------|--------------|
| | | | |

---

## 4. TDD Uygulaması
(Hangi özellik için, nasıl uygulandı)

- **Özellik:**
- **Kırmızı (Red):** Yazılan başarısız test ve hata çıktısı
- **Yeşil (Green):** Testi geçiren en küçük kod değişikliği
- **Yeniden düzenleme (Refactor):** Yapılan iyileştirme
- **İlgili commit'ler:**

---

## 5. BDD Senaryoları
(Feature dosyalarının listesi ve açıklamaları)

| Feature Dosyası | Senaryo Sayısı | Açıklama | Sonuç |
|-----------------|----------------|----------|-------|
| | | | |

---

## 6. Entegrasyon ve API Testleri
(Postman koleksiyonu özeti)

| Test ID | Metot | Endpoint | Beklenen Kod | Gerçekleşen Kod | Sonuç |
|---------|-------|----------|--------------|-----------------|-------|
| API-01 | | | | | ✔ / ✘ |

---

## 7. Performans Testi Sonuçları
(JMeter raporu özeti, grafik)

| Senaryo | Kullanıcı Sayısı | Ort. Yanıt Süresi (ms) | 90p (ms) | Throughput (istek/sn) | Hata % |
|---------|------------------|------------------------|----------|-----------------------|--------|
| | | | | | |

---

## 8. CI/CD Pipeline
(GitHub Actions ekran görüntüsü)


## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---------|----------|------------------------|---------------|
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | EP, BVA | Yüksek |
| H-02 | Reddedilen işlemlerin geçmişe kaydedilmemesi | EP, BVA | Düşük |
| H-03 | Hesap bakiyesinin tamamının çekilememesi | BVA | Yüksek |
| H-04 | PREMIUM hesabın günlük çekim limitine eşit tutarın çekilememesi | BVA | Yüksek |

### H-01: Sıfır TL Yatırma İşleminin Reddedilmemesi

- **İlgili gereksinim:** R-2.2
- **Test tekniği:** Denklik Sınıfı (EP), Sınır Değer Analizi (BVA)
- **Test ID:** EP-02, BVA-02
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `deposit_sifirMiktar_reddedilmeli`
  - `deposit_sifirTL_sinirDegeri`
- **Test girdisi:** Aktif hesap, 1000 TL başlangıç bakiyesi, 0 TL yatırma.
- **Beklenen davranış:** Sıfır TL yatırma işlemi reddedilmeli ve istisna oluşmalıdır.
- **Gerçekleşen davranış:** Her iki testte de beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Geçersiz işlem tutarı reddedilmediği için iş kuralı ihlal edilmektedir.

### H-02: Reddedilen İşlemlerin Geçmişe Kaydedilmemesi

- **İlgili gereksinim:** R-2.7, R-3 kapsamındaki işlem kayıt gereksinimi, Bölüm 6
- **Test tekniği:** Denklik Sınıfı (EP), Sınır Değer Analizi (BVA)
- **Test ID:** EP-03, EP-04, EP-05, BVA-01, BVA-06, BVA-09, BVA-12, BVA-15, BVA-18, BVA-21, BVA-24
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `deposit_negatifMiktar_reddedilmeli`
  - `deposit_dondurulmusHesap_reddedilmeli`
  - `deposit_kapaliHesap_reddedilmeli`
  - `deposit_negatifBirKurus_reddedilmeli`
  - `deposit_standartMaksimumUstu`
  - `deposit_premiumMaksimumUstu`
  - `withdraw_bakiyedenFazla_reddedilmeli`
  - `withdraw_standartGunlukLimitUstu`
  - `withdraw_premiumGunlukLimitUstu`
  - `withdraw_standartBirikimliLimitUstu`
  - `withdraw_premiumBirikimliLimitUstu`
- **Test girdileri:**
  - Negatif tutarda para yatırma.
  - Dondurulmuş hesaba para yatırma.
  - Kapalı hesaba para yatırma.
  - STANDARD ve PREMIUM hesapların yatırma limitlerini aşma.
  - Hesap bakiyesinden fazla para çekme.
  - STANDARD ve PREMIUM hesapların günlük çekim limitlerini aşma.
  - Birden fazla para çekme işlemi sonucunda günlük limitin aşılması.
- **Beklenen davranış:** İşlem reddedilmeli, hesap bakiyesi ve durumu korunmalı, ilgili işlem türünde FAILED işlem kaydı oluşturulmalıdır.
- **Gerçekleşen davranış:** İşlemler reddedilmiş, hesap bakiyesi ve durumu korunmuştur. Ancak beklenen işlem kayıtları oluşturulmamıştır.
- **Etki seviyesi:** Düşük. İşlem geçmişinin eksik olması izlenebilirliği azaltmaktadır.

Dokuz testte gözlemlenen kayıt eksikliği aynı hata başlığı
altında değerlendirilmiştir. Ortak kök neden henüz doğrulanmamıştır.


### H-03: Hesap Bakiyesinin Tamamının Çekilememesi

- **İlgili gereksinim:** R-3, bakiye kontrolü
- **Test tekniği:** Sınır Değer Analizi (BVA)
- **Test ID:** BVA-11
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Test metodu:** `withdraw_tamBakiye_cekilebilmeli`
- **Test girdisi:** Aktif STANDARD hesap, 1000 TL başlangıç bakiyesi, 1000 TL çekme talebi.
- **Beklenen davranış:** İşlem başarılı olmalı, hesap bakiyesi 0 TL olmalı ve SUCCESS işlem kaydı oluşturulmalıdır.
- **Gerçekleşen davranış:** Sistem InsufficientBalance istisnası oluşturarak işlemi reddetmiştir.
- **Etki seviyesi:** Yüksek. Kullanıcı hesabındaki mevcut bakiyenin tamamını çekememektedir.

### H-04: PREMIUM Hesabın Günlük Çekim Limitine Eşit Tutarın Çekilememesi

- **İlgili gereksinim:** R-3, günlük para çekme limiti
- **Test tekniği:** Sınır Değer Analizi (BVA)
- **Test ID:** BVA-17, BVA-23
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `withdraw_premiumGunlukLimit`
  - `withdraw_premiumBirikimliLimitEsit`
- **Test girdileri:**
  - Tek seferde 20000 TL çekme.
  - Aynı gün içerisinde sırasıyla 12000 TL ve 8000 TL çekme.
- **Beklenen davranış:** Günlük çekim limitine eşit toplam tutar kabul edilmelidir.
- **Gerçekleşen davranış:** Her iki senaryoda da sistem LimitExceeded istisnası oluşturmuştur.
- **Etki seviyesi:** Yüksek. PREMIUM hesap için tanımlanan günlük çekim limitinin tamamı kullanılamamaktadır.

Hata hem tek seferlik hem de birikimli para çekme işlemlerinde
gözlemlenmiştir. Kök neden henüz doğrulanmamıştır.

### Hata Kanıtları

**Denklik sınıfı test sonuçları:**

![EP hata testleri](img/ep-hata-testleri.png)

**Sınır değer analizi test sonuçları:**

![BVA test sonuçları](img/bva-yatirma-testleri.png)

**Ayrıntılı test çıktıları:**

- [EP hata testleri](test-sonuclari/ep-hata-testleri.txt)
- [BVA testleri](test-sonuclari/bva-yatirma-testleri.txt)

## 10. Sonuç ve Değerlendirme
