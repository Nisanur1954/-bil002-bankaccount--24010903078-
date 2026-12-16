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

#### Kara Kutu Testleri Sonrası Checkstyle Kontrolü

Kara kutu testlerinin hazırlanmasının ardından Checkstyle
denetimi tekrar gerçekleştirilmiştir.

- Checkstyle sürümü: 3.4.0 (Maven eklentisi)
- Tespit edilen kural ihlali: 0
- Çalıştırma süresi: 1,492 saniye
- Denetim tarihi: 15.12.2026
- Sonuç: BUILD SUCCESS

Kara kutu testleri sonrasında gerçekleştirilen Checkstyle
denetiminde herhangi bir kural ihlali tespit edilmemiştir.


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
### 2.3 Karar Tablosu Testleri

#### Transfer Karar Tablosu

Transfer işleminin kabul veya ret edilmesi; hesapların
mevcudiyetine, hesap durumlarına, işlem tutarına,
hesapların farklı olmasına ve kaynak bakiyesine bağlıdır.

E: Evet, H: Hayır, —: Önemsiz veya uygulanamaz.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 | K7 | K8 | K9 |
|---------------|----|----|----|----|----|----|----|----|----|
| Kaynak hesap mevcut | E | E | E | E | E | E | E | H | E |
| Hedef hesap mevcut | E | E | E | E | E | E | E | E | H |
| Kaynak hesap ACTIVE | E | H | E | E | E | E | E | — | E |
| Hedef hesap ACTIVE | E | E | H | E | E | E | E | E | — |
| Hesaplar farklı | E | E | E | H | E | E | E | E | E |
| Tutar pozitif | E | E | E | E | H | E | E | E | E |
| Yeterli bakiye | E | — | E | E | — | H | E | — | E |
| Transfer kabul | X | | | | | | X | | |
| Transfer ret | | X | X | X | X | X | | X | X |

K1 normal transferi, K7 ise bakiyenin tamamının
transfer edilmesini temsil etmektedir.

#### Transfer Test Sonuçları

| Test ID | Kural | Senaryo | Gereksinim | Beklenen | Gerçekleşen | Sonuç |
|---------|-------|---------|------------|----------|-------------|-------|
| DT-01 | K1 | İki aktif hesap arasında transfer | R-4.6, R-4.7 | Kabul | Kabul | PASS |
| DT-02 | K2 | Kaynak dondurulmuş | R-4.3 | Ret | Ret | PASS |
| DT-03 | K3 | Hedef dondurulmuş | R-4.3 | Ret | İstisna oluşmadı | FAIL (H-05) |
| DT-04 | K4 | Aynı hesaba transfer | R-4.4 | Ret | İstisna oluşmadı | FAIL (H-06) |
| DT-05 | K5 | Sıfır TL transfer | R-4.1 | Ret | Ret | PASS |
| DT-06 | K6 | Yetersiz bakiye | R-4.5 | Ret | Ret | PASS |
| DT-07 | K7 | Bakiyenin tamamının transferi | R-4.5 | Kabul | Kabul | PASS |
| DT-08 | K8 | Kaynak hesap mevcut değil | R-4.2 | Ret | Ret | PASS |
| DT-09 | K9 | Hedef hesap mevcut değil | R-4.2 | Ret | Ret | PASS |
| DT-10 | K2 | Kaynak hesap kapalı | R-4.3 | Ret | Ret | PASS |
| DT-11 | K3 | Hedef hesap kapalı | R-4.3 | Ret | İstisna oluşmadı | FAIL (H-05) |
| DT-12 | K5 | Negatif tutarda transfer | R-4.1 | Ret | Ret | PASS |
| DT-13 | K1 | Günlük çekim limitinden fazla transfer | R-4.8 | Kabul | Kabul | PASS |
| DT-14 | K1 | Transferin günlük çekim limitini etkilememesi | R-4.8 | Kabul | Kabul | PASS |
| DT-15 | STANDARD başarısız çekimin limiti etkilememesi | Kabul | Kabul | PASS |
| DT-16 | PREMIUM başarısız çekimin limiti etkilememesi | Kabul | Kabul | PASS |

Her iki test de başarılı olmuştur. Reddedilen para çekme
işlemlerinin günlük çekim limitini tüketmediği doğrulanmıştır.

- Toplam test sayısı: 2
- Başarılı test sayısı: 2
- Başarısız test sayısı: 0
- Test çalıştırma süresi: 11,504 saniye

![Ek günlük limit testleri](img/dt-limit-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/dt-limit-testleri.txt)


#### Limit Karar Tablosu

Bu karar tablosunda hesapların ACTIVE olduğu, işlem
tutarlarının pozitif olduğu ve para çekme işlemlerinde
yeterli bakiye bulunduğu varsayılmıştır.

STD: STANDARD, PRE: PREMIUM, E: Evet, H: Hayır.

| Koşul / Eylem | K1 | K2 | K3 | K4 | K5 | K6 | K7 | K8 |
|---|---|---|---|---|---|---|---|---|
| Hesap türü | STD | STD | PRE | PRE | STD | STD | PRE | PRE |
| İşlem türü | Yatırma | Yatırma | Yatırma | Yatırma | Çekme | Çekme | Çekme | Çekme |
| Limit aşılmış mı? | H | E | H | E | H | E | H | E |
| İşlem kabul | X | | X | | X | | X | |
| İşlem ret | | X | | X | | X | | X |

#### Limit Karar Tablosu Test Sonuçları

| Kural | Test ID | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| K1 | BVA-04, BVA-05 | Kabul | Kabul | PASS |
| K2 | BVA-06 | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K3 | BVA-07, BVA-08 | Kabul | Kabul | PASS |
| K4 | BVA-09 | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K5 | BVA-13, BVA-14, BVA-19, BVA-20 | Kabul | Kabul | PASS |
| K6 | BVA-15, BVA-21 | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K7 | BVA-16, BVA-17, BVA-22, BVA-23 | Kabul | Limit altı kabul, limite eşit tutar ret | FAIL (H-04) |
| K8 | BVA-18, BVA-24 | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |

Sınır değer analizi kapsamında hazırlanan testler limit karar
tablosuyla eşleştirilmiştir. Aynı senaryolar için tekrar test
metodu oluşturulmamıştır.

Limit aşımı bulunan işlemler reddedilmiş ancak FAILED işlem
kayıtları oluşturulmamıştır (H-02). PREMIUM hesaplarda günlük
limite eşit çekim tutarının reddedildiği görülmüştür (H-04).

#### Ek Günlük Limit Kontrolleri

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| DT-14 | Transferin günlük çekim limitini etkilememesi | Kabul | Kabul | PASS |
| DT-15 | STANDARD başarısız çekimin limiti etkilememesi | Kabul | Henüz doğrulanmadı | - |
| DT-16 | PREMIUM başarısız çekimin limiti etkilememesi | Kabul | Henüz doğrulanmadı | - |



#### Transfer Testlerinin Özeti

- Toplam test sayısı: 14
- Başarılı test sayısı: 11
- Başarısız test sayısı: 3
- Beklenmeyen istisna sayısı: 0
- Atlanan test sayısı: 0
- Test çalıştırma süresi: 11,328 saniye

