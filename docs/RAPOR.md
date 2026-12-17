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

#### Nihai Checkstyle Kontrolü

- Denetim tarihi: 18.12.2026
- Kullanılan komut: `mvn checkstyle:check`
- Tespit edilen ihlal sayısı: 0
- Denetim süresi: 1,930 saniye
- Maven sonucu: BUILD SUCCESS

Tüm test geliştirme çalışmaları tamamlandıktan sonra yapılan
son Checkstyle denetiminde herhangi bir kural ihlali bulunmamıştır.

## 2. Kara Kutu Test Vakaları

### 2.1 Denklik Sınıfı Tablosu

| Test ID | Giriş | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| EP-01 | ACTIVE, 1000 TL bakiye, 500 TL yatırma | 1500 TL bakiye ve SUCCESS kaydı | Beklenen sonuç sağlandı | PASS |
| EP-02 | ACTIVE, 0 TL yatırma | İşlem reddedilmeli | İstisna oluşmadı | FAIL (H-01) |
| EP-03 | ACTIVE, -500 TL yatırma | İşlem reddedilmeli | İşlem reddedildi | PASS |
| EP-04 | FROZEN, 500 TL yatırma | İşlem reddedilmeli | İşlem reddedildi | PASS |
| EP-05 | CLOSED, 500 TL yatırma | İşlem reddedilmeli | İşlem reddedildi | PASS |
| EP-03B | Negatif tutarlı yatırma | FAILED kaydı oluşmalı | Kayıt oluşmadı | FAIL (H-02) |
| EP-04B | Dondurulmuş hesaba yatırma | FAILED kaydı oluşmalı | Kayıt oluşmadı | FAIL (H-02) |
| EP-05B | Kapalı hesaba yatırma | FAILED kaydı oluşmalı | Kayıt oluşmadı | FAIL (H-02) |

#### Test ID ve Metot Eşleştirmesi

| Test ID | Test Metodu | Gereksinim |
|---|---|---|
| EP-01 | deposit_gecerliMiktar_basarili | R-2.5, R-2.6 |
| EP-02 | deposit_sifirMiktar_reddedilmeli | R-2.2 |
| EP-03 | deposit_negatifMiktar_reddedilmeli | R-2.2 |
| EP-04 | deposit_dondurulmusHesap_reddedilmeli | R-2.3 |
| EP-05 | deposit_kapaliHesap_reddedilmeli | R-2.3 |
| EP-03B | deposit_negatifMiktar_failedKaydiOlusturulmali | R-2.7 |
| EP-04B | deposit_dondurulmusHesap_failedKaydiOlusturulmali | R-2.7 |
| EP-05B | deposit_kapaliHesap_failedKaydiOlusturulmali | R-2.7 |

#### Test Sonuçları

| Çalıştırma | Test Sayısı | Başarılı | Başarısız | Maven Sonucu |
|---|---:|---:|---:|---|
| İlk EP testleri (ayrıştırma öncesi) | 5 | 1 | 4 | BUILD FAILURE |
| Nihai normal EP testleri | 4 | 4 | 0 | BUILD SUCCESS |
| Nihai hata etiketli EP testleri | 4 | 0 | 4 | BUILD FAILURE |
| **Nihai toplam** | **8** | **4** | **4** | - |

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
|---|---|---|---|---|---|---|
| BVA-01 | Minimum yatırma | 0 TL | -0,01 TL | Ret | Ret | PASS |
| BVA-02 | Minimum yatırma | 0 TL | 0 TL | Ret | İstisna oluşmadı | FAIL (H-01) |
| BVA-03 | Minimum yatırma | 0 TL | 0,01 TL | Kabul | Kabul | PASS |
| BVA-04 | STANDARD yatırma limiti | 10000 TL | 9999,99 TL | Kabul | Kabul | PASS |
| BVA-05 | STANDARD yatırma limiti | 10000 TL | 10000 TL | Kabul | Kabul | PASS |
| BVA-06 | STANDARD yatırma limiti | 10000 TL | 10000,01 TL | Ret | Ret | PASS |
| BVA-07 | PREMIUM yatırma limiti | 50000 TL | 49999,99 TL | Kabul | Kabul | PASS |
| BVA-08 | PREMIUM yatırma limiti | 50000 TL | 50000 TL | Kabul | Kabul | PASS |
| BVA-09 | PREMIUM yatırma limiti | 50000 TL | 50000,01 TL | Ret | Ret | PASS |
| BVA-10 | Hesap bakiyesi | 1000 TL | 999,99 TL | Kabul | Kabul | PASS |
| BVA-11 | Hesap bakiyesi | 1000 TL | 1000 TL | Kabul | Yetersiz bakiye hatası | FAIL (H-03) |
| BVA-12 | Hesap bakiyesi | 1000 TL | 1000,01 TL | Ret | Ret | PASS |
| BVA-13 | STANDARD günlük çekim limiti | 5000 TL | 4999,99 TL | Kabul | Kabul | PASS |
| BVA-14 | STANDARD günlük çekim limiti | 5000 TL | 5000 TL | Kabul | Kabul | PASS |
| BVA-15 | STANDARD günlük çekim limiti | 5000 TL | 5000,01 TL | Ret | Ret | PASS |
| BVA-16 | PREMIUM günlük çekim limiti | 20000 TL | 19999,99 TL | Kabul | Kabul | PASS |
| BVA-17 | PREMIUM günlük çekim limiti | 20000 TL | 20000 TL | Kabul | Limit aşımı hatası | FAIL (H-04) |
| BVA-18 | PREMIUM günlük çekim limiti | 20000 TL | 20000,01 TL | Ret | Ret | PASS |
| BVA-19 | STANDARD birikimli çekim | 5000 TL | 3000 + 1999,99 TL | Kabul | Kabul | PASS |
| BVA-20 | STANDARD birikimli çekim | 5000 TL | 3000 + 2000 TL | Kabul | Kabul | PASS |
| BVA-21 | STANDARD birikimli çekim | 5000 TL | 3000 + 2000,01 TL | Ret | Ret | PASS |
| BVA-22 | PREMIUM birikimli çekim | 20000 TL | 12000 + 7999,99 TL | Kabul | Kabul | PASS |
| BVA-23 | PREMIUM birikimli çekim | 20000 TL | 12000 + 8000 TL | Kabul | Limit aşımı hatası | FAIL (H-04) |
| BVA-24 | PREMIUM birikimli çekim | 20000 TL | 12000 + 8000,01 TL | Ret | Ret | PASS |
| BVA-01B | Minimum yatırma | 0 TL | -0,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-06B | STANDARD yatırma limiti | 10000 TL | 10000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-09B | PREMIUM yatırma limiti | 50000 TL | 50000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-12B | Hesap bakiyesi | 1000 TL | 1000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-15B | STANDARD günlük çekim | 5000 TL | 5000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-18B | PREMIUM günlük çekim | 20000 TL | 20000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-21B | STANDARD birikimli çekim | 5000 TL | 3000 + 2000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |
| BVA-24B | PREMIUM birikimli çekim | 20000 TL | 12000 + 8000,01 TL | FAILED kaydı | Kayıt yok | FAIL (H-02) |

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
|---|---|
| BVA-01 | deposit_negatifBirKurus_reddedilmeli |
| BVA-02 | deposit_sifirTL_sinirDegeri |
| BVA-03 | deposit_birKurus_minimumGecerli |
| BVA-04 | deposit_standartMaksimumAlti |
| BVA-05 | deposit_standartMaksimum_10000TL |
| BVA-06 | deposit_standartMaksimumUstu |
| BVA-07 | deposit_premiumMaksimumAlti |
| BVA-08 | deposit_premiumMaksimum |
| BVA-09 | deposit_premiumMaksimumUstu |
| BVA-10 | withdraw_bakiyeninBirKurusAlti |
| BVA-11 | withdraw_tamBakiye_cekilebilmeli |
| BVA-12 | withdraw_bakiyedenFazla_reddedilmeli |
| BVA-13 | withdraw_standartGunlukLimitAlti |
| BVA-14 | withdraw_standartGunlukLimit |
| BVA-15 | withdraw_standartGunlukLimitUstu |
| BVA-16 | withdraw_premiumGunlukLimitAlti |
| BVA-17 | withdraw_premiumGunlukLimit |
| BVA-18 | withdraw_premiumGunlukLimitUstu |
| BVA-19 | withdraw_standartBirikimliLimitAlti |
| BVA-20 | withdraw_standartBirikimliLimitEsit |
| BVA-21 | withdraw_standartBirikimliLimitUstu |
| BVA-22 | withdraw_premiumBirikimliLimitAlti |
| BVA-23 | withdraw_premiumBirikimliLimitEsit |
| BVA-24 | withdraw_premiumBirikimliLimitUstu |
| BVA-01B | deposit_negatifBirKurus_failedKaydiOlusturulmali |
| BVA-06B | deposit_standartMaksimumUstu_failedKaydiOlusturulmali |
| BVA-09B | deposit_premiumMaksimumUstu_failedKaydiOlusturulmali |
| BVA-12B | withdraw_bakiyedenFazla_failedKaydiOlusturulmali |
| BVA-15B | withdraw_standartGunlukLimitUstu_failedKaydiOlusturulmali |
| BVA-18B | withdraw_premiumGunlukLimitUstu_failedKaydiOlusturulmali |
| BVA-21B | withdraw_standartBirikimliLimitUstu_failedKaydiOlusturulmali |
| BVA-24B | withdraw_premiumBirikimliLimitUstu_failedKaydiOlusturulmali |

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

