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

| Test ID | Değişken | Sınır | Test Değeri | Beklenen | Gerçekleşen | Sonuç |
|---------|----------|-------|-------------|----------|-------------|-------|
| BVA-01 | | | | | | ✔ / ✘ |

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
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | Denklik Sınıfı (EP) | Yüksek |
| H-02 | Reddedilen para yatırma işlemlerinin geçmişe kaydedilmemesi | Denklik Sınıfı (EP) | Düşük |

### H-01: Sıfır TL Yatırma İşleminin Reddedilmemesi

- **İlgili gereksinim:** R-2.2
- **Test ID:** EP-02
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Test metodu:** `deposit_sifirMiktar_reddedilmeli`
- **Test girdisi:** Aktif hesap, 1000 TL başlangıç bakiyesi, 0 TL yatırma.
- **Beklenen davranış:** Sıfır TL yatırma işlemi reddedilmeli ve istisna oluşmalıdır.
- **Gerçekleşen davranış:** İşlem sırasında beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Geçersiz işlem tutarı reddedilmediği için iş kuralı ihlal edilmektedir.

### H-02: Reddedilen İşlemlerin Geçmişe Kaydedilmemesi

- **İlgili gereksinim:** R-2.7, Bölüm 6
- **Test ID:** EP-03, EP-04, EP-05
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `deposit_negatifMiktar_reddedilmeli`
  - `deposit_dondurulmusHesap_reddedilmeli`
  - `deposit_kapaliHesap_reddedilmeli`
- **Test girdileri:** Negatif tutar yatırma, dondurulmuş hesaba para yatırma ve kapalı hesaba para yatırma.
- **Beklenen davranış:** İşlem reddedilmeli, hesap bakiyesi ve durumu korunmalı, DEPOSIT türünde FAILED işlem kaydı oluşturulmalıdır.
- **Gerçekleşen davranış:** İşlemler reddedilmiş, hesap bakiyesi ve durumu korunmuştur. Ancak beklenen işlem kaydı oluşturulmamıştır.
- **Etki seviyesi:** Düşük. İşlem geçmişinin eksik olması izlenebilirliği azaltmaktadır.

Üç testte gözlemlenen kayıt eksikliği aynı gereksinim ihlali
altında değerlendirilmiştir. Ortak kök neden henüz doğrulanmamıştır.

### Hata Kanıtları

![Hata yakalayan testlerin sonuçları](img/ep-hata-testleri.png)

[Ayrıntılı test çıktıları](test-sonuclari/ep-hata-testleri.txt)

## 10. Sonuç ve Değerlendirme