Başarılı transferlerde hesap bakiyeleri ve işlem kayıtları
kontrol edilmiştir. Reddedilen transferlerde mevcut hesapların
bakiye ve durumlarının korunması kontrol edilmiştir.

Kapalı kaynak hesabın bakiyesi sıfır olduğundan DT-10
senaryosunda yetersiz bakiye koşulu da bulunmaktadır.
Bu nedenle reddin kesin nedeni bu test ile ayrıştırılamamıştır.

![Transfer karar tablosu testleri](img/dt-transfer-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/dt-transfer-testleri.txt)

### 2.4 Durum Geçiş Testleri

Hesapların ACTIVE, FROZEN ve CLOSED durumları arasındaki
geçişler gereksinim belgesinde tanımlanan durum geçiş
kuralları esas alınarak test edilmiştir.

Geçerli ve geçersiz olmak üzere toplam 11 durum geçişi
incelenmiştir. İşlem öncesindeki ve sonrasındaki hesap
durumu ile hesap bakiyesi kontrol edilmiştir.

| Test ID | Başlangıç Durumu | Olay | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|
| ST-01 | ACTIVE | Dondurma | FROZEN | FROZEN | PASS |
| ST-02 | ACTIVE | Dondurmayı kaldırma | Ret | Ret | PASS |
| ST-03 | ACTIVE | Kapatma (0 TL) | CLOSED | CLOSED | PASS |
| ST-04 | ACTIVE | Kapatma (1000 TL) | Ret | İstisna oluşmadı | FAIL (H-07) |
| ST-05 | FROZEN | Tekrar dondurma | Ret | İstisna oluşmadı | FAIL (H-08) |
| ST-06 | FROZEN | Dondurmayı kaldırma | ACTIVE | ACTIVE | PASS |
| ST-07 | FROZEN | Kapatma (0 TL) | CLOSED | CLOSED | PASS |
| ST-08 | FROZEN | Kapatma (1000 TL) | Ret | İstisna oluşmadı | FAIL (H-07) |
| ST-09 | CLOSED | Dondurma | Ret | Ret | PASS |
| ST-10 | CLOSED | Dondurmayı kaldırma | Ret | Ret | PASS |
| ST-11 | CLOSED | Tekrar kapatma | Ret | Ret | PASS |

#### Durum Geçiş Testlerinin Özeti

- Toplam test sayısı: 11
- Başarılı test sayısı: 8
- Assertion başarısızlığı: 3
- Beklenmeyen istisna: 0
- Atlanan test sayısı: 0
- Test çalıştırma süresi: 11,073 saniye

Tanımlanan 11 durum geçişinin tamamına yönelik test
senaryosu oluşturulmuştur.

Bakiyesi sıfır olmayan ACTIVE ve FROZEN hesapların
kapatılması sırasında beklenen istisnanın oluşmadığı
gözlemlenmiştir (H-07).

FROZEN durumundaki hesabın tekrar dondurulması sırasında
beklenen istisnanın oluşmadığı tespit edilmiştir (H-08).

Başarısız testlerde istisna kontrolünden sonraki
bakiye ve durum doğrulamaları çalışmamıştır.

![Durum geçiş testleri](img/st-durum-gecis-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/st-durum-gecis-testleri.txt)


### 2.5 Kara Kutu Testlerinin Genel Değerlendirmesi

H-02 kapsamında tespit edilen başarısız işlem kayıtlarının
oluşturulmaması hatası, işlem reddi ve bakiye kontrollerinden
ayrıştırılmıştır. Bu amaçla 11 bağımsız test eklenmiştir.

İşlemin reddedilmesi, bakiye ve hesap durumunun korunması
normal testlerde; FAILED işlem kaydının doğrulanması ise
ayrı hata etiketli testlerde gerçekleştirilmiştir.

| Ölçüt | Sonuç |
|---|---:|
| Toplam kara kutu testi | 67 |
| Başarılı normal test | 45 |
| Hata etiketli test | 22 |
| Assertion başarısızlığı | 19 |
| Beklenmeyen istisna | 3 |
| Atlanan test | 0 |
| Tespit edilen farklı hata | 8 |

Bu düzenleme sonucunda mevcut hata bulguları korunmuş,
testlerin bağımsızlığı ve gereksinim izlenebilirliği
iyileştirilmiştir.



## 3. Beyaz Kutu Testleri

Beyaz kutu testleri kapsamında AccountService ve TransactionService
sınıflarının kaynak kodları incelenmiştir. Koşul ifadeleri, karar
dalları, işlem kayıtları ve hesaplama yöntemleri analiz edilerek
JUnit 5 ile 28 test senaryosu hazırlanmıştır.

Testler sırasında mevcut uygulama kaynak kodunda değişiklik
yapılmamıştır.

### 3.1. Kod Kapsamı Sonuçları

Kod kapsamı ölçümleri JaCoCo 0.8.12 kullanılarak gerçekleştirilmiştir.
Normal testler ve hata etiketli testlerin kapsam verileri birlikte
değerlendirilmiştir.

| Kapsam Ölçütü | Başlangıç | Nihai Sonuç |
|---|---:|---:|
| Service Branch Coverage | %79 | %100 |
| Service Instruction Coverage | %87 | %100 |
| Service Line Coverage | - | %100 |
| Proje Geneli Branch Coverage | %75 | %96 |
| Proje Geneli Instruction Coverage | %58 | %66 |

| Sınıf | Kapsanan Dal | Kapsanmayan Dal | Dal Kapsamı | Satır Kapsamı |
|---|---:|---:|---:|---:|
| AccountService | 48 | 0 | %100 | %100 |
| TransactionService | 0 | 0 | N/A | %100 |
| Service paketi | 48 | 0 | %100 | %100 |

TransactionService sınıfında JaCoCo tarafından ölçülen karar dalı
bulunmadığından dal kapsamı N/A olarak gösterilmektedir.

Service paketinde bulunan 121 satırın ve 26 metodun tamamı
kapsanmıştır. Proje yönergesinde belirtilen minimum %80 dal
kapsamı hedefi karşılanmıştır.

### 3.2. Test Edilen Metotlar ve Karar Dalları