#### Nihai Sınır Değer Analizi Sonuçları

| Test Grubu | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Para yatırma | 12 | 8 | 4 |
| Para çekme | 12 | 7 | 5 |
| Birikimli günlük limit | 8 | 5 | 3 |
| **Toplam** | **32** | **20** | **12** |

İşlem reddi kontrolleri ile FAILED işlem kaydı kontrolleri
bağımsız testlere ayrılmıştır. Böylece doğru çalışan ret
mekanizmaları ile eksik işlem kayıtları ayrı ayrı
değerlendirilmiştir.

Önceki test çıktıları ayrıştırma öncesindeki ölçümleri,
nihai sonuç tablosu ise güncel test yapısını göstermektedir.

### 2.3 Karar Tablosu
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

#### Test ID ve Metot Eşleştirmesi

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu |
|---|---|
| DT-01 | transfer_ikisiDeAktif_basarili |
| DT-02 | transfer_kaynakDondurulmus_reddedilmeli |
| DT-03 | transfer_hedefDondurulmus_reddedilmeli |
| DT-04 | transfer_ayniHesap_reddedilmeli |
| DT-05 | transfer_sifirTutar_reddedilmeli |
| DT-06 | transfer_yetersizBakiye_reddedilmeli |
| DT-07 | transfer_tamBakiye_basarili |
| DT-08 | transfer_kaynakBulunamadi_reddedilmeli |
| DT-09 | transfer_hedefBulunamadi_reddedilmeli |
| DT-10 | transfer_kaynakKapali_reddedilmeli |
| DT-11 | transfer_hedefKapali_reddedilmeli |
| DT-12 | transfer_negatifTutar_reddedilmeli |
| DT-13 | transfer_gunlukCekimLimitindenFazla_basarili |
| DT-14 | transfer_gunlukCekimLimitiniEtkilememeli |
| DT-15 | limit_standartBasarisizCekimLimitiEtkilememeli |
| DT-16 | limit_premiumBasarisizCekimLimitiEtkilememeli |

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


#### Test ID ve Metot Eşleştirmesi

Test sınıfı: `AccountServiceBlackBoxTest`

| Test ID | Test Metodu |
|---|---|
| ST-01 | hesap_aktiftenDonduruldu |
| ST-02 | hesap_aktifkenDondurmaKaldirilamaz |
| ST-03 | hesap_aktiftenKapali |
| ST-04 | hesap_aktifBakiyeliHesapKapatilamaz |
| ST-05 | hesap_dondurulmusHesapTekrarDondurulamaz |
| ST-06 | hesap_donduruldutanAktife |
| ST-07 | hesap_dondurulmusHesapKapatma_bakiyeSifirsa |
| ST-08 | hesap_dondurulmusBakiyeliHesapKapatilamaz |
| ST-09 | hesap_kapaliHesapDondurulamaz |
| ST-10 | hesap_kapaliHesapYenidenAcilamaz |
| ST-11 | hesap_kapaliHesapTekrarKapatilamaz |

### 2.5 Kara Kutu Testlerinin Genel Değerlendirmesi

H-02 kapsamında tespit edilen başarısız işlem kayıtlarının
oluşturulmaması hatası, işlem reddi ve bakiye kontrollerinden
ayrıştırılmıştır. Bu amaçla 11 bağımsız test eklenmiştir.

İşlemin reddedilmesi, bakiye ve hesap durumunun korunması
normal testlerde; FAILED işlem kaydının doğrulanması ise
ayrı hata etiketli testlerde gerçekleştirilmiştir.

| Test Tekniği | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Denklik sınıfı (EP) | 8 | 4 | 4 |
| Sınır değer analizi (BVA) | 32 | 20 | 12 |
| Karar tablosu (DT) | 16 | 13 | 3 |
| Durum geçişi (ST) | 11 | 8 | 3 |
| **Toplam** | **67** | **45** | **22** |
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
| Kapsam Ölçütü | Başlangıç | Kara ve Beyaz Kutu Sonrası | Tüm Testler Sonrası |
|---|---:|---:|---:|
| Service Branch Coverage | %79 | %100 | %100 |
| Service Instruction Coverage | %87 | %100 | %100 |
| Service Line Coverage | - | %100 | %100 |
| Proje Geneli Branch Coverage | %75 | %96 | %96 |
| Proje Geneli Instruction Coverage | %58 | %66 | %89 |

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


### 3.6. Nihai Regresyon ve Kod Kapsamı Sonuçları

| Test Tekniği | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Kara Kutu | 67 | 45 | 22 |
| Beyaz Kutu | 28 | 22 | 6 |
| TDD | 5 | 5 | 0 |
| BDD | 29 | 18 | 11 |
| API Entegrasyon | 54 | 41 | 13 |
| **Toplam** | **183** | **131** | **52** |

Normal test çalıştırması:

    Tests run: 131, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

Hata etiketli test çalıştırması:

    Tests run: 52, Failures: 47, Errors: 5, Skipped: 0
    BUILD FAILURE

Hata etiketli testlerin başarısız olması beklenen bir sonuçtur.

| Nihai Kapsam Ölçütü | Sonuç |
|---|---:|
| Service Instruction Coverage | %100 |
| Service Branch Coverage | %100 |
| Controller Instruction Coverage | %100 |
| Controller Branch Coverage | %100 |
| Proje Geneli Instruction Coverage | %89 |
| Proje Geneli Branch Coverage | %96 |
| Kapsanan karar dalı | 52/54 |
| Service kapsanan satır | 122/122 |
| Service kapsanan metot | 27/27 |
| Analiz edilen sınıf | 20 |

Servis katmanında hedeflenen minimum %80 dal kapsamı
aşılarak %100 dal kapsamı elde edilmiştir.

Proje genelinde kapsanmayan iki karar dalı exception
paketinde bulunmaktadır.

**Test çıktıları:**

- [Nihai normal testler](test-sonuclari/final-normal-testler.txt)
- [Nihai hata testleri](test-sonuclari/final-hata-testleri.txt)
- [Nihai JaCoCo CSV raporu](kapsama/jacoco.csv)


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


## 6. API / Entegrasyon Testleri

### 6.1. Test Yaklaşımı

BankAccount API uygulamasının HTTP katmanından veritabanına
kadar olan işleyişi entegrasyon testleriyle doğrulanmıştır.

Testlerde Spring Boot Test, JUnit 5 ve MockMvc kullanılmıştır.
Gerçek uygulama bağlamı, servis katmanı ve test veritabanı
üzerinden HTTP istekleri gerçekleştirilmiştir.

Test senaryoları API.md ve GEREKSINIMLER.md belgelerinde
tanımlanan endpoint, iş kuralı ve HTTP durum kodları esas
alınarak hazırlanmıştır.

Entegrasyon testleri kapsamında aşağıdaki kontroller
gerçekleştirilmiştir:

- HTTP durum kodlarının doğrulanması.
- Başarılı isteklerde JSON yanıtlarının doğrulanması.
- Hesap bilgilerinin ve bakiyelerin kontrol edilmesi.
- Hesap durum geçişlerinin doğrulanması.
- Hatalı isteklerin reddedilmesinin kontrol edilmesi.
- Transfer işlemlerinde kaynak ve hedef hesapların kontrolü.
- İşlem geçmişinin doğrulanması.
- Hata yanıtlarının JSON yapısının kontrol edilmesi.

### 6.2. Test Sınıfları

Test sınıfları aşağıdaki paket içerisinde bulunmaktadır:

`tr.edu.sakarya.bil002.integration`

| Test Sınıfı | Normal Test | Hata Etiketli Test | Toplam |
|---|---:|---:|---:|
| AccountControllerIntegrationTest.java | 33 | 10 | 43 |
| TransactionControllerIntegrationTest.java | 8 | 3 | 11 |
| **Toplam** | **41** | **13** | **54** |

Öğretim elemanı tarafından sağlanan
AccountControllerIntegrationTest sınıfındaki TODO testleri
tamamlanmış ve yeni test metotları eklenmiştir.

TransactionControllerIntegrationTest sınıfı transfer ve
alternatif işlem geçmişi endpoint'lerinin test edilmesi
amacıyla oluşturulmuştur.

### 6.3. HTTP Durum Kodları

GEREKSINIMLER.md belgesinin 7. bölümünde tanımlanan
HTTP durum kodları testlerin beklenen sonuçları olarak
kullanılmıştır.

| HTTP Kodu | Açıklama |
|---|---|
| 200 OK | Başarılı işlem |
| 201 Created | Başarılı hesap oluşturma |
| 400 Bad Request | Geçersiz girdi |
| 404 Not Found | Hesap bulunamadı |
| 409 Conflict | Hesap durumu işleme uygun değil |
| 422 Unprocessable Entity | Yetersiz bakiye veya limit aşımı |
| 500 Internal Server Error | Beklenmeyen sunucu hatası |

Hata yanıtlarında timestamp, status, error, message ve
path alanlarının kontrol edilmesi amaçlanmıştır.

Beklenmeyen sunucu hatalarını temsil eden HTTP 500 kodu
gereksinim belgesinde tanımlanmıştır. Ancak mevcut
entegrasyon senaryolarında yapay bir sunucu arızası
oluşturulmamıştır.

### 6.4. Entegrasyon Test Senaryoları ve Sonuçları

#### 6.4.1. Hesap Oluşturma ve Sorgulama

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-01 | POST | /api/accounts | STANDARD hesap oluşturma | 201 | 201 | PASS |
| API-02 | POST | /api/accounts | PREMIUM hesap oluşturma | 201 | 201 | PASS |
| API-03 | POST | /api/accounts | Boş müşteri adı | 400 | 400 | PASS |
| API-04 | POST | /api/accounts | Geçersiz hesap türü | 400 | 400 | PASS |
| API-05 | POST | /api/accounts | Negatif başlangıç bakiyesi | 400 | 201 | FAIL - H-09 |
| API-06 | POST | /api/accounts | Bozuk JSON | 400 | 400 | PASS |
| API-07 | GET | /api/accounts | Hesapları listeleme | 200 | 200 | PASS |
| API-08 | GET | /api/accounts?owner=... | Hesap sahibine göre filtreleme | 200 | 200 | PASS |
| API-09 | GET | /api/accounts/{no} | Mevcut hesabı sorgulama | 200 | 200 | PASS |
| API-10 | GET | /api/accounts/{no} | Bulunmayan hesabı sorgulama | 404 | 200 | FAIL - H-13 |

Hesap listeleme endpoint'i için API.md belgesinde özel
bir hata durumu tanımlanmamıştır. Bu nedenle belgede
bulunmayan bir iş kuralı oluşturulmamıştır.

API-08 senaryosu TDD kapsamında geliştirilen hesap sahibi
arama özelliğinin entegrasyon düzeyinde doğrulanmasını
sağlamaktadır.

#### 6.4.2. Para Yatırma

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-11 | POST | /api/accounts/{no}/deposit | Geçerli miktarda yatırma | 200 | 200 | PASS |
| API-12 | POST | /api/accounts/{no}/deposit | Negatif miktarda yatırma | 400 | 400 | PASS |
| API-13 | POST | /api/accounts/{no}/deposit | Sıfır TL yatırma | 400 | 200 | FAIL - H-01 |
| API-14 | POST | /api/accounts/{no}/deposit | Amount alanı eksik | 400 | 400 | PASS |
| API-15 | POST | /api/accounts/{no}/deposit | Bulunmayan hesaba yatırma | 404 | 404 | PASS |
| API-16 | POST | /api/accounts/{no}/deposit | Dondurulmuş hesaba yatırma | 409 | 409 | PASS |
| API-17 | POST | /api/accounts/{no}/deposit | Yatırma limitini aşma | 422 | 422 | PASS |

#### 6.4.3. Para Çekme

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-18 | POST | /api/accounts/{no}/withdraw | Geçerli miktarda çekme | 200 | 200 | PASS |
| API-19 | POST | /api/accounts/{no}/withdraw | Negatif miktarda çekme | 400 | 400 | PASS |
| API-20 | POST | /api/accounts/{no}/withdraw | Bulunmayan hesaptan çekme | 404 | 404 | PASS |
| API-21 | POST | /api/accounts/{no}/withdraw | Dondurulmuş hesaptan çekme | 409 | 200 | FAIL - H-10 |
| API-22 | POST | /api/accounts/{no}/withdraw | Kapalı hesaptan çekme | 409 | 422 | FAIL - H-10 |
| API-23 | POST | /api/accounts/{no}/withdraw | Yetersiz bakiye | 422 | 422 | PASS |
| API-24 | POST | /api/accounts/{no}/withdraw | Günlük limit aşımı | 422 | 422 | PASS |
| API-25 | POST | /api/accounts/{no}/withdraw | Bakiyenin tamamını çekme | 200 | 422 | FAIL - H-03 |
| API-26 | POST | /api/accounts/{no}/withdraw | PREMIUM günlük limitine eşit çekme | 200 | 422 | FAIL - H-04 |