| Metot | Dal / Koşul | Test ID | Kapsandı mı? |
|---|---|---|---|
| createAccount | Null hesap sahibi | WB-01 | Evet |
| createAccount | Boş hesap sahibi | WB-02 | Evet |
| createAccount | Geçersiz hesap türü | WB-03 | Evet |
| createAccount | Null başlangıç bakiyesi | WB-04 | Evet |
| createAccount | Negatif başlangıç bakiyesi | WB-05 | Evet* |
| deposit | Null işlem tutarı | WB-06 | Evet |
| withdraw | Null işlem tutarı | WB-07 | Evet |
| withdraw | Sıfır işlem tutarı | WB-08 | Evet |
| withdraw | Negatif işlem tutarı | WB-09 | Evet |
| withdraw | FROZEN hesap | WB-10 | Evet* |
| withdraw | CLOSED hesap | WB-11 | Evet* |
| transfer | Null işlem tutarı | WB-12 | Evet |
| calculateInterest | STANDARD faiz hesabı | WB-13 | Evet |
| calculateInterest | PREMIUM faiz hesabı | WB-14 | Evet |
| calculateInterest | FROZEN hesap | WB-15 | Evet |
| calculateInterest | CLOSED hesap | WB-16 | Evet |
| withdraw | STANDARD günlük limit | WB-17 | Evet |
| withdraw | PREMIUM günlük limit | WB-18 | Evet |
| getAccount | Mevcut olmayan hesap | WB-19 | Evet |
| getAllAccounts | Hesap listeleme | WB-20 | Evet |
| getTransactionHistory | Boş işlem geçmişi | WB-21 | Evet |
| getTransactionHistory | Mevcut olmayan hesap | WB-22 | Evet |
| record | İşlem kaydının oluşturulması | WB-23 | Evet |
| getHistory | İşlem geçmişinin sıralanması | WB-24 | Evet |
| getHistory | Boş işlem geçmişi | WB-25 | Evet |
| getDailyWithdrawalTotal | Başarılı çekimlerin toplamı | WB-26 | Evet |
| getDailyWithdrawalTotal | Diğer işlemlerin hariç tutulması | WB-27 | Evet |
| getDailyWithdrawalTotal | Önceki günün işlemleri | WB-28 | Evet* |

* İlgili davranış test edilmiştir ancak gerekli kontrol kaynak
kodunda bulunmamaktadır. Bu satırlar mevcut bir karar dalının
kapsandığı anlamına gelmemektedir.

### 3.3. Test Sonuçları

| Test Sınıfı | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| AccountServiceWhiteBoxTest | 22 | 17 | 5 |
| TransactionServiceWhiteBoxTest | 6 | 5 | 1 |
| Toplam | 28 | 22 | 6 |

Başarısız olan altı beyaz kutu testi @Tag("hata") ile
işaretlenmiştir.

Kara kutu ve beyaz kutu testlerinin birlikte çalıştırılması
sonucunda:

- Toplam test sayısı: 84
- Başarılı normal test sayısı: 56
- Hata etiketli test sayısı: 28
- Normal test çalıştırması: BUILD SUCCESS
- Hata etiketli test çalıştırması: BUILD FAILURE
- Assertion failure sayısı: 25
- Beklenmeyen istisna sayısı: 3

Beyaz kutu testleri sonucunda H-09, H-10, H-11 ve H-12
hataları doğrulanmıştır.

### Kara Kutu ve Beyaz Kutu Birleşik Test Sonuçları

| Test Sınıfı | Toplam | Başarılı | Failures | Errors |
|---|---:|---:|---:|---:|
| AccountServiceBlackBoxTest | 67 | 45 | 19 | 3 |
| AccountServiceWhiteBoxTest | 22 | 17 | 5 | 0 |
| TransactionServiceWhiteBoxTest | 6 | 5 | 1 | 0 |
| **Toplam** | **95** | **67** | **25** | **3** |

- Normal test çalıştırması: BUILD SUCCESS
- Hata etiketli test çalıştırması: BUILD FAILURE (beklenen)
- Servis katmanı komut kapsamı: %100
- Servis katmanı dal kapsamı: %100
- Proje geneli komut kapsamı: %66
- Proje geneli dal kapsamı: %96
- Servis katmanı kapsanan satır sayısı: 121/121
- Servis katmanı kapsanan metot sayısı: 26/26
- Tespit edilen farklı hata sayısı: 12

**Test kanıtları:**

- [Normal test sonuçları](test-sonuclari/nihai-normal-testler.txt)
- [Hata testlerinin sonuçları](test-sonuclari/nihai-hata-testleri.txt)
- [JaCoCo CSV raporu](kapsama/jacoco.csv)
- [JaCoCo kapsam ekran görüntüsü](img/whitebox-kapsam-sonucu.png)
### 3.4. Kapsanmayan Dalların Değerlendirilmesi

Service paketinde JaCoCo tarafından ölçülen 48 karar dalının
tamamı kapsanmıştır. Bu nedenle service paketinde kapsanmayan
karar dalı bulunmamaktadır.

Ancak %100 kod kapsamı uygulamanın hatasız olduğunu
göstermemektedir. Kaynak kodunda bulunmayan kontroller ve yanlış
uygulanan iş kuralları nedeniyle yüksek kapsam oranına rağmen
başarısız testler bulunmaktadır.

### 3.5. Test Kanıtları

![Nihai JaCoCo kapsam raporu](img/whitebox-kapsam-sonucu.png)

- [JaCoCo CSV raporu](kapsama/jacoco.csv)
- [Normal test sonuçları](test-sonuclari/whitebox-normal-testler.txt)
- [Hata etiketli test sonuçları](test-sonuclari/whitebox-hata-testleri.txt)

## 4. TDD Uygulaması

### 4.1. Geliştirilen Yeni Özellik

Ödev rehberinin 5.3. bölümünde önerilen özelliklerden hesap
sahibinin adına göre hesap arama özelliği seçilmiştir.

**Endpoint:** `GET /api/accounts?owner=Ayşe`

Bu özellik sayesinde kullanıcılar hesap sahibinin adına göre
hesapları filtreleyebilmektedir.

Yeni özellik için aşağıdaki davranışlar belirlenmiştir:

- Tam isimle arama yapılabilmelidir.
- İsmin bir bölümüyle arama yapılabilmelidir.
- Arama büyük/küçük harf duyarsız olmalıdır.
- Eşleşme bulunmadığında boş liste döndürülmelidir.
- Birden fazla eşleşme varsa eşleşen hesaplar döndürülmelidir.
- `owner` parametresi verilmediğinde mevcut hesap listeleme
  davranışı korunmalıdır.

Kısmi eşleşme ve büyük/küçük harf duyarsız arama, yeni
özelliğin geliştirilmesi sırasında belirlenen tasarım kararlarıdır.

Geliştirme sürecinde uygulamadaki mevcut kasıtlı hatalar
düzeltilmemiştir.

**Test sınıfı:** `AccountSearchTddTest.java`

**Test teknolojileri:** JUnit 5, Spring Boot Test, MockMvc ve JsonPath.

### 4.2. Test Senaryoları

| Test ID | Test Metodu | Beklenen Sonuç |
|---|---|---|
| TDD-01 | `searchOwner_tamIsim_hesapBulunmali` | Tam isimle eşleşen hesap döndürülür. |
| TDD-02 | `searchOwner_kismiIsim_hesapBulunmali` | Kısmi isimle eşleşen hesap döndürülür. |
| TDD-03 | `searchOwner_harfFarkliligi_hesapBulunmali` | Harf farklılığına rağmen hesap bulunur. |
| TDD-04 | `searchOwner_eslesmeYok_bosListeDonmeli` | Boş JSON listesi döndürülür. |
| TDD-05 | `searchOwner_birdenFazlaEslesme_tumHesaplarDonmeli` | İki eşleşme için iki hesap döndürülür. |

Testlerde birbirinden farklı hesap sahibi isimleri kullanılarak
ortak veritabanından kaynaklanabilecek test etkileşimlerinin
önüne geçilmesi amaçlanmıştır.

### 4.3. RED (Kırmızı) Aşaması

İlk aşamada uygulama koduna müdahale edilmeden yeni özelliğin
beklenen davranışlarını doğrulayan beş test yazılmıştır.