#### 6.4.4. Hesap Durumu İşlemleri

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-27 | POST | /api/accounts/{no}/freeze | Aktif hesabı dondurma | 200 | 200 | PASS |
| API-28 | POST | /api/accounts/{no}/freeze | Bulunmayan hesabı dondurma | 404 | 404 | PASS |
| API-29 | POST | /api/accounts/{no}/freeze | Dondurulmuş hesabı tekrar dondurma | 409 | 200 | FAIL - H-08 |
| API-30 | POST | /api/accounts/{no}/unfreeze | Dondurulmuş hesabı aktifleştirme | 200 | 200 | PASS |
| API-31 | POST | /api/accounts/{no}/unfreeze | Bulunmayan hesabı aktifleştirme | 404 | 404 | PASS |
| API-32 | POST | /api/accounts/{no}/unfreeze | Aktif hesabı tekrar aktifleştirme | 409 | 409 | PASS |
| API-33 | POST | /api/accounts/{no}/close | Sıfır bakiyeli hesabı kapatma | 200 | 200 | PASS |
| API-34 | POST | /api/accounts/{no}/close | Bulunmayan hesabı kapatma | 404 | 404 | PASS |
| API-35 | POST | /api/accounts/{no}/close | Bakiyeli hesabı kapatma | 409 | 200 | FAIL - H-07 |
| API-36 | POST | /api/accounts/{no}/close | Kapalı hesabı tekrar kapatma | 409 | 409 | PASS |

#### 6.4.5. Faiz Hesaplama

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-37 | POST | /api/accounts/{no}/interest | STANDARD hesapta faiz | 200, 1203 TL | 200, 1203 TL | PASS |
| API-38 | POST | /api/accounts/{no}/interest | Kuruş hassasiyetinde faiz | 200, 1002.50 TL | 200, 1002.00 TL | FAIL - H-11 |
| API-39 | POST | /api/accounts/{no}/interest | Bulunmayan hesaba faiz | 404 | 404 | PASS |
| API-40 | POST | /api/accounts/{no}/interest | Dondurulmuş hesaba faiz | 409 | 409 | PASS |

API-38 senaryosunda HTTP durum kodu doğru olmasına rağmen
JSON yanıtındaki balance alanı beklenen parasal değeri
sağlamamıştır.

Bu durum yalnızca HTTP durum kodunun kontrol edilmesinin
iş kurallarının doğrulanması için yeterli olmadığını
göstermektedir.

#### 6.4.6. Transfer İşlemleri

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-41 | POST | /api/transactions/transfer | İki aktif hesap arasında transfer | 200 | 200 | PASS |
| API-42 | POST | /api/transactions/transfer | Negatif tutarlı transfer | 400 | 400 | PASS |
| API-43 | POST | /api/transactions/transfer | Aynı hesaba transfer | 400 | 200 | FAIL - H-06 |
| API-44 | POST | /api/transactions/transfer | Eksik hedef hesap alanı | 400 | 400 | PASS |
| API-45 | POST | /api/transactions/transfer | Bulunmayan hedef hesaba transfer | 404 | 404 | PASS |
| API-46 | POST | /api/transactions/transfer | Dondurulmuş kaynak hesaptan transfer | 409 | 409 | PASS |
| API-47 | POST | /api/transactions/transfer | Dondurulmuş hedef hesaba transfer | 409 | 200 | FAIL - H-05 |
| API-48 | POST | /api/transactions/transfer | Kapalı hedef hesaba transfer | 409 | 200 | FAIL - H-05 |
| API-49 | POST | /api/transactions/transfer | Yetersiz bakiye ile transfer | 422 | 422 | PASS |

#### 6.4.7. İşlem Geçmişi

| Test ID | Metot | Endpoint | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|---|---|
| API-50 | GET | /api/accounts/{no}/transactions | Mevcut işlem geçmişi | 200 | 200 | PASS |
| API-51 | GET | /api/accounts/{no}/transactions | İşlemsiz hesabın boş geçmişi | 200 | 200 | PASS |
| API-52 | GET | /api/accounts/{no}/transactions | Bulunmayan hesabın geçmişi | 404 | 404 | PASS |
| API-53 | GET | /api/transactions/{no} | Alternatif geçmiş sorgulama | 200 | 200 | PASS |
| API-54 | GET | /api/transactions/{no} | Bulunmayan hesabın alternatif geçmişi | 404 | 404 | PASS |

### 6.5. Normal Entegrasyon Testlerinin Çalıştırılması

Hata etiketli testler hariç tutularak aşağıdaki Maven
komutu çalıştırılmıştır:

    mvn -Dtest=AccountControllerIntegrationTest,TransactionControllerIntegrationTest -DexcludedGroups=hata test

Test sonucu:

    Tests run: 41, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS
    Total time: 11.740 s

Normal entegrasyon testlerinin tamamı başarılı olmuştur.

![Normal entegrasyon test sonuçları](img/api-normal-testler.png)

Test çıktısı:
[api-normal-testler.txt](test-sonuclari/api-normal-testler.txt)

### 6.6. Hata Etiketli Entegrasyon Testlerinin Çalıştırılması

Gereksinimlere aykırı uygulama davranışlarını ortaya
çıkaran testler @Tag("hata") ile işaretlenmiştir.

Kullanılan Maven komutu:

    mvn -Dtest=AccountControllerIntegrationTest,TransactionControllerIntegrationTest -Dgroups=hata test

Test sonucu:

    Tests run: 13, Failures: 13, Errors: 0, Skipped: 0
    BUILD FAILURE
    Total time: 10.005 s

Hata etiketli testlerin tamamı beklenen ve gerçekleşen
sonuçlar arasındaki farklılık nedeniyle başarısız olmuştur.

Başarısızlıkların 12'si HTTP durum kodu uyuşmazlığından,
biri ise JSON yanıtındaki bakiye değerinin hatalı
olmasından kaynaklanmıştır.

Bu çalıştırmadaki BUILD FAILURE sonucu beklenen bir
durumdur. Uygulamadaki kasıtlı hatalar düzeltilmemiştir.

![Hata etiketli entegrasyon test sonuçları](img/api-hata-testleri.png)

Test çıktısı:
[api-hata-testleri.txt](test-sonuclari/api-hata-testleri.txt)

### 6.7. Entegrasyon Testleriyle Doğrulanan Hatalar

| Hata No | Açıklama | İlgili API Testleri |
|---|---|---|
| H-01 | Sıfır TL yatırma işleminin kabul edilmesi | API-13 |
| H-03 | Bakiyenin tamamının çekilememesi | API-25 |
| H-04 | PREMIUM günlük limitine eşit çekimin reddedilmesi | API-26 |
| H-05 | Aktif olmayan hedef hesaba transfer yapılabilmesi | API-47, API-48 |
| H-06 | Aynı hesaba transfer yapılabilmesi | API-43 |
| H-07 | Bakiyeli hesabın kapatılabilmesi | API-35 |
| H-08 | Dondurulmuş hesabın tekrar dondurulabilmesi | API-29 |
| H-09 | Negatif başlangıç bakiyeli hesap oluşturulabilmesi | API-05 |
| H-10 | Para çekme işlemlerinde hesap durumu kontrolünün hatalı olması | API-21, API-22 |
| H-11 | Faiz hesaplamasında hassasiyet kaybı | API-38 |
| H-13 | Bulunmayan hesap sorgusunda HTTP 200 dönülmesi | API-10 |

Entegrasyon testleriyle daha önce belirlenen 10 farklı
hata yeniden doğrulanmış ve HTTP katmanına özgü bir
yeni hata tespit edilmiştir.

Yeni hata H-13 olarak numaralandırılmıştır.

Toplam benzersiz hata bulgusu sayısı 13'e yükselmiştir.

### 6.8. Checkstyle Kontrolü

Entegrasyon testleri tamamlandıktan sonra aşağıdaki
komut çalıştırılmıştır:

    mvn checkstyle:check

Sonuç:

    You have 0 Checkstyle violations.
    BUILD SUCCESS

Checkstyle kontrolü 17.12.2026 tarihinde başarıyla
tamamlanmıştır.

### 6.9. MockMvc Testlerinin Genel Değerlendirmesi

| Ölçüt | Sonuç |
|---|---:|
| Temel API endpoint sayısı | 12 |
| Entegrasyon test sınıfı | 2 |
| Toplam entegrasyon testi | 54 |
| Başarılı normal test | 41 |
| Hata etiketli başarısız test | 13 |
| Beklenmeyen test hatası | 0 |
| Atlanan test | 0 |
| Yeniden doğrulanan farklı hata | 10 |
| Yeni hata bulgusu | 1 |
| Checkstyle ihlali | 0 |

MockMvc entegrasyon testleriyle uygulamanın HTTP
katmanındaki davranışları doğrulanmıştır.

Normal testlerin tamamı başarılı olmuş, hata etiketli
testler ise gereksinimlere aykırı uygulama davranışlarını
ortaya çıkarmıştır.

Özellikle bulunmayan hesap sorgusunda HTTP 404 yerine
HTTP 200 döndürülmesi, servis katmanı testlerinin yanı
sıra HTTP katmanının da bağımsız olarak doğrulanmasının
önemini göstermiştir.



### 6.10. Postman API Testleri

Postman Collection v2.1 standardına uygun bir API test koleksiyonu hazırlanmıştır. Koleksiyon, BankAccount API uygulamasının 12 temel endpoint'ini ve TDD kapsamında geliştirilen hesap sahibi filtreleme özelliğini kapsamaktadır.

Koleksiyon dosyası: [bankaccount.postman_collection.json](postman/bankaccount.postman_collection.json)

#### 6.10.1. Koleksiyon Yapısı

| Klasör | HTTP İstek Sayısı |
|---|---:|
| Hesap Oluşturma ve Sorgulama | 10 |
| Para Yatırma | 11 |
| Para Çekme | 12 |
| Hesap Durumu İşlemleri | 13 |
| Faiz Hesaplama | 9 |
| Transfer İşlemleri | 16 |
| İşlem Geçmişi | 9 |
| Bilinen Hataların Doğrulanması | 47 |
| **Toplam** | **127** |

#### 6.10.2. Test Yöntemi

- HTTP istekleri Postman Collection Runner aracılığıyla çalıştırılmıştır.
- HTTP durum kodları ve JSON yanıtları pm.test() assertion'ları ile doğrulanmıştır.
- Hesap numaraları dinamik olarak oluşturulmuş ve ortam değişkenlerine kaydedilmiştir.
- Parasal karşılaştırmalarda 0.001 tolerans kullanılmıştır.
- Başarılı işlemler, geçersiz girdiler, sınır değerleri ve bilinen uygulama hataları test edilmiştir.
- Normal testler ile bilinen hata testleri ayrı çalıştırılmıştır.
- Yerel ve canlı sunucu için ayrı environment tanımlanmıştır.
- Her çalıştırmada iterasyon sayısı 1 olarak belirlenmiştir.

#### 6.10.3. Yerel ve Canlı Sunucu Test Sonuçları

| Ölçüt | Yerel Normal | Yerel Hata | Canlı Normal | Canlı Hata |
|---|---:|---:|---:|---:|
| HTTP isteği | 80 | 47 | 80 | 47 |
| Toplam assertion | 177 | 109 | 177 | 109 |
| Başarılı assertion | 177 | 76 | 176 | 76 |
| Başarısız assertion | 0 | 33 | 1 | 33 |
| Atlanan assertion | 0 | 0 | 0 | 0 |
| Çalıştırma hatası | 0 | 0 | 0 | 0 |
| Toplam süre (sn) | 5.910 | 2.642 | 14.852 | 6.851 |

Her iki ortamda toplam 254 HTTP isteği ve 572 assertion çalıştırılmıştır. Assertion'ların 505'i başarılı, 67'si başarısız olmuştur. Hiçbir çalıştırma hatası meydana gelmemiştir.

#### 6.10.4. Yerel Ortam Sonuçları

Yerel ortamda normal testler kapsamında çalıştırılan 177 assertion'ın tamamı başarılı olmuştur. Başarı oranı %100 olarak hesaplanmıştır.

![Postman yerel normal test sonuçları](img/postman-normal-testler.png)

Bilinen hata senaryolarında 109 assertion'ın 76'sı başarılı, 33'ü başarısız olmuştur. Bu senaryolarda assertion'lar uygulamanın mevcut davranışına göre değil, gereksinim belgesinde tanımlanan doğru davranışa göre hazırlanmıştır.

![Postman yerel hata testleri](img/postman-hata-testleri.png)

#### 6.10.5. Canlı Sunucu Sonuçları

Öğretim elemanı tarafından sağlanan canlı servis laboratuvarında aynı Postman koleksiyonu kullanılarak testler gerçekleştirilmiştir.


Normal testlerde 177 assertion'ın 176'sı başarılı olmuştur. Başarı oranı %99,44 olarak hesaplanmıştır.

![Postman canlı normal test sonuçları](img/postman-canli-normal-testler.png)

Bilinen hata testlerinde 109 assertion'ın 76'sı başarılı, 33'ü başarısız olmuştur. Yerel ve canlı ortamda bilinen hata testlerinin toplam assertion sonuçları aynı çıkmıştır.

H-03 ve H-04 hata bulgularının canlı ortamda da tekrarlandığı gözlemlenmiştir.

![Postman canlı hata testleri](img/postman-canli-hata-testleri.png)

#### 6.10.6. TDD Özelliğinin Ortamlar Arasındaki Farkı

| Özellik | Açıklama |
|---|---|
| Test ID | POSTMAN-10 |
| Endpoint | GET /api/accounts?owner=... |
| Beklenen HTTP kodu | 200 |
| Gerçekleşen HTTP kodu | 200 |
| Beklenen davranış | Hesap sahibi filtresine uyan hesabın dönmesi |
| Gerçekleşen davranış | Filtreye uymayan hesapların da dönmesi |
| Yerel ortam sonucu | PASSED |
| Canlı ortam sonucu | FAILED |

Hesap sahibi filtreleme özelliği, proje kapsamında TDD yöntemiyle yerel uygulamaya eklenmiştir. Canlı sunucuda yapılan testte filtreleme davranışının gerçekleşmediği görülmüştür.

Bu durumun yerel ve canlı uygulamalar arasındaki özellik farklılığından kaynaklandığı değerlendirilmektedir. Canlı sunucunun kaynak koduna erişilmediği için kesin kök neden doğrulanamamıştır.

Bu farklılık yeni bir uygulama hatası olarak sınıflandırılmamıştır.

![Postman TDD ortam farklılığı](img/postman-canli-tdd-farki.png)

#### 6.10.7. Genel Değerlendirme ve Sınırlılıklar

Postman testleri ile uygulamanın HTTP durum kodları, JSON yanıtları, hesap durumları, bakiye değişimleri ve işlem geçmişi kontrolleri gerçekleştirilmiştir.

Başarısız assertion sayısı benzersiz yazılım hatası sayısını ifade etmemektedir. Bir uygulama hatası birden fazla assertion'ın başarısız olmasına neden olabilmektedir.

Postman'ın kullanılan ücretsiz sürümünde çalıştırma sonuçlarının JSON olarak dışa aktarılması ücretli üyelik gerektirdiğinden test sonuçları ekran görüntüleriyle belgelenmiştir. Başarısız assertion'ların tamamı yerel ve canlı ortam arasında tek tek karşılaştırılamamıştır.

Canlı sunucuya ait özel erişim bilgileri güvenlik nedeniyle proje deposuna eklenmemiştir.