Testler aşağıdaki komut ile çalıştırılmıştır:

`mvn -Dtest=AccountSearchTddTest test`

Mevcut uygulamada `owner` parametresine göre filtreleme
yapılmadığı için bütün hesaplar döndürülmüş ve beş testin
tamamı başarısız olmuştur.

| Test ID | Beklenen Hesap Sayısı | Gerçekleşen Hesap Sayısı | Sonuç |
|---|---:|---:|---|
| TDD-01 | 1 | 3 | FAIL |
| TDD-02 | 1 | 4 | FAIL |
| TDD-03 | 1 | 5 | FAIL |
| TDD-04 | 0 | 1 | FAIL |
| TDD-05 | 2 | 8 | FAIL |

**Test çıktısı:**

    Tests run: 5, Failures: 5, Errors: 0, Skipped: 0
    BUILD FAILURE

Örnek hata çıktısı:

    JSON path "$.length()" expected:<2> but was:<8>

Testlerin başarısızlığı derleme veya çalışma ortamı hatasından
değil, yeni arama özelliğinin henüz geliştirilmemiş olmasından
kaynaklanmaktadır.

Bu testler mevcut kasıtlı hataları değil, yeni geliştirilecek
özelliği doğruladığından `@Tag("hata")` ile işaretlenmemiştir.

**Commit hash:** `4aa0cd3`

**Commit mesajı:**
`test(red): hesap sahibi aramasi icin basarisiz testler`

**Test çıktısı dosyası:**
[tdd-red.txt](test-sonuclari/tdd-red.txt)

![TDD RED test sonuçları](img/tdd-red.png)

### 4.4. GREEN (Yeşil) Aşaması

Bu aşamada RED aşamasında yazılan testleri başarılı hale
getirecek minimum uygulama kodu geliştirilmiştir.

Yapılan değişiklikler:

- `AccountController.java` dosyasındaki hesap listeleme
  metoduna isteğe bağlı `owner` parametresi eklenmiştir.
- `AccountService.java` dosyasına `searchAccountsByOwner()`
  metodu eklenmiştir.
- Hesap sahibi isimleri `Locale.ROOT` kullanılarak küçük
  harfe dönüştürülmüş ve `contains()` metodu ile kısmi
  eşleşme kontrolü yapılmıştır.
- `owner` parametresi verilmediğinde mevcut hesap listeleme
  davranışı korunmuştur.

Bu aşamada filtreleme işlemi Java Stream API kullanılarak
servis katmanında gerçekleştirilmiştir.

RED aşamasında yazılan testler değiştirilmeden tekrar
çalıştırılmıştır.

**Test çıktısı:**

    Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Beş testin tamamı başarılı olmuş ve yeni özelliğin test edilen
gereksinimleri karşıladığı doğrulanmıştır.

**Commit hash:** `7b86206`

**Commit mesajı:**
`feat(green): hesap sahibi arama ozelligini ekle`

**Test çıktısı dosyası:**
[tdd-green.txt](test-sonuclari/tdd-green.txt)

![TDD GREEN test sonuçları](img/tdd-green.png)

### 4.5. REFACTOR (Yeniden Düzenleme) Aşaması

GREEN aşamasında kullanılan çözüm, bütün hesapları
veritabanından alarak Java tarafında filtrelemekteydi.
Bu yaklaşımın hesap sayısı arttığında gereksiz veri
aktarımına neden olabileceği değerlendirilmiştir.

Bu nedenle filtreleme işlemi Repository katmanına taşınmıştır.

`AccountRepository.java` dosyasına aşağıdaki Spring Data JPA
sorgu metodu eklenmiştir:

    List<Account> findByOwnerNameContainingIgnoreCase(String ownerName);

`AccountService.java` dosyasındaki arama metodu aşağıdaki
şekilde sadeleştirilmiştir:

    @Transactional(readOnly = true)
    public List<Account> searchAccountsByOwner(String owner) {
        return accountRepository.findByOwnerNameContainingIgnoreCase(owner);
    }

Bu düzenleme sonucunda filtreleme işlemi veritabanı
katmanında gerçekleştirilmeye başlanmıştır.

| Karşılaştırma | GREEN | REFACTOR |
|---|---|---|
| Filtreleme katmanı | Service | Repository / Veritabanı |
| Veri getirme | Bütün hesaplar | Eşleşen hesaplar |
| Filtreleme yöntemi | Java Stream API | Spring Data JPA |
| Servis kodu | Stream ve filtreleme işlemleri | Tek repository çağrısı |
| Test edilen davranış | Aynı | Aynı |

Yeniden düzenleme sırasında test senaryoları değiştirilmemiştir.

**Test çıktısı:**

    Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Beş testin tamamının başarılı olması, yeniden düzenleme
sonrasında test edilen davranışların korunduğunu göstermektedir.

Performans iyileştirmesi amacıyla gereksiz veri aktarımı
azaltılmıştır. Ancak bu özellik için ayrıca performans
ölçümü yapılmadığından sayısal bir hız artışı belirtilmemiştir.

**Commit hash:** `f743531`

**Commit mesajı:**
`refactor: hesap sahibi filtrelemesini repository katmanina tasi`

**Test çıktısı dosyası:**
[tdd-refactor.txt](test-sonuclari/tdd-refactor.txt)

![TDD REFACTOR test sonuçları](img/tdd-refactor.png)

### 4.6. TDD Döngüsü Sonuçları

| Test ID | RED | GREEN | REFACTOR |
|---|---|---|---|
| TDD-01 | FAIL | PASS | PASS |
| TDD-02 | FAIL | PASS | PASS |
| TDD-03 | FAIL | PASS | PASS |
| TDD-04 | FAIL | PASS | PASS |
| TDD-05 | FAIL | PASS | PASS |
| Başarılı test sayısı | 0/5 | 5/5 | 5/5 |

#### Commit Geçmişi

| Aşama | Commit Hash | Commit Mesajı |
|---|---|---|
| RED | `4aa0cd3` | test(red): hesap sahibi aramasi icin basarisiz testler |
| GREEN | `7b86206` | feat(green): hesap sahibi arama ozelligini ekle |
| REFACTOR | `f743531` | refactor: hesap sahibi filtrelemesini repository katmanina tasi |

### 4.7. Regresyon Testi

Yeni özelliğin daha önce başarılı olan kara kutu ve beyaz
kutu testlerini olumsuz etkileyip etkilemediğini belirlemek
amacıyla regresyon testi gerçekleştirilmiştir.

Bu çalıştırmada kasıtlı hataları yakalayan `hata` etiketli
testler hariç tutulmuştur.

| Test Sınıfı | Çalıştırılan | Başarılı | Başarısız |
|---|---:|---:|---:|
| AccountServiceBlackBoxTest | 45 | 45 | 0 |
| AccountServiceWhiteBoxTest | 17 | 17 | 0 |
| TransactionServiceWhiteBoxTest | 5 | 5 | 0 |
| AccountSearchTddTest | 5 | 5 | 0 |
| **Toplam** | **72** | **72** | **0** |

**Regresyon testi çıktısı:**

    Tests run: 72, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