## 7. Performans Testi Sonuçları
### 7.1. Test Ortamı ve Kullanılan Araçlar

Performans testleri Apache JMeter 5.6.3 kullanılarak öğretim elemanı tarafından sağlanan canlı BankAccount API sunucusunda gerçekleştirilmiştir. Testler, grafik arayüzünün performans ölçümlerini etkilememesi amacıyla CLI (Non-GUI) modunda çalıştırılmıştır.

### 7.2. Yük Testi Senaryosu

Eşzamanlı kullanıcıların aynı banka hesabına para yatırması ve hesap bakiyesini sorgulaması senaryosu uygulanmıştır.

| Parametre | Değer |
|---|---|
| Sanal kullanıcı sayısı | 50 |
| Ramp-up süresi | 5 saniye |
| Planlanan test süresi | 60 saniye |
| Döngü sayısı | Sonsuz (süre sınırlı) |
| Hesap türü | STANDARD |
| Başlangıç bakiyesi | 1.000 TL |
| Her işlemde yatırılan tutar | 10 TL |
| Para yatırma endpoint'i | POST /api/accounts/{accountNumber}/deposit |
| Bakiye sorgulama endpoint'i | GET /api/accounts/{accountNumber} |
| Response Assertion | HTTP 200 |
| Çalıştırma yöntemi | Non-GUI |

Canlı sunucu erişim kodu ve hesap numarası JMeter'a çalışma zamanında parametre olarak verilmiştir.

Test planı: [bankaccount-yuk-testi.jmx](../performans/bankaccount-yuk-testi.jmx)

### 7.3. Performans Testi Sonuçları

Aynı test planı kullanılarak iki ayrı yük testi gerçekleştirilmiştir. İlk test performans ölçümleri, ikinci test ise performans ölçümlerinin tekrarlanması ve bakiye tutarlılığının doğrulanması amacıyla kullanılmıştır.

| Ölçüt | Birinci Test | İkinci Test |
|---|---:|---:|
| Sanal kullanıcı sayısı | 50 | 50 |
| Planlanan süre | 60 sn | 60 sn |
| Gerçekleşen süre | 60 sn | 69 sn |
| Toplam HTTP isteği | 25.898 | 6.226 |
| Başarılı para yatırma | 12.963 | 3.125 |
| Başarılı bakiye sorgulama | 12.935 | 3.101 |
| Başarısız HTTP isteği | 0 | 0 |
| Ortalama yanıt süresi | 111,15 ms | 466 ms |
| P90 yanıt süresi | 123 ms | 1.000 ms |
| Minimum yanıt süresi | 96 ms | 158 ms |
| Maksimum yanıt süresi | 1.881 ms | 26.883 ms |
| Throughput | 431,79 istek/sn | 90,2 istek/sn |
| HTTP hata oranı | %0 | %0 |

Birinci testin ortalama yanıt süresi ve throughput değerleri JMeter HTML Dashboard üzerinden, ikinci testin ilgili değerleri JMeter CLI çıktısından alınmıştır. P90 değerleri CSV dosyalarındaki yanıt süreleri sıralanarak hesaplanmıştır.

![JMeter performans testi sonuçları](img/jmeter-performans-sonuclari.png)

### 7.4. Bakiye Tutarlılığı Kontrolü

Birinci yük testinin ardından canlı sunucu oturumunun süresi dolduğu için ilgili hesabın son bakiyesi doğrulanamamıştır. Bu nedenle yeni bir hesap oluşturularak ikinci yük testi gerçekleştirilmiştir.

İkinci testte bütün HTTP istekleri başarılı olmasına rağmen hesap bakiyesinin beklenen değerle uyuşmadığı tespit edilmiştir.

| Ölçüt | Değer |
|---|---:|
| Başlangıç bakiyesi | 1.000 TL |
| Başarılı para yatırma sayısı | 3.125 |
| Her işlemde yatırılan tutar | 10 TL |
| Toplam yatırılan tutar | 31.250 TL |
| Beklenen son bakiye | 32.250 TL |
| Gerçekleşen son bakiye | 28.950 TL |
| Bakiye farkı | 3.300 TL |
| Tutarlılık testi sonucu | FAILED |
| Hata numarası | H-14 |
| Etki seviyesi | Kritik |

Beklenen bakiye = Başlangıç bakiyesi + (Başarılı yatırma sayısı × İşlem tutarı)

Beklenen bakiye = 1.000 + (3.125 × 10) = 32.250 TL

Bakiye kaybı = 32.250 - 28.950 = 3.300 TL

![JMeter bakiye tutarlılığı kontrolü](img/jmeter-bakiye-tutarliligi.png)

### 7.5. Performans Sonuçlarının Değerlendirilmesi

Her iki yük testinde de HTTP hata oranı %0 olarak ölçülmüştür. Bununla birlikte ikinci testte ortalama yanıt süresi ve P90 değerinin yükseldiği, throughput değerinin ise düştüğü gözlemlenmiştir.

Canlı sunucunun kaynak kullanımı ve ağ koşulları ölçülmediğinden performans farklılığının kesin nedeni belirlenememiştir.

İkinci testte 3.300 TL tutarında bakiye kaybı tespit edilmiştir. Bu sonuç, HTTP isteklerinin başarılı olmasının uygulamanın işlevsel doğruluğunu tek başına garanti etmediğini göstermektedir.

Gözlemlenen hata, eşzamanlı güncelleme kaybı (Lost Update) problemiyle uyumludur. Canlı sunucunun kaynak kodu ve işlem izolasyonu incelenmediğinden kesin teknik kök neden doğrulanamamıştır.

### 7.6. Test Çıktıları

- [JMeter test planı](../performans/bankaccount-yuk-testi.jmx)
- [Birinci yük testi CSV sonuçları](../performans/sonuclar/yuk-testi.csv)
- [İkinci yük testi CSV sonuçları](../performans/sonuclar/tutarlilik-testi.csv)
- [Birinci yük testi HTML raporu](../performans/sonuclar/html-rapor/index.html)
- [İkinci yük testi HTML raporu](../performans/sonuclar/tutarlilik-html-rapor/index.html)


## 8. CI/CD Pipeline
### 8.1. CI/CD Yapılandırması

Proje kapsamında sürekli entegrasyon işlemleri GitHub Actions
kullanılarak gerçekleştirilmiştir.

Pipeline yapılandırması `.github/workflows/ci.yml` dosyasında
bulunmaktadır. Pipeline, main ve develop dallarına yapılan
push ve pull request işlemlerinde otomatik olarak tetiklenmektedir.

| Yapılandırma | Kullanılan Değer |
|---|---|
| CI/CD aracı | GitHub Actions |
| Pipeline adı | BIL002 CI Pipeline |
| Çalışma ortamı | Ubuntu Latest |
| Java sürümü | Java 17 (Temurin) |
| Derleme aracı | Maven |
| Statik analiz | Checkstyle |
| Kod kapsamı | JaCoCo |
| Test raporlama | Surefire ve Cucumber |

### 8.2. Pipeline Aşamaları

| Sıra | Aşama | Açıklama |
|---:|---|---|
| 1 | Checkout | Kaynak kodun alınması |
| 2 | Java kurulumu | Java 17 ortamının hazırlanması |
| 3 | Maven Cache | Maven bağımlılıklarının önbelleğe alınması |
| 4 | Checkstyle | Kod standartlarının denetlenmesi |
| 5 | Derleme | Projenin derlenmesi |
| 6 | Normal testler | Hata etiketi bulunmayan testlerin çalıştırılması |
| 7 | Test sonuçlarının ayrılması | Normal test raporlarının saklanması |
| 8 | Hata testleri | Hata etiketli testlerin çalıştırılması |
| 9 | Hata özeti | Başarısız hata testlerinin raporlanması |
| 10 | JaCoCo | Kod kapsamı raporunun oluşturulması |
| 11 | Artifact yükleme | JaCoCo, Surefire ve Checkstyle raporlarının yüklenmesi |

### 8.3. Normal ve Hata Etiketli Testlerin Ayrılması

Normal testler aşağıdaki komut ile çalıştırılmaktadır:

    mvn -B test -DexcludedGroups=hata

Uygulamadaki mevcut hataları ortaya çıkaran testler ise
aşağıdaki komut ile ayrı olarak çalıştırılmaktadır:

    mvn -B test -Dgroups=hata

Hata etiketli testlerin başarısız olması beklenen bir durumdur.
Bu nedenle ilgili pipeline adımında `continue-on-error: true`
yapılandırması kullanılmıştır.

Böylece normal testlerin başarısız olması pipeline sonucunu
olumsuz etkilerken, mevcut hataları ortaya çıkaran testlerin
başarısız olması pipeline'ın başarısız olmasına neden olmaz.

### 8.4. Pipeline Çalıştırma Sonuçları

| Ölçüt | Sonuç |
|---|---|
| Pipeline | BIL002 CI Pipeline #12 |
| Branch | main |
| Commit | 2d1dca9 |
| Çalıştırma tarihi | 18.12.2026 |
| Çalıştırma süresi | 1 dakika 11 saniye |
| Pipeline sonucu | SUCCESS |

Nihai yerel test çalıştırmalarında elde edilen sonuçlar:

| Ölçüt | Sonuç |
|---|---:|
| Toplam test sayısı | 183 |
| Başarılı normal testler | 131 |
| Hatayı ortaya çıkaran testler | 52 |
| Normal testlerde başarısızlık | 0 |
| Checkstyle ihlal sayısı | 0 |
| Servis katmanı dal kapsamı | %100 |
| Proje geneli dal kapsamı | %96 |
| Proje geneli komut kapsamı | %89 |

### 8.5. Otomatik Raporlama

Pipeline yapılandırmasında aşağıdaki raporların artifact
olarak yüklenmesi sağlanmaktadır:

- `jacoco-report`: Kod kapsamı raporları.
- `surefire-reports`: Normal ve hata etiketli test sonuçları.
- `checkstyle-report`: Statik kod analizi raporu.

### 8.6. CI/CD Kanıtları

GitHub Actions üzerinde main dalına yapılan son commit
sonrasında pipeline başarılı olarak tamamlanmıştır.

![GitHub Actions başarılı pipeline](img/ci-pipeline-sonucu.png)

**GitHub Actions bağlantısı:**

https://github.com/Nisanur1954/-bil002-bankaccount--24010903078-/actions


## 9. Bulunan Hatalar

| Hata No | Açıklama | Hangi Teknikle Bulundu | Etki Seviyesi |
|---|---|---|---|
| H-01 | Sıfır TL para yatırma işleminin kabul edilmesi | Kara kutu (EP, BVA), API / Entegrasyon | Orta |
| H-02 | Reddedilen para yatırma ve çekme işlemlerinde FAILED kaydının oluşturulmaması | Kara kutu (EP, BVA) | Düşük |
| H-03 | Hesap bakiyesinin tamamının çekilememesi | Kara kutu (BVA), BDD, API / Entegrasyon | Orta |
| H-04 | PREMIUM hesabın günlük çekim limitine eşit işlemin reddedilmesi | Kara kutu (BVA), BDD, API / Entegrasyon | Orta |
| H-05 | Dondurulmuş veya kapalı hedef hesaba transfer yapılabilmesi | Kara kutu (Karar Tablosu), BDD, API / Entegrasyon | Yüksek |
| H-06 | Aynı hesaba transfer yapılabilmesi | Kara kutu (Karar Tablosu), BDD, API / Entegrasyon | Yüksek |
| H-07 | Sıfırdan farklı bakiyeye sahip hesabın kapatılabilmesi | Kara kutu (Durum Geçişi), BDD, API / Entegrasyon | Yüksek |
| H-08 | Dondurulmuş hesabın tekrar dondurulabilmesi | Kara kutu (Durum Geçişi), BDD, API / Entegrasyon | Yüksek |
| H-09 | Negatif başlangıç bakiyesiyle hesap oluşturulabilmesi | Beyaz kutu, BDD, API / Entegrasyon | Yüksek |
| H-10 | Aktif olmayan hesaplarda para çekme durum kontrolünün hatalı olması | Beyaz kutu, BDD, API / Entegrasyon | Yüksek |
| H-11 | Aylık faiz hesaplamasında tam sayı işlemleri nedeniyle hassasiyet kaybı | Beyaz kutu, BDD, API / Entegrasyon | Kritik |
| H-12 | Önceki gün yapılan para çekme işlemlerinin günlük limite dahil edilmesi | Beyaz kutu | Orta |
| H-13 | Bulunmayan hesap sorgusunda HTTP 404 yerine HTTP 200 döndürülmesi | API / Entegrasyon | Orta |
| H-14 | Eşzamanlı para yatırma işlemlerinde bakiye kaybı | JMeter performans ve eşzamanlılık testi | Kritik |


BDD/Cucumber testleriyle daha önce belirlenen dokuz farklı
hata bulgusu yeniden doğrulanmıştır.

API/Entegrasyon testleriyle mevcut 10 farklı hata yeniden
doğrulanmış ve HTTP katmanına özgü H-13 numaralı yeni hata
tespit edilmiştir.

Aynı hatalar farklı test teknikleriyle doğrulandığında
yeni hata numaraları oluşturulmamıştır.

Toplam benzersiz hata bulgusu sayısı 13'tür.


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


### H-13: Bulunmayan Hesap Sorgusunda Yanlış HTTP Durum Kodu

**Hata No:** H-13

**Etki Seviyesi:** Orta

**Test Tekniği:** API / Entegrasyon Testi (MockMvc)

**İlgili Gereksinimler:**

- R-10: Hesap sorgulama.
- GEREKSINIMLER.md Bölüm 7: Hesap bulunamadığında HTTP 404
  Not Found döndürülmelidir.
- API.md: GET /api/accounts/{accountNumber} endpoint'i.

**Test ID:** API-10

**Test Sınıfı:** AccountControllerIntegrationTest.java

**Test Metodu:** `getAccount_bulunamayan_404Donmeli`

**İlgili Kaynak Dosya:** AccountController.java

**İlgili Kaynak Metot:** `getAccount`

**Hata Açıklaması:**

Sistemde mevcut olmayan bir hesap numarası sorgulandığında
API, HTTP 404 Not Found yerine HTTP 200 OK yanıtı
döndürmektedir.

**Ön Koşul:**

Sorgulanan hesap numarası sistemde mevcut olmamalıdır.

**Hatayı Yeniden Oluşturma Adımları:**

1. BankAccount API uygulamasını çalıştır.
2. Sistemde bulunmayan bir hesap numarası belirle.
3. GET /api/accounts/{accountNumber} isteği gönder.
4. Döndürülen HTTP durum kodunu kontrol et.

**Beklenen Sonuç:**

- HTTP 404 Not Found döndürülmelidir.
- Hata yanıtı gereksinim belgesindeki JSON formatına
  uygun olmalıdır.

**Gerçekleşen Sonuç:**

- HTTP 200 OK döndürülmüştür.
- Test, HTTP durum kodu doğrulamasında başarısız olmuştur.

**Test Çıktısı:**

    Response status expected:<404> but was:<200>

**Kök Neden Analizi:**