**Checkstyle sonucu:**

    You have 0 Checkstyle violations.
    BUILD SUCCESS

**Regresyon testi çıktı dosyası:**
[tdd-regresyon.txt](test-sonuclari/tdd-regresyon.txt)

### 4.8. Değerlendirme

TDD kapsamında yeni bir hesap sahibi arama özelliği,
Kırmızı - Yeşil - Yeniden Düzenleme döngüsü uygulanarak
geliştirilmiştir.

Öncelikle beklenen davranışlar testlerle tanımlanmış,
ardından testleri başarılı hale getiren minimum kod
geliştirilmiş ve son olarak kod yeniden düzenlenmiştir.

Her aşama ayrı bir Git commit'i ile kayıt altına alınmıştır.

Regresyon testinde 72 testin tamamının başarılı olması,
yeni özelliğin daha önce başarılı olan testler kapsamında
bir gerilemeye neden olmadığını göstermektedir.

TDD çalışması sırasında mevcut kasıtlı hatalara yönelik
herhangi bir düzeltme yapılmamıştır.

Test kapsamı beş arama senaryosuyla sınırlıdır. Türkçeye
özgü karakterlerin harf dönüşümleri ve boş arama parametresi
ayrıca test edilmemiştir.

## 5. BDD / Cucumber Senaryoları

### 5.1. Test Yaklaşımı

Davranış Odaklı Geliştirme (Behavior Driven Development - BDD)
kapsamında BankAccount API uygulamasının temel işlevleri,
kullanıcı davranışlarını temsil eden senaryolarla test edilmiştir.

Test senaryoları Cucumber 7.18.1, Gherkin, JUnit 5 ve
Spring Boot Test kullanılarak hazırlanmıştır.

Senaryolar, GEREKSINIMLER.md belgesinde tanımlanan iş
kuralları esas alınarak oluşturulmuştur.

Gherkin senaryolarında aşağıdaki yapı kullanılmıştır:

- Given: İşlemin başlangıç koşulları.
- When: Kullanıcının gerçekleştirdiği işlem.
- Then: İşlem sonucunda beklenen davranış.
- And: Ek koşullar ve doğrulamalar.
- Scenario Outline: Parametreli test senaryoları.
- Examples: Parametreli senaryoların test verileri.

Senaryolar Türkçe iş diliyle yazılmış, uygulama koduna ait
teknik ayrıntılar feature dosyalarına dahil edilmemiştir.

Ödev rehberinin 5.4. bölümüne uygun olarak mevcut örnek
dosya dışında beş yeni feature dosyası hazırlanmıştır.

### 5.2. Feature Dosyaları ve Sonuçları

| Feature Dosyası | Gereksinim | Senaryo Sayısı | Açıklama | PASS | FAIL / ERROR |
|---|---|---:|---|---:|---:|
| hesap_acma.feature | R-1 | 5 | Hesap oluşturma ve giriş doğrulama | 4 | 1 |
| para_cekme.feature | R-3 | 6 | Para çekme, bakiye ve günlük limitler | 3 | 3 |
| transfer.feature | R-4 | 6 | Hesaplar arası transfer ve hesap durumları | 3 | 3 |
| hesap_durumu.feature | R-5, R-6, R-7 | 6 | Dondurma, aktifleştirme ve kapatma | 4 | 2 |
| faiz.feature | R-8 | 4 | Aylık faiz hesaplama ve hesap durumu | 2 | 2 |
| **Yeni senaryolar toplamı** | | **27** | | **16** | **11** |
| ornek_senaryo.feature | R-2 | 2 | Öğretim elemanı tarafından verilen örnek | 2 | 0 |
| **Genel toplam** | | **29** | | **18** | **11** |

Scenario Outline yapısındaki her Examples satırı ayrı bir
çalıştırılabilir test senaryosu olarak değerlendirilmiştir.

### 5.3. Adım Tanımları

Feature dosyaları aşağıdaki dizinde bulunmaktadır:

`src/test/resources/features/`

Java adım tanımları aşağıdaki pakette oluşturulmuştur:

`tr.edu.sakarya.bil002.bdd`

| Feature Dosyası | Adım Tanımı Sınıfı |
|---|---|
| hesap_acma.feature | HesapAcmaAdimlari.java |
| para_cekme.feature | ParaCekmeAdimlari.java |
| transfer.feature | TransferAdimlari.java |
| hesap_durumu.feature | HesapDurumuAdimlari.java |
| faiz.feature | FaizAdimlari.java |

Mevcut CucumberRunnerTest ve CucumberSpringConfiguration
sınıfları kullanılmıştır.

Örnek feature dosyası ve ParaYatirmaAdimlari sınıfı
korunmuştur.

Her senaryo için bağımsız hesaplar oluşturulmuş ve
senaryoların birbirlerinin verilerine bağımlı olması
önlenmeye çalışılmıştır.

Parasal değerlerin karşılaştırılmasında 0.001 tolerans
kullanılmıştır.

### 5.4. Senaryo Bazında Test Sonuçları

#### 5.4.1. Hesap Açma

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| BDD-01 | STANDARD hesap açma | Hesap oluşturulur | Hesap oluşturuldu | PASS |
| BDD-02 | PREMIUM hesap açma | Hesap oluşturulur | Hesap oluşturuldu | PASS |
| BDD-03 | Boş müşteri adı | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-04 | Geçersiz hesap türü | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-05 | Negatif başlangıç bakiyesi | İşlem reddedilir | Hesap oluşturuldu | FAIL - H-09 |

#### 5.4.2. Para Çekme

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| BDD-06 | Geçerli miktarda para çekme | İşlem başarılı, bakiye azalır | İşlem başarılı | PASS |
| BDD-07 | Bakiyeden fazla para çekme | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-08 | Bakiyenin tamamını çekme | İşlem başarılı, bakiye sıfır olur | Yetersiz bakiye hatası | ERROR - H-03 |
| BDD-09 | STANDARD günlük limitinde çekim | İşlem başarılı | İşlem başarılı | PASS |
| BDD-10 | PREMIUM günlük limitinde çekim | İşlem başarılı | Günlük limit aşıldı hatası | ERROR - H-04 |
| BDD-11 | Dondurulmuş hesaptan çekim | İşlem reddedilir | İşlem başarılı oldu | FAIL - H-10 |

#### 5.4.3. Transfer

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| BDD-12 | İki aktif hesap arasında transfer | Transfer başarılı, bakiyeler güncellenir | Transfer başarılı | PASS |
| BDD-13 | Yetersiz bakiye ile transfer | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-14 | Dondurulmuş kaynak hesaptan transfer | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-15 | Dondurulmuş hedef hesaba transfer | İşlem reddedilir | Transfer başarılı oldu | FAIL - H-05 |
| BDD-16 | Kapalı hedef hesaba transfer | İşlem reddedilir | Transfer başarılı oldu | FAIL - H-05 |
| BDD-17 | Aynı hesaba transfer | İşlem reddedilir | Transfer başarılı oldu | FAIL - H-06 |

#### 5.4.4. Hesap Durumu

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| BDD-18 | Aktif hesabı dondurma | FROZEN | FROZEN | PASS |
| BDD-19 | Dondurulmuş hesabı aktifleştirme | ACTIVE | ACTIVE | PASS |
| BDD-20 | Sıfır bakiyeli hesabı kapatma | CLOSED | CLOSED | PASS |
| BDD-21 | Bakiyeli hesabı kapatma | İşlem reddedilir | Hesap kapatıldı | FAIL - H-07 |
| BDD-22 | Dondurulmuş hesabı tekrar dondurma | İşlem reddedilir | İşlem başarılı oldu | FAIL - H-08 |
| BDD-23 | Kapalı hesabı aktifleştirme | İşlem reddedilir | İşlem reddedildi | PASS |

#### 5.4.5. Faiz Hesaplama

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| BDD-24 | STANDARD hesap aylık faiz | 1002.50 TL | 1002.00 TL | FAIL - H-11 |
| BDD-25 | PREMIUM hesap aylık faiz | 1004.17 TL | 1004.00 TL | FAIL - H-11 |
| BDD-26 | Dondurulmuş hesaba faiz | İşlem reddedilir | İşlem reddedildi | PASS |
| BDD-27 | Kapalı hesaba faiz | İşlem reddedilir | İşlem reddedildi | PASS |

### 5.5. Normal Senaryoların Çalıştırılması

Kasıtlı hataları doğrulayan @hata etiketli senaryolar
hariç tutularak normal senaryolar çalıştırılmıştır.

Kullanılan Maven komutu:

    mvn -Dtest=CucumberRunnerTest -DexcludedGroups=hata test

Test çıktısı:

    Tests run: 18, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Hazırlanan 16 normal senaryo ve mevcut iki örnek senaryonun
tamamı başarılı olmuştur.

![Normal BDD test sonuçları](img/bdd-normal-testler.png)

Test çıktısı:
[bdd-normal-testler.txt](test-sonuclari/bdd-normal-testler.txt)

Cucumber HTML raporu:
[bdd-normal-rapor.html](test-sonuclari/bdd-normal-rapor.html)

### 5.6. Hata Etiketli Senaryoların Çalıştırılması

Uygulamadaki kasıtlı hataları ortaya çıkaran senaryolar
@hata etiketiyle işaretlenmiştir.

Kullanılan Maven komutu:

    mvn -Dtest=CucumberRunnerTest -Dgroups=hata test

Test çıktısı:

    Tests run: 11, Failures: 9, Errors: 2, Skipped: 0
    BUILD FAILURE

Dokuz senaryo assertion başarısızlığı, iki senaryo ise
başarılı olması gereken işlemlerde uygulamanın exception
fırlatması nedeniyle başarısız olmuştur.

BDD-08 senaryosunda bakiyenin tamamının çekilmesi sırasında
yetersiz bakiye hatası alınmıştır.

BDD-10 senaryosunda PREMIUM hesabın günlük çekim limitine
eşit miktarda para çekilirken limit aşımı hatası alınmıştır.

Bu sonuçlar uygulamanın gereksinimlere aykırı davranışlarından
kaynaklanmaktadır.

Hata etiketli senaryoların başarısız olması beklenen bir
sonuçtur. Testlerin başarılı olması için uygulamadaki
kasıtlı hatalar düzeltilmemiştir.

![Hata etiketli BDD test sonuçları](img/bdd-hata-testleri.png)

Test çıktısı:
[bdd-hata-testleri.txt](test-sonuclari/bdd-hata-testleri.txt)

Cucumber HTML raporu:
[bdd-hata-rapor.html](test-sonuclari/bdd-hata-rapor.html)

### 5.7. BDD ile Doğrulanan Hata Bulguları

| Hata No | Açıklama | İlgili BDD Senaryoları |
|---|---|---|
| H-03 | Bakiyenin tamamının çekilememesi | BDD-08 |
| H-04 | PREMIUM günlük limitine eşit çekimin reddedilmesi | BDD-10 |
| H-05 | Aktif olmayan hedef hesaba transfer yapılabilmesi | BDD-15, BDD-16 |
| H-06 | Aynı hesaba transfer yapılabilmesi | BDD-17 |
| H-07 | Bakiyeli hesabın kapatılabilmesi | BDD-21 |
| H-08 | Dondurulmuş hesabın tekrar dondurulabilmesi | BDD-22 |
| H-09 | Negatif başlangıç bakiyeli hesap oluşturulabilmesi | BDD-05 |
| H-10 | Dondurulmuş hesaptan para çekilebilmesi | BDD-11 |
| H-11 | Aylık faiz hesaplamasında hassasiyet kaybı | BDD-24, BDD-25 |

BDD testleriyle daha önce kara kutu ve beyaz kutu
teknikleriyle belirlenen dokuz farklı hata bulgusu yeniden
doğrulanmıştır.

Bu bulgular mevcut hata numaralarıyla ilişkilendirilmiş,
aynı hatalar için yeni hata numaraları oluşturulmamıştır.

### 5.8. Checkstyle Kontrolü

BDD adım tanımları eklendikten sonra Checkstyle kontrolü
gerçekleştirilmiştir.

Kullanılan komut:

    mvn checkstyle:check

Sonuç:

    You have 0 Checkstyle violations.
    BUILD SUCCESS

### 5.9. Genel Değerlendirme

| Ölçüt | Sonuç |
|---|---:|
| Yeni feature dosyası | 5 |
| Yeni Java adım tanımı sınıfı | 5 |
| Yeni çalıştırılabilir senaryo | 27 |
| Mevcut örnek senaryo | 2 |
| Toplam çalıştırılabilir senaryo | 29 |
| Başarılı senaryo | 18 |
| Assertion başarısızlığı | 9 |
| Exception kaynaklı başarısızlık | 2 |
| Atlanan senaryo | 0 |
| Yeniden doğrulanan farklı hata bulgusu | 9 |
| Checkstyle ihlali | 0 |

BDD çalışması kapsamında uygulamanın temel işlevleri
kullanıcı davranışları üzerinden test edilmiştir.

Normal senaryoların tamamı başarılı olmuş, hata etiketli
senaryolar ise gereksinimlere aykırı davranışları ortaya
çıkarmıştır.

Normal ve hata etiketli senaryoların ayrı çalıştırılması
başarıyla gerçekleştirilmiş ve her iki çalıştırma için
Cucumber HTML raporları saklanmıştır.

Ödev rehberinin 5.4. bölümünde belirtilen feature dosyası,
senaryo, adım tanımı ve iş dili gereksinimleri karşılanmıştır.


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
|---|---|---|---|
| H-01 | Sıfır TL yatırma işleminin reddedilmemesi | EP, BVA | Orta |
| H-02 | Reddedilen işlemlerin geçmişe kaydedilmemesi | EP, BVA, Karar Tablosu | Düşük |
| H-03 | Bakiyenin tamamının çekilememesi | BVA, Karar Tablosu | Orta |
| H-04 | PREMIUM günlük çekim limitinin yanlış uygulanması | BVA | Orta |
| H-05 | Aktif olmayan hedef hesaba transfer yapılabilmesi | Karar Tablosu | Yüksek |
| H-06 | Aynı hesaba transfer yapılabilmesi | Karar Tablosu | Yüksek |
| H-07 | Bakiyesi bulunan hesabın kapatılabilmesi | Durum Geçişi | Yüksek |
| H-08 | Dondurulmuş hesabın tekrar dondurulabilmesi | Durum Geçişi | Yüksek |
| H-09 | Negatif başlangıç bakiyesinin reddedilmemesi | Beyaz Kutu | Yüksek |
| H-10 | Para çekme işleminde hesap durumunun kontrol edilmemesi | Beyaz Kutu | Yüksek |
| H-11 | Faiz hesaplamasında ondalık hassasiyet kaybı | Beyaz Kutu | Kritik |
| H-12 | Önceki günün çekimlerinin günlük limite dahil edilmesi | Beyaz Kutu | Orta |