AccountController sınıfındaki getAccount metodunda
aşağıdaki yapı kullanılmaktadır:

    return accountService.findAccount(accountNumber)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.ok(null));

findAccount metodu boş Optional döndürdüğünde
orElse(ResponseEntity.ok(null)) ifadesi çalışmaktadır.

Bu ifade bulunamayan hesap için HTTP 404 yerine
HTTP 200 ve boş yanıt gövdesi oluşturulmasına neden
olmaktadır.

**Etki Analizi:**

API istemcileri mevcut olmayan bir hesabın sorgulanmasını
başarılı bir işlem olarak değerlendirebilir.

Bu durum istemci uygulamalarında hatalı işlem akışlarına
ve hata yönetimi problemlerine neden olabilir.

Doğrudan parasal kayıp veya bakiye değişikliği
oluşturduğuna ilişkin bir bulgu bulunmadığından etki
seviyesi Orta olarak belirlenmiştir.

**Önerilen Çözüm:**

Hesap bulunamadığında HTTP 404 Not Found döndürülmeli
ve hata yanıtı gereksinim belgesinde belirtilen JSON
formatına uygun olmalıdır.

Proje kuralları gereği mevcut uygulama kodunda
herhangi bir hata düzeltmesi yapılmamıştır.

**Kanıt:**

![H-13 entegrasyon test sonucu](img/api-hata-testleri.png)

[Entegrasyon hata testleri çıktısı](test-sonuclari/api-hata-testleri.txt)

**Durum:** Doğrulandı.

### H-14 — Eşzamanlı Para Yatırma İşlemlerinde Bakiye Kaybı

- **İlgili gereksinim:** R-2 — Para Yatırma (yatırılan tutarın hesap bakiyesine eklenmesi).
- **Test tekniği:** Performans testi ve eşzamanlılık kontrolü.
- **Kullanılan araç:** Apache JMeter 5.6.3 ve Postman.
- **Etki seviyesi:** Kritik.
- **Test planı:** bankaccount-yuk-testi.jmx

**Hatayı yeniden oluşturma adımları:**

1. Başlangıç bakiyesi 1.000 TL olan STANDARD türünde aktif bir hesap oluşturulur.
2. JMeter üzerinde 50 eşzamanlı kullanıcı tanımlanır.
3. Kullanıcılar 60 saniye boyunca aynı hesaba 10 TL yatırma ve bakiye sorgulama işlemleri gerçekleştirir.
4. Başarılı para yatırma işlemlerinin sayısı CSV sonuç dosyasından hesaplanır.
5. Postman üzerinden hesabın son bakiyesi sorgulanır.
6. Beklenen bakiye ile gerçekleşen bakiye karşılaştırılır.

**Beklenen davranış:**

Başarılı olarak gerçekleştirilen bütün para yatırma işlemlerinin hesap bakiyesine eksiksiz yansıması ve son bakiyenin 32.250 TL olması beklenmektedir.

**Gerçekleşen davranış:**

3.125 para yatırma işleminin tamamı başarılı olarak raporlanmasına rağmen son bakiye 28.950 TL olarak ölçülmüştür. Beklenen ve gerçekleşen bakiye arasında 3.300 TL fark bulunmaktadır.

**Olası teknik neden:**

Eşzamanlı işlemler sırasında aynı hesap bakiyesinin birden fazla işlem tarafından okunması ve güncellenmesi sonucunda güncelleme kaybı (Lost Update) oluşmuş olabilir. Kesin kök neden canlı sunucunun kaynak koduna erişilmediği için doğrulanamamıştır.

**Çözüm önerisi:**

Atomik bakiye güncelleme işlemleri, optimistic locking veya pessimistic locking yöntemleri değerlendirilerek eşzamanlı işlemlerde veri tutarlılığı sağlanmalıdır.

**Etki:**

Finansal veri tutarlılığının bozulmasına ve doğrudan para kaybına neden olduğu için kritik seviyede sınıflandırılmıştır.

**Kanıtlar:**

- [JMeter test sonuçları](../performans/sonuclar/tutarlilik-testi.csv)
- [Gerçek bakiye sorgulaması](img/jmeter-bakiye-tutarliligi.png)




### Hata Kanıtları

**Denklik sınıfı test sonuçları:**

![EP hata testleri](img/ep-hata-testleri.png)

**Sınır değer analizi test sonuçları:**

![BVA test sonuçları](img/bva-yatirma-testleri.png)

**Ayrıntılı test çıktıları:**

- [EP hata testleri](test-sonuclari/ep-hata-testleri.txt)
- [BVA testleri](test-sonuclari/bva-yatirma-testleri.txt)

## 10. Sonuç ve Değerlendirme

BankAccount API uygulaması, proje kapsamında farklı yazılım
doğrulama ve sınama teknikleri kullanılarak değerlendirilmiştir.

Statik test, kara kutu testi, beyaz kutu testi, test güdümlü
geliştirme (TDD), davranış güdümlü geliştirme (BDD), API
entegrasyon testi ve performans testi uygulanmıştır.

### Genel Test Sonuçları

| Test Tekniği | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Kara Kutu | 67 | 45 | 22 |
| Beyaz Kutu | 28 | 22 | 6 |
| TDD | 5 | 5 | 0 |
| BDD | 29 | 18 | 11 |
| API Entegrasyon | 54 | 41 | 13 |
| **Toplam** | **183** | **131** | **52** |

Normal testlerin tamamı başarıyla sonuçlanmıştır.
Hata etiketli 52 test ise uygulamadaki mevcut hataları
başarıyla ortaya çıkarmıştır.

### Kod Kapsamı ve Statik Analiz

- Servis katmanı dal kapsamı: %100
- Servis katmanı komut kapsamı: %100
- Controller katmanı dal kapsamı: %100
- Controller katmanı komut kapsamı: %100
- Proje geneli dal kapsamı: %96
- Proje geneli komut kapsamı: %89
- Checkstyle ihlal sayısı: 0

Servis katmanı için belirlenen minimum %80 dal kapsamı
hedefi aşılmıştır.

### Tespit Edilen Hataların Dağılımı

| Etki Seviyesi | Hata Sayısı |
|---|---:|
| Kritik | 2 |
| Yüksek | 6 |
| Orta | 5 |
| Düşük | 1 |
| **Toplam** | **14** |

### Performans ve Veri Tutarlılığı

JMeter ile 50 eşzamanlı kullanıcı kullanılarak yük testleri
gerçekleştirilmiştir.

İlk yük testinde 25.898 HTTP isteği gerçekleştirilmiş ve
HTTP hata oranı %0 olarak ölçülmüştür.

İkinci yük testinde 6.226 HTTP isteği gerçekleştirilmiş
ve HTTP hata oranı yine %0 olarak ölçülmüştür. Ancak
beklenen hesap bakiyesi ile gerçekleşen hesap bakiyesi
arasında 3.300 TL fark tespit edilmiştir.

Bu sonuç, HTTP isteklerinin başarılı olmasının tek başına
finansal veri tutarlılığını garanti etmediğini göstermektedir.

### Genel Değerlendirme

Farklı test tekniklerinin birlikte kullanılması, uygulamanın
işlevsel davranışlarının, sınır değerlerinin, durum
geçişlerinin, kod kapsamının ve eşzamanlı işlem
davranışlarının değerlendirilmesini sağlamıştır.

Tespit edilen 14 farklı hata, ilgili gereksinimler ve test
kanıtları ile raporlanmıştır.

Özellikle finansal hesaplama ve eşzamanlı bakiye güncelleme
hatalarının öncelikli olarak giderilmesi önerilmektedir.

Uygulamadaki mevcut hatalar proje kuralları gereği
düzeltilmemiş, testler aracılığıyla belgelenmiştir.