BDD/Cucumber testleri sonucunda H-03 ile H-11 arasındaki
dokuz farklı hata bulgusu, kullanıcı davranışlarını temsil
eden senaryolar aracılığıyla yeniden doğrulanmıştır.

Aynı hatalar farklı test teknikleriyle tespit edildiğinden
yeni hata numaraları oluşturulmamıştır. Toplam benzersiz
hata bulgusu sayısı 12 olarak korunmuştur.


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

- **İlgili gereksinim:** R-2.7, R-3.8, Bölüm 6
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

- **İlgili gereksinim:** R-3.4
- **Test tekniği:** Sınır Değer Analizi (BVA)
- **Test ID:** BVA-11
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Test metodu:** `withdraw_tamBakiye_cekilebilmeli`
- **Test girdisi:** Aktif STANDARD hesap, 1000 TL başlangıç bakiyesi, 1000 TL çekme talebi.
- **Beklenen davranış:** İşlem başarılı olmalı, hesap bakiyesi 0 TL olmalı ve SUCCESS işlem kaydı oluşturulmalıdır.
- **Gerçekleşen davranış:** Sistem InsufficientBalance istisnası oluşturarak işlemi reddetmiştir.
- **Etki seviyesi:** Yüksek. Kullanıcı hesabındaki mevcut bakiyenin tamamını çekememektedir.

### H-04: PREMIUM Hesabın Günlük Çekim Limitine Eşit Tutarın Çekilememesi

- **İlgili gereksinim:** R-3.5, Bölüm 3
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

### H-05: Aktif Olmayan Hedef Hesaba Transferin Reddedilmemesi

- **İlgili gereksinim:** R-4.3
- **Test tekniği:** Karar Tablosu
- **Test ID:** DT-03, DT-11
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `transfer_hedefDondurulmus_reddedilmeli`
  - `transfer_hedefKapali_reddedilmeli`
- **Test girdileri:**
  - Aktif hesaptan dondurulmuş hesaba 250 TL transfer.
  - Aktif hesaptan kapalı hesaba 250 TL transfer.
- **Beklenen davranış:** Her iki hesap ACTIVE olmadığı için transfer reddedilmelidir.
- **Gerçekleşen davranış:** Her iki senaryoda da beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Hesap durumuna ilişkin zorunlu iş kuralı ihlal edilmektedir.

İki testte gözlemlenen gereksinim ihlali aynı hata başlığı
altında değerlendirilmiştir. Ortak kök neden henüz doğrulanmamıştır.

### H-06: Aynı Hesaba Transferin Reddedilmemesi

- **İlgili gereksinim:** R-4.4
- **Test tekniği:** Karar Tablosu
- **Test ID:** DT-04
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Test metodu:** `transfer_ayniHesap_reddedilmeli`
- **Test girdisi:** 1000 TL bakiyeli aktif hesaptan aynı hesaba 250 TL transfer.
- **Beklenen davranış:** Kaynak ve hedef hesap aynı olduğu için işlem reddedilmelidir.
- **Gerçekleşen davranış:** Beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Transfer işleminin temel iş kurallarından biri ihlal edilmektedir.

#### Transfer Hatalarının Kanıtları

![Transfer hata sonuçları](img/dt-transfer-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/dt-transfer-testleri.txt)

### H-07: Bakiyesi Sıfır Olmayan Hesapların Kapatılmasının Reddedilmemesi

- **İlgili gereksinim:** R-7, hesap kapatma kuralları
- **Test tekniği:** Durum Geçişi
- **Test ID:** ST-04, ST-08
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Hatayı yakalayan test metotları:**
  - `hesap_aktifBakiyeliHesapKapatilamaz`
  - `hesap_dondurulmusBakiyeliHesapKapatilamaz`
- **Test girdileri:**
  - 1000 TL bakiyeli ACTIVE hesabı kapatma.
  - 1000 TL bakiyeli FROZEN hesabı kapatma.
- **Beklenen davranış:** Bakiyesi sıfır olmayan hesapların kapatılması reddedilmeli, hesap bakiyesi ve durumu korunmalıdır.
- **Gerçekleşen davranış:** Her iki senaryoda da beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Hesap kapatma işlemine ilişkin finansal iş kuralı ihlal edilmektedir.

İki senaryoda gözlemlenen gereksinim ihlali aynı hata
başlığı altında değerlendirilmiştir. Ortak kök neden
henüz doğrulanmamıştır.

### H-08: Dondurulmuş Hesabın Tekrar Dondurulmasının Reddedilmemesi

- **İlgili gereksinim:** R-5, hesap dondurma kuralları
- **Test tekniği:** Durum Geçişi
- **Test ID:** ST-05
- **Test sınıfı:** AccountServiceBlackBoxTest
- **Test metodu:** `hesap_dondurulmusHesapTekrarDondurulamaz`
- **Test girdisi:** 1000 TL bakiyeli FROZEN durumundaki hesabı tekrar dondurma.
- **Beklenen davranış:** Yalnızca ACTIVE hesaplar dondurulabilmeli, FROZEN hesaba uygulanan dondurma işlemi reddedilmelidir.
- **Gerçekleşen davranış:** Beklenen istisna oluşmamıştır.
- **Etki seviyesi:** Yüksek. Hesap durum geçiş kuralları ihlal edilmektedir.
| H-09 | Negatif başlangıç bakiyesinin reddedilmemesi | Beyaz Kutu | Yüksek |
| H-10 | Para çekme işleminde hesap durumunun kontrol edilmemesi | Beyaz Kutu | Yüksek |
| H-11 | Faiz hesaplamasında ondalık hassasiyet kaybı | Beyaz Kutu | Yüksek |
| H-12 | Önceki günün çekimlerinin günlük limite dahil edilmesi | Beyaz Kutu | Yüksek |




#### Durum Geçiş Hatalarının Kanıtları

![Durum geçiş hata sonuçları](img/st-durum-gecis-testleri.png)

[Ayrıntılı test çıktısı](test-sonuclari/st-durum-gecis-testleri.txt)

### H-09: Negatif Başlangıç Bakiyesinin Reddedilmemesi

- **İlgili gereksinim:** R-1.4
- **Test tekniği:** Beyaz Kutu
- **Test ID:** WB-05
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Test metodu:** `createAccount_negatifBakiye_reddedilmeli`
- **Test girdisi:** STANDARD hesap, -100 TL başlangıç bakiyesi.
- **Beklenen davranış:** Negatif başlangıç bakiyesi reddedilmelidir.
- **Gerçekleşen davranış:** Beklenen IllegalArgumentException oluşmamıştır.
- **Kök neden:** createAccount metodunda negatif başlangıç bakiyesi kontrolü bulunmamaktadır.
- **Etki seviyesi:** Yüksek. Hesap oluşturma işlemine ilişkin finansal iş kuralı ihlal edilmektedir.

### H-10: Para Çekme İşleminde Hesap Durumunun Kontrol Edilmemesi

- **İlgili gereksinim:** R-3.3
- **Test tekniği:** Beyaz Kutu
- **Test ID:** WB-10, WB-11
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Hatayı yakalayan test metotları:**
  - `withdraw_dondurulmusHesap_reddedilmeli`
  - `withdraw_kapaliHesap_reddedilmeli`
- **Test girdileri:**
  - 1000 TL bakiyeli FROZEN hesaptan 100 TL çekme.
  - 0 TL bakiyeli CLOSED hesaptan 100 TL çekme.
- **Beklenen davranış:** ACTIVE olmayan hesaplardan para çekme işlemi hesap durumu nedeniyle reddedilmelidir.
- **Gerçekleşen davranış:** FROZEN hesapta beklenen istisna oluşmamıştır. CLOSED hesapta ise InvalidAccountStateException yerine InsufficientBalanceException oluşmuştur.
- **Kök neden:** withdraw metodunda hesabın ACTIVE durumda olup olmadığı kontrol edilmemektedir.
- **Etki seviyesi:** Yüksek. Hesap durumuna ilişkin işlem kısıtlamaları uygulanmamaktadır.

### H-11: Faiz Hesaplamasında Ondalık Hassasiyet Kaybı

- **İlgili gereksinim:** R-8, aylık faiz hesaplama kuralları
- **Test tekniği:** Beyaz Kutu
- **Test ID:** WB-13, WB-14
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Hatayı yakalayan test metotları:**
  - `calculateInterest_standartHesap_dogruFaiz`
  - `calculateInterest_premiumHesap_dogruFaiz`
- **Test girdisi:** 1000 TL bakiyeli STANDARD ve PREMIUM hesaplar.
- **Beklenen davranış:** Faiz tutarı iki ondalık basamak hassasiyetinde hesaplanmalıdır.
- **Gerçekleşen davranış:**
  - STANDARD: 1002,50 TL yerine 1002,00 TL.
  - PREMIUM: 1004,17 TL yerine 1004,00 TL.
- **Kök neden:** Faiz hesaplamasında tam sayı dönüşümü nedeniyle ondalık kısmın kaybolması.
- **Etki seviyesi:** Yüksek. Müşteri hesabına eksik faiz uygulanmaktadır.

#### Beyaz Kutu Hata Kanıtları

![Beyaz kutu test sonuçları](img/whitebox-ilk-test-sonuclari.png)

[Ayrıntılı test çıktısı](test-sonuclari/whitebox-ilk-test-sonuclari.txt)

### H-09: Negatif Başlangıç Bakiyesinin Reddedilmemesi

- **İlgili gereksinim:** R-1.4
- **Test ID:** WB-05
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Test metodu:** `createAccount_negatifBakiye_reddedilmeli`
- **Test girdisi:** -100 TL başlangıç bakiyeli STANDARD hesap.
- **Beklenen davranış:** Hesap oluşturma işlemi reddedilmelidir.
- **Gerçekleşen davranış:** Beklenen istisna oluşmamıştır.
- **Kök neden:** Negatif başlangıç bakiyesi kontrolünün bulunmaması.
- **Etki seviyesi:** Yüksek.

### H-10: Para Çekme İşleminde Hesap Durumunun Kontrol Edilmemesi

- **İlgili gereksinim:** R-3.3
- **Test ID:** WB-10, WB-11
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Test metotları:**
  - `withdraw_dondurulmusHesap_reddedilmeli`
  - `withdraw_kapaliHesap_reddedilmeli`
- **Beklenen davranış:** ACTIVE olmayan hesaplardan para çekme
  işlemi hesap durumu nedeniyle reddedilmelidir.
- **Gerçekleşen davranış:** FROZEN hesapta beklenen istisna
  oluşmamıştır. CLOSED hesapta ise hesap durumu hatası yerine
  yetersiz bakiye hatası oluşmuştur.
- **Kök neden:** withdraw metodunda hesap durumunun
  kontrol edilmemesi.
- **Etki seviyesi:** Yüksek.

### H-11: Faiz Hesaplamasında Ondalık Hassasiyet Kaybı

- **İlgili gereksinim:** R-8.3, R-8.4
- **Test tekniği:** Beyaz Kutu
- **Test ID:** WB-13, WB-14
- **Test sınıfı:** AccountServiceWhiteBoxTest
- **Test metotları:**
  - `calculateInterest_standartHesap_dogruFaiz`
  - `calculateInterest_premiumHesap_dogruFaiz`
- **Test girdisi:** 1000 TL bakiyeli STANDARD ve PREMIUM hesaplar.
- **Beklenen davranış:** Aylık faiz tutarı iki ondalık basamağa yarım yukarı yöntemiyle yuvarlanmalı ve hesap bakiyesine eklenmelidir.
- **Gerçekleşen davranış:**
  - STANDARD: 1002,50 TL yerine 1002,00 TL.
  - PREMIUM: 1004,17 TL yerine 1004,00 TL.
- **Kök neden:** Faiz hesaplamasında tam sayı dönüşümü nedeniyle ondalık hassasiyetin kaybolması.
- **Etki seviyesi:** Kritik. Yanlış faiz hesaplaması müşterinin hesabına eksik tutar eklenmesine ve yanlış bakiye oluşmasına neden olmaktadır.

### H-12: Önceki Günün Çekimlerinin Günlük Limite Dahil Edilmesi

- **İlgili gereksinim:** R-3.5, G-6 ve Bölüm 3
- **Test ID:** WB-28
- **Test sınıfı:** TransactionServiceWhiteBoxTest
- **Test metodu:** `getDailyWithdrawalTotal_oncekiGunuSaymamali`
- **Test girdisi:** Önceki gün 2000 TL ve bugün 1000 TL
  başarılı para çekme işlemi.
- **Beklenen davranış:** Günlük çekim toplamı 1000 TL olmalıdır.
- **Gerçekleşen davranış:** Günlük çekim toplamı 3000 TL
  olarak hesaplanmıştır.
- **Kök neden:** getDailyWithdrawalTotal metodunda kullanılan
  repository sorgusunda işlem tarihine göre filtreleme
  yapılmamaktadır.
- **Etki seviyesi:** Yüksek. Önceki günlerde yapılan işlemler
  müşterinin mevcut günlük çekim hakkını azaltabilmektedir.



### Hata Kanıtları

**Denklik sınıfı test sonuçları:**

![EP hata testleri](img/ep-hata-testleri.png)

**Sınır değer analizi test sonuçları:**

![BVA test sonuçları](img/bva-yatirma-testleri.png)

**Ayrıntılı test çıktıları:**

- [EP hata testleri](test-sonuclari/ep-hata-testleri.txt)
- [BVA testleri](test-sonuclari/bva-yatirma-testleri.txt)

## 10. Sonuç ve Değerlendirme
