# BIL 002 Dönem Projesi Test Raporu

**Öğrenci Adı:** Nisanur Çelik  
**Öğrenci No:** 24010903078  
**Tarih:** 18.12.2026  
**Repo URL (Kısım 1):** https://github.com/Nisanur1954/-bil002-bankaccount--24010903078-  
**Repo URL (Kısım 2):** https://github.com/Nisanur1954/bil002-selenium-24010903078

---

## KISIM 1 — BankAccount API Testleri

Ölçüt: BankAccount API için doğru davranış ve hata sınıflandırması, ödevin [Gereksinimler](GEREKSINIMLER.md) ve [API Referansı](API.md) belgelerine dayanır. PASS, beklenen davranışın gerçekleşmesini; FAIL, doğrulamanın başarısız olmasını; ERROR, beklenmeyen istisnayı belirtir. Hata etiketli testlerde FAIL/ERROR, gereksinim ihlalini ortaya çıkaran beklenen test sonucudur. H-01–H-14, benzersiz hata kimlikleridir. Farklı test tekniklerinde aynı hata yeniden sayılmaz.

## 1. Statik Test Sonuçları

(SonarQube / Checkstyle bulguları)

| # | Araç | Dosya:Satır | Kural / Bulgu | Önem | Yorum |
|---|------|-------------|---------------|------|-------|
| 1 | Checkstyle | - | 0 ihlal | - | Denetim başarıyla tamamlandı. |

### Checkstyle Analizi

Checkstyle 3.4.0 Maven eklentisi, `mvn checkstyle:check` komutuyla çalıştırılmıştır. SonarQube çalıştırılmamıştır.

| Denetim | Tarih | İhlal | Süre | Sonuç |
|---|---|---:|---:|---|
| İlk analiz | 15.12.2026 | 0 | 15,488 sn | BUILD SUCCESS |
| Kara kutu sonrası | 15.12.2026 | 0 | 1,492 sn | BUILD SUCCESS |
| BDD ve API sonrası | 17.12.2026 | 0 | - | BUILD SUCCESS |
| Nihai kontrol (negatif endpoint testi sonrası) | 18.12.2026 | 0 | 2,134 sn | BUILD SUCCESS |

![İlk Checkstyle analizi: 0 ihlal](img/checkstyle-sonucu.png)

Sıfır Checkstyle ihlali, iş kurallarının doğru uygulandığı anlamına gelmez.

## 2. Kara Kutu Test Vakaları

Test sınıfı: AccountServiceBlackBoxTest. Denklik sınıfları, sınır değerleri, karar tabloları ve durum geçişleri test edilmiştir.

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

#### Test kanıtları

![EP ilk çalıştırma: ayrıştırma öncesi](img/ep-ilk-test-sonuclari.png)

![EP normal testlerin ilk çalıştırması](img/ep-normal-testler.png)

![EP hata etiketli testlerin ilk çalıştırması](img/ep-hata-testleri.png)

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

#### İlk çalıştırmalar (ayrıştırma öncesi)

Başlangıç bakiyesi birikimli çekim testlerinde 40.000 TL olarak seçilmiştir. İlk çalıştırmalar, ret davranışı ve FAILED kayıt doğrulaması tek testteyken elde edilen sonuçlardır; güncel toplamlar aşağıdaki nihai tabloda verilmiştir.

| Grup | Toplam | Başarılı | Başarısız (FAIL + ERROR) | Süre |
|---|---:|---:|---:|---:|
| Para yatırma | 9 | 5 | 4 | - |
| Para çekme | 9 | 4 | 5 | 12,104 sn |
| Birikimli günlük limit | 6 | 3 | 3 | 12,336 sn |

![Birikimli günlük limit ilk testi](img/bva-birikimli-limit-testleri.png)

![Para çekme ilk BVA testi](img/bva-cekme-testleri.png)

![Para yatırma ilk BVA testi](img/bva-yatirma-testleri.png)

- [Birikimli günlük limit çıktısı](test-sonuclari/bva-birikimli-limit-testleri.txt)
- [Para çekme çıktısı](test-sonuclari/bva-cekme-testleri.txt)
- [Para yatırma çıktısı](test-sonuclari/bva-yatirma-testleri.txt)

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

#### Nihai Sınır Değer Analizi Sonuçları

| Test Grubu | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Para yatırma | 12 | 8 | 4 |
| Para çekme | 12 | 7 | 5 |
| Birikimli günlük limit | 8 | 5 | 3 |
| **Toplam** | **32** | **20** | **12** |

Ret ve FAILED kayıt doğrulamaları ayrı testlere ayrılmıştır; 32 testin 12’si H-01, H-02, H-03 veya H-04 bulgusunu ortaya çıkarmıştır.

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
| Test ID | DT-01 | DT-02 | DT-03 | DT-04 | DT-05 | DT-06 | DT-07 | DT-08 | DT-09 |
| Sonuç | PASS | PASS | FAIL H-05 | FAIL H-06 | PASS | PASS | PASS | PASS | PASS |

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

#### Ek transfer senaryoları

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| DT-10 | Kapalı kaynak hesap | Ret | Ret* | PASS |
| DT-11 | Kapalı hedef hesap | Ret | Kabul | FAIL (H-05) |
| DT-12 | Negatif transfer tutarı | Ret | Ret | PASS |
| DT-13 | Günlük çekim limitinden fazla transfer | Kabul | Kabul | PASS |
| DT-14 | Transfer sonrası günlük çekim hakkı | Etkilenmemeli | Etkilenmedi | PASS |

\* DT-10’da kapalı hesabın bakiyesi sıfır olduğundan, ret nedeni yalnızca hesap durumu olarak ayrıştırılamamıştır.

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
| K2 | BVA-06, BVA-06B | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K3 | BVA-07, BVA-08 | Kabul | Kabul | PASS |
| K4 | BVA-09, BVA-09B | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K5 | BVA-13, BVA-14, BVA-19, BVA-20 | Kabul | Kabul | PASS |
| K6 | BVA-15, BVA-15B, BVA-21, BVA-21B | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |
| K7 | BVA-16, BVA-17, BVA-22, BVA-23 | Kabul | Limit altı kabul, limite eşit tutar ret | FAIL (H-04) |
| K8 | BVA-18, BVA-18B, BVA-24, BVA-24B | Ret ve FAILED kaydı | Ret, kayıt yok | FAIL (H-02) |

Sınır değer analizi kapsamında hazırlanan testler limit karar
tablosuyla eşleştirilmiştir. Aynı senaryolar için tekrar test
metodu oluşturulmamıştır.

BVA ile ortak kullanılan senaryoların bulguları H-02 ve H-04 altında açıklanmıştır.

#### Ek Günlük Limit Kontrolleri

| Test ID | Senaryo | Beklenen | Gerçekleşen | Sonuç |
|---|---|---|---|---|
| DT-15 | STANDARD başarısız çekimin limiti etkilememesi | Kabul | Kabul | PASS |
| DT-16 | PREMIUM başarısız çekimin limiti etkilememesi | Kabul | Kabul | PASS |

#### Karar tablosu test özeti

DT-01–DT-14: 14 test, 11 başarılı, 3 başarısız (H-05 ve H-06); süre 11,328 sn. DT-15–DT-16: 2 test, 2 başarılı; süre 11,504 sn. Limit karar tablosunda referans verilen BVA testleri yeniden sayılmamıştır.

![Transfer karar tablosu testleri](img/dt-transfer-testleri.png)

![Ek günlük limit testleri](img/dt-limit-testleri.png)

- [Transfer çıktısı](test-sonuclari/dt-transfer-testleri.txt)
- [Ek limit çıktısı](test-sonuclari/dt-limit-testleri.txt)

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

#### Durum geçiş testlerinin özeti

11 geçişin 8’i başarılı, 3’ü başarısızdır; beklenmeyen istisna ve atlanan test yoktur (11,073 sn). H-07 ve H-08 için istisna kontrolü başarısız olduğu anda sonraki bakiye/durum doğrulamaları çalışmamıştır.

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

H-02 için 11 bağımsız kayıt kontrolü oluşturulmuştur. EP/BVA’da ret doğrulamaları ile FAILED kayıt doğrulamaları ayrı sayılmıştır.

| Test Tekniği | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Denklik sınıfı (EP) | 8 | 4 | 4 |
| Sınır değer analizi (BVA) | 32 | 20 | 12 |
| Karar tablosu (DT) | 16 | 13 | 3 |
| Durum geçişi (ST) | 11 | 8 | 3 |
| **Toplam** | **67** | **45** | **22** |

Kara kutu teknikleri H-01–H-08 olmak üzere sekiz farklı gereksinim ihlali belirlemiştir. Ayrıntılı kayıtlar Bölüm 9’dadır.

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
| Proje Geneli Branch Coverage | %75 | %96 | %98,15 |
| Proje Geneli Instruction Coverage | %58 | %66 | %90,82 |

Kara ve beyaz kutu sonrasındaki ölçüm (TDD öncesi):

| Sınıf | Kapsanan Dal | Kapsanmayan Dal | Dal Kapsamı | Satır Kapsamı |
|---|---:|---:|---:|---:|
| AccountService | 48 | 0 | %100 | %100 |
| TransactionService | 0 | 0 | N/A | %100 |
| Service paketi | 48 | 0 | %100 | %100 |

TransactionService sınıfında JaCoCo tarafından ölçülen karar dalı
bulunmadığından dal kapsamı N/A olarak gösterilmektedir.

TDD öncesi 121/121 satır ve 26/26 metot kapsanmıştır. TDD sonrası nihai ölçüm Bölüm 3.6’dadır.

### 3.2. Test Edilen Metotlar ve Karar Dalları

| Metot | Dal / Koşul | Test ID | Kontrol / kapsama durumu |
|---|---|---|---|
| createAccount | Null hesap sahibi | WB-01 | Evet |
| createAccount | Boş hesap sahibi | WB-02 | Evet |
| createAccount | Geçersiz hesap türü | WB-03 | Evet |
| createAccount | Null başlangıç bakiyesi | WB-04 | Evet |
| createAccount | Negatif başlangıç bakiyesi | WB-05 | Eksik kontrol* |
| deposit | Null işlem tutarı | WB-06 | Evet |
| withdraw | Null işlem tutarı | WB-07 | Evet |
| withdraw | Sıfır işlem tutarı | WB-08 | Evet |
| withdraw | Negatif işlem tutarı | WB-09 | Evet |
| withdraw | FROZEN hesap | WB-10 | Eksik kontrol* |
| withdraw | CLOSED hesap | WB-11 | Eksik kontrol* |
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
| getDailyWithdrawalTotal | Önceki günün işlemleri | WB-28 | Eksik kontrol* |

\* İlgili davranış test edilmiştir ancak gerekli kontrol kaynak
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

Kara ve beyaz kutu aşamasında 95 testten 67’si başarılı, 28’i hatayı ortaya çıkaran sonuç vermiştir (25 FAIL, 3 ERROR). Bu aşamada 12 benzersiz hata bulunmuştur.

- [Bu aşamanın normal test çıktıları](test-sonuclari/nihai-normal-testler.txt)
- [Bu aşamanın hata test çıktıları](test-sonuclari/nihai-hata-testleri.txt)

### 3.4. Kapsanmayan Dalların Değerlendirilmesi

Service paketinde JaCoCo tarafından ölçülen 48 karar dalının
tamamı kapsanmıştır. Bu nedenle service paketinde kapsanmayan
karar dalı bulunmamaktadır.

Ancak %100 kod kapsamı uygulamanın hatasız olduğunu
göstermemektedir. Kaynak kodunda bulunmayan kontroller ve yanlış
uygulanan iş kuralları nedeniyle yüksek kapsam oranına rağmen
başarısız testler bulunmaktadır.

### 3.5. Test Kanıtları

![Başlangıç JaCoCo kapsamı](img/whitebox-baslangic-kapsami.png)

![Kara ve beyaz kutu sonrası JaCoCo kapsam raporu](img/whitebox-kapsam-sonucu.png)

- [JaCoCo CSV raporu](kapsama/jacoco.csv)
- [Normal test sonuçları](test-sonuclari/whitebox-normal-testler.txt)
- [Hata etiketli test sonuçları](test-sonuclari/whitebox-hata-testleri.txt)

### 3.6. Nihai Regresyon ve Kod Kapsamı Sonuçları

Bu ölçüm, TDD, BDD ve MockMvc testleri ile hesap listeleme endpoint’inin negatif HTTP format testinin eklendiği 18.12.2026 tarihli nihai yerel çalıştırmaya aittir.

| Test Tekniği | Toplam | Başarılı | Başarısız |
|---|---:|---:|---:|
| Kara Kutu | 67 | 45 | 22 |
| Beyaz Kutu | 28 | 22 | 6 |
| TDD | 5 | 5 | 0 |
| BDD | 29 | 18 | 11 |
| API Entegrasyon | 55 | 42 | 13 |
| **Toplam** | **184** | **132** | **52** |

Normal test çalıştırması:

    Tests run: 132, Failures: 0, Errors: 0, Skipped: 0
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
| Proje Geneli Instruction Coverage | %90,82 (1.177/1.296) |
| Proje Geneli Branch Coverage | %98,15 |
| Kapsanan karar dalı | 53/54 |
| Service kapsanan satır | 122/122 |
| Service kapsanan metot | 27/27 |
| Analiz edilen sınıf | 20 |

Servis dal kapsamı %80 hedefini aşmıştır. Proje genelinde kapsanmayan tek karar dalı GlobalExceptionHandler sınıfındadır (1/2 dal kapsamı). Eksik iş kuralı kontrolleri, mevcut karar dallarının tamamının kapsanmasıyla ortadan kalkmaz. Nihai değerler aşağıdaki JaCoCo CSV dosyasından hesaplanmıştır.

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

Kırmızı, yeşil ve yeniden düzenleme aşamaları ayrı commit’lerle belgelenmiştir; 72 normal regresyon testinin tamamı başarılıdır. Mevcut kasıtlı hatalar düzeltilmemiştir. Arama için Türkçeye özgü karakterlerin harf dönüşümleri ve boş owner parametresi ayrıca test edilmemiştir.

## 5. BDD / Cucumber Senaryoları

### 5.1. Test Yaklaşımı

Cucumber 7.18.1, Gherkin, JUnit 5 ve Spring Boot Test ile beş yeni feature dosyası hazırlanmıştır. Senaryolar gereksinimlere dayanan Türkçe iş diliyle yazılmıştır. Given başlangıç koşulunu, When işlemi, Then/And beklenen sonucu belirtir; Scenario Outline ve Examples veri güdümlü senaryoları tanımlar.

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
| BDD-24 | STANDARD hesap aylık faiz | 1.002,50 TL | 1.002,00 TL | FAIL - H-11 |
| BDD-25 | PREMIUM hesap aylık faiz | 1.004,17 TL | 1.004,00 TL | FAIL - H-11 |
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

9 assertion başarısızlığı ve 2 beklenmeyen istisna (BDD-08/H-03, BDD-10/H-04) kaydedilmiştir.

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

### 5.8. Genel Değerlendirme

27 yeni ve 2 örnek senaryo toplam 29 çalıştırılabilir test oluşturmuştur. 18 normal senaryo başarılı, 11 hata etiketli senaryo beklenen biçimde başarısızdır. Dokuz farklı mevcut hata yeniden doğrulanmıştır; yeni hata kimliği oluşturulmamıştır. HTML raporları Bölüm 5.5–5.6’da, Checkstyle sonucu Bölüm 1’de verilmiştir.

## 6. API / Entegrasyon Testleri

### 6.1. Test Yaklaşımı

Spring Boot Test, JUnit 5 ve MockMvc ile uygulama bağlamında HTTP istekleri, durum kodları ve JSON yanıtları; servis/veritabanı davranışları, bakiye, hesap durumu ve işlem geçmişi doğrulanmıştır. Beklenen sonuçlar API.md ve GEREKSINIMLER.md belgelerine dayanır.

### 6.2. Test Sınıfları

Test sınıfları aşağıdaki paket içerisinde bulunmaktadır:

`tr.edu.sakarya.bil002.integration`

| Test Sınıfı | Normal Test | Hata Etiketli Test | Toplam |
|---|---:|---:|---:|
| AccountControllerIntegrationTest.java | 34 | 10 | 44 |
| TransactionControllerIntegrationTest.java | 8 | 3 | 11 |
| **Toplam** | **42** | **13** | **55** |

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
| 406 Not Acceptable | İstenen yanıt formatı desteklenmiyor |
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
| API-55 | GET | /api/accounts | Accept: application/xml; desteklenmeyen yanıt formatı | 406 | 406 | PASS |

Hesap listeleme endpoint’i için ayrı bir iş kuralı hatası tanımlanmadığından, JSON yanıt üreten endpoint’te HTTP içerik uzlaşması kontrol edilmiştir. `getAllAccounts_desteklenmeyenFormat_406Donmeli` metodu tek başına 18.12.2026 tarihinde çalıştırılmış; 1 test, 0 başarısız, 0 hata, 0 atlanan sonucu alınmıştır. Bu test üretim kodu değiştirilmeden eklenmiştir.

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
| API-38 | POST | /api/accounts/{no}/interest | Kuruş hassasiyetinde faiz | 200, 1.002,50 TL | 200, 1.002,00 TL | FAIL - H-11 |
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

İlk entegrasyon çalıştırmasının sonucu:

    Tests run: 41, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS
    Total time: 11.740 s

İlk normal entegrasyon testlerinin tamamı başarılı olmuştur. API-55 ilavesinden sonra normal entegrasyon testi sayısı 42’ye, tüm normal regresyon testi sayısı 132’ye çıkmıştır; nihai regresyonda başarısız normal test veya çalışma hatası bulunmamıştır (Bölüm 3.6).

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

### 6.8. MockMvc Testlerinin Genel Değerlendirmesi

55 entegrasyon testinden 42 normal test başarılı, 13 hata etiketli test beklenen biçimde başarısızdır. H-13, HTTP katmanında yeni bulunan hatadır (Bölüm 9); API testleri sonrasında toplam 13 benzersiz hata belirlenmiştir. Checkstyle sonucu Bölüm 1’de verilmiştir.

**Endpoint kapsamı (pozitif ve negatif senaryo varlığı):**

| Metot | Endpoint | Pozitif test | Negatif test |
|---|---|---|---|
| POST | /api/accounts | API-01 | API-03 |
| GET | /api/accounts | API-07 | API-55 |
| GET | /api/accounts/{no} | API-09 | API-10 |
| POST | /api/accounts/{no}/deposit | API-11 | API-12 |
| POST | /api/accounts/{no}/withdraw | API-18 | API-19 |
| POST | /api/accounts/{no}/freeze | API-27 | API-28 |
| POST | /api/accounts/{no}/unfreeze | API-30 | API-31 |
| POST | /api/accounts/{no}/close | API-33 | API-34 |
| POST | /api/accounts/{no}/interest | API-37 | API-39 |
| POST | /api/transactions/transfer | API-41 | API-42 |
| GET | /api/accounts/{no}/transactions | API-50 | API-52 |
| GET | /api/transactions/{no} | API-53 | API-54 |
| **Kapsam** | **12 temel endpoint** | **12/12 (%100)** | **12/12 (%100)** |

Hesap sahibi filtresi (API-08), GET /api/accounts endpoint’inin isteğe bağlı sorgu parametresidir; ayrı bir endpoint olarak sayılmamıştır. Kapsam oranı senaryo varlığını gösterir; hataları yakalayan negatif testlerin başarılı olduğu anlamına gelmez.

### 6.9. Postman API Testleri

Postman Collection v2.1 standardına uygun bir API test koleksiyonu hazırlanmıştır. Koleksiyon, BankAccount API uygulamasının 12 temel endpoint'ini ve TDD kapsamında geliştirilen hesap sahibi filtreleme özelliğini kapsamaktadır.

Koleksiyon dosyası: [bankaccount.postman_collection.json](postman/bankaccount.postman_collection.json)

#### 6.9.1. Koleksiyon Yapısı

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

#### 6.9.2. Test Yöntemi

- HTTP istekleri Postman Collection Runner aracılığıyla çalıştırılmıştır.
- HTTP durum kodları ve JSON yanıtları pm.test() assertion'ları ile doğrulanmıştır.
- Hesap numaraları dinamik olarak oluşturulmuş ve ortam değişkenlerine kaydedilmiştir.
- Parasal karşılaştırmalarda 0.001 tolerans kullanılmıştır.
- Başarılı işlemler, geçersiz girdiler, sınır değerleri ve bilinen uygulama hataları test edilmiştir.
- Normal testler ile bilinen hata testleri ayrı çalıştırılmıştır.
- Yerel ve canlı sunucu için ayrı environment tanımlanmıştır.
- Her çalıştırmada iterasyon sayısı 1 olarak belirlenmiştir.

#### 6.9.3. Yerel ve Canlı Sunucu Test Sonuçları

| Ölçüt | Yerel Normal | Yerel Hata | Canlı Normal | Canlı Hata |
|---|---:|---:|---:|---:|
| HTTP isteği | 80 | 47 | 80 | 47 |
| Toplam assertion | 177 | 109 | 177 | 109 |
| Başarılı assertion | 177 | 76 | 176 | 76 |
| Başarısız assertion | 0 | 33 | 1 | 33 |
| Atlanan assertion | 0 | 0 | 0 | 0 |
| Çalıştırma hatası | 0 | 0 | 0 | 0 |
| Toplam süre (sn) | 5.910 | 2.642 | 14.852 | 6.851 |

İki ortam toplamı: 254 HTTP isteği, 572 assertion (505 başarılı, 67 başarısız), 0 çalıştırma hatası. Bu sayı otomatik JUnit/Cucumber test toplamına dahil edilmez.

#### 6.9.4. Yerel Ortam Sonuçları

Yerel normal çalıştırma: %100 assertion başarısı.

![Postman yerel normal test sonuçları](img/postman-normal-testler.png)

Bilinen hata çalıştırması, gereksinime göre beklenen davranışı doğrular.

![Postman yerel hata testleri](img/postman-hata-testleri.png)

#### 6.9.5. Canlı Sunucu Sonuçları

Öğretim elemanı tarafından sağlanan canlı servis laboratuvarında aynı Postman koleksiyonu kullanılarak testler gerçekleştirilmiştir.

Normal testlerde 177 assertion'ın 176'sı başarılı olmuştur. Başarı oranı %99,44 olarak hesaplanmıştır.

![Postman canlı normal test sonuçları](img/postman-canli-normal-testler.png)

Bilinen hata çalıştırmalarının toplam assertion sonuçları iki ortamda aynıdır. H-03 ve H-04 canlı ortamda da doğrulanmıştır.

![Postman canlı hata testleri](img/postman-canli-hata-testleri.png)

#### 6.9.6. TDD Özelliğinin Ortamlar Arasındaki Farkı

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

#### 6.9.7. Genel Değerlendirme ve Sınırlılıklar

Postman testleri ile uygulamanın HTTP durum kodları, JSON yanıtları, hesap durumları, bakiye değişimleri ve işlem geçmişi kontrolleri gerçekleştirilmiştir.

Başarısız assertion sayısı benzersiz yazılım hatası sayısını ifade etmemektedir. Bir uygulama hatası birden fazla assertion'ın başarısız olmasına neden olabilmektedir.

Çalıştırma sonuçları ekran görüntüleriyle belgelenmiştir; tüm başarısız assertion’lar ortamlar arasında tek tek karşılaştırılmamıştır.

Canlı sunucu erişim kodu çalışma zamanında verilmiştir. Rapor görsellerinde özel erişim adresleri maskelenmiştir. Aşağıda doğrulama durumu yalnızca eldeki tekil kanıtlara göre belirtilmiştir.

| Bulgu | Canlı servis kanıtı |
|---|---|
| H-03 | POSTMAN-86: 200 yerine 422 |
| H-04 | POSTMAN-88: 200 yerine 422 |
| H-14 | JMeter ve bakiye sorgusu (Bölüm 7.4) |
| Diğer 11 bulgu | Yerel testlerle belgelenmiştir. Canlı assertion’ların tümü tek tek eşleştirilemediğinden bu bulgular için kesin canlı doğrulama sayısı verilmemiştir. |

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
| Ortalama yanıt süresi | 111,15 ms | 466,09 ms |
| Medyan yanıt süresi | 105 ms | 310 ms |
| P90 yanıt süresi | 118 ms | 1.000,30 ms |
| P95 yanıt süresi | 125 ms | 1.190,65 ms |
| P99 yanıt süresi | 171 ms | 1.973 ms |
| Minimum yanıt süresi | 96 ms | 158 ms |
| Maksimum yanıt süresi | 1.881 ms | 26.883 ms |
| Throughput | 431,79 istek/sn | 90,45 istek/sn |
| Alınan veri | 345,69 KB/sn | 72,39 KB/sn |
| Gönderilen veri | 94,26 KB/sn | 19,75 KB/sn |
| HTTP hata oranı | %0 | %0 |
| APDEX (T=500 ms, F=1.500 ms) | 1,000 (yuvarlanmış) | Ölçüm değeri eldeki JSON’da yok |

Karşılaştırmada iki test için de JMeter HTML Dashboard’un Statistics tablosuna ait `statistics.json` dosyalarındaki Total ölçümleri esas alınmıştır. Önceki ham CSV hesabında birinci P90 123 ms, ikinci P90 1.000 ms bulunmuştu; yöntem/yuvarlama farklılığını önlemek için tabloda Dashboard değerleri kullanılmıştır. APDEX yalnızca birinci testin Dashboard ekranında doğrulanmıştır.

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

18.12.2026 tarihinde aynı hesabın işlem geçmişi canlı servisten tekrar sorgulanmış; HTTP 404 Not Found alınmıştır. Önceki yük testindeki 3.125 başarılı HTTP yatırma isteğine ait SUCCESS işlem kayıtlarının sayısı ve tutar toplamı sonradan doğrulanamamıştır. Bu nedenle bakiye farkı kanıtlanmış olsa da kayıp güncelleme hipotezi, işlem geçmişi kontrolüyle ayrıca doğrulanmış sayılmamıştır.

### 7.5. Performans Sonuçlarının Değerlendirilmesi

Her iki yük testinde de HTTP hata oranı %0 olarak ölçülmüştür. Bununla birlikte ikinci testte ortalama yanıt süresi ve P90 değerinin yükseldiği, throughput değerinin ise düştüğü gözlemlenmiştir.

Canlı sunucunun kaynak kullanımı ve ağ koşulları ölçülmediğinden performans farklılığının kesin nedeni belirlenememiştir.

HTTP hata oranının sıfır olmasına karşın bakiye tutarsızlığı gözlenmiştir (H-14, Bölüm 9).

### 7.6. Test Çıktıları

- [JMeter test planı](../performans/bankaccount-yuk-testi.jmx)
- [Birinci yük testi CSV sonuçları](../performans/sonuclar/yuk-testi.csv)
- [İkinci yük testi CSV sonuçları](../performans/sonuclar/tutarlilik-testi.csv)
- [Birinci yük testi HTML raporu](../performans/sonuclar/html-rapor/index.html)
- [İkinci yük testi HTML raporu](../performans/sonuclar/tutarlilik-html-rapor/index.html)
- [Birinci yük testi ayrıntılı istatistikleri](../performans/sonuclar/html-rapor/statistics.json)
- [İkinci yük testi ayrıntılı istatistikleri](../performans/sonuclar/tutarlilik-html-rapor/statistics.json)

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
| Pipeline | BIL002 CI Pipeline #14 |
| Branch | main |
| Commit | 3a2111e |
| Çalıştırma tarihi | 18.12.2026 |
| Çalıştırma süresi | 1 dakika 4 saniye |
| Pipeline sonucu | SUCCESS |
| @hata testleri | 52 |
| Hatayı yakalayan (kırmızı) | 52 |
| Geçen hata testi | 0 |
| Artifact sayısı | 3 |

GitHub Actions özetinde 52 hata testinin tamamının hatayı yakaladığı ve üç artifact oluşturulduğu doğrulanmıştır. Hata testleri adımının exit code 1 uyarısı, beklenen başarısızlıklarla uyumludur; genel iş akışı SUCCESS durumundadır. Yerel 132 normal test ve kapsam sayıları Bölüm 3.6’da verilmiştir. Rapora ilişkin sonraki commit’lerin sonucu Actions sayfasından kontrol edilmelidir.

### 8.5. Otomatik Raporlama

Pipeline yapılandırmasında aşağıdaki raporların artifact
olarak yüklenmesi sağlanmaktadır:

- `jacoco-report`: Kod kapsamı raporları.
- `surefire-reports`: Normal ve hata etiketli test sonuçları.
- `checkstyle-report`: Statik kod analizi raporu.

### 8.6. CI/CD Kanıtları

![GitHub Actions #14: başarılı pipeline, 52 hata testi özeti ve üç artifact](img/ci-nihai-ozet.png)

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

Hata kimlikleri tekrar sayılmamıştır: kara/beyaz kutu ile 12, MockMvc ile H-13, canlı eşzamanlılık testiyle H-14 bulunmuştur. Aşağıda her bulgu için gereksinim, yeniden üretme koşulu, beklenen ve gerçekleşen davranış, test kanıtı ve etki gerekçesi verilmiştir.

### H-01: Sıfır TL Yatırma İşleminin Reddedilmemesi

- **Gereksinim:** R-2.2; Bölüm 7.
- **Yeniden üretme:** ACTIVE STANDARD hesap aç (1.000 TL); 0 TL yatırmayı dene.
- **Beklenen:** İşlem reddedilir; API 400 döndürür.
- **Gerçekleşen:** Beklenen istisna oluşmaz; API 200 döndürür.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`deposit_sifirMiktar_reddedilmeli` (EP-02), `deposit_sifirTL_sinirDegeri` (BVA-02); API-13 (Bölüm 6.4.2).
- **Etki:** Orta; sıfır tutar sınırındaki iş kuralı ihlali.

### H-02: Reddedilen İşlemlerin Geçmişe Kaydedilmemesi

- **Gereksinim:** R-2.7, R-3.8, Bölüm 6.
- **Yeniden üretme:** Var olan hesap için negatif yatırma, FROZEN/CLOSED hesaba yatırma, yatırma limiti aşımı, bakiyeden fazla çekim veya günlük/birikimli çekim limiti aşımı oluştur; işlem geçmişini sorgula.
- **Beklenen:** Ret, değişmeyen bakiye/durum ve ilgili işlem türünde FAILED kayıt.
- **Gerçekleşen:** Ret gerçekleşir ve bakiye/durum korunur; FAILED kayıt bulunmaz.
- **Yakalayan testler:** AccountServiceBlackBoxTest, EP-03B, EP-04B, EP-05B, BVA-01B, BVA-06B, BVA-09B, BVA-12B, BVA-15B, BVA-18B, BVA-21B, BVA-24B. Tam metot adları Bölüm 2.1–2.2 eşleştirme tablolarındadır; örnek: `deposit_negatifMiktar_failedKaydiOlusturulmali`.
- **Kök neden değerlendirmesi:** Mevcut kayıt metodu SUCCESS durumunu oluşturur; reddedilen işlemlere ilişkin FAILED kayıt akışı yoktur.
- **Etki:** Düşük; işlem geçmişi eksikliği izlenebilirliği azaltır.

### H-03: Hesap Bakiyesinin Tamamının Çekilememesi

- **Gereksinim:** R-3.4, R-3.6 ve R-3.7.
- **Yeniden üretme:** ACTIVE STANDARD hesap (1.000 TL) oluştur; 1.000 TL çek.
- **Beklenen:** İşlem başarılı, yeni bakiye 0 TL, SUCCESS kayıt.
- **Gerçekleşen:** Yetersiz bakiye istisnası; API 422.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`withdraw_tamBakiye_cekilebilmeli` (BVA-11); BDD-08; API-25; canlı Postman (Bölüm 6.9).
- **Etki:** Orta; tam bakiye sınırında geçerli işlem reddedilir.

### H-04: PREMIUM Hesabın Günlük Çekim Limitine Eşit Tutarın Çekilememesi

- **Gereksinim:** R-3.5, Bölüm 3.
- **Yeniden üretme:** Yeterli bakiyeli ACTIVE PREMIUM hesapta 20.000 TL çek; ayrı hesapta aynı gün 12.000 TL ve 8.000 TL çek.
- **Beklenen:** Günlük toplam 20.000 TL kabul edilir.
- **Gerçekleşen:** Her iki durumda eşitlik sınırında limit aşımı istisnası; API 422.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`withdraw_premiumGunlukLimit` (BVA-17), `withdraw_premiumBirikimliLimitEsit` (BVA-23); BDD-10; API-26; canlı Postman.
- **Etki:** Orta; kapsayıcı günlük limit yanlış uygulanır.

### H-05: Aktif Olmayan Hedef Hesaba Transferin Reddedilmemesi

- **Gereksinim:** R-4.3.
- **Yeniden üretme:** Yeterli bakiyeli ACTIVE kaynak hesaptan FROZEN ve ayrı bir CLOSED hedef hesaba 250 TL transfer dene.
- **Beklenen:** Hedef ACTIVE değilse işlem reddedilir; API 409.
- **Gerçekleşen:** Beklenen istisna oluşmaz; BDD/API testlerinde transfer kabul edilir.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`transfer_hedefDondurulmus_reddedilmeli` (DT-03), `transfer_hedefKapali_reddedilmeli` (DT-11); BDD-15, BDD-16; API-47, API-48.
- **Etki:** Yüksek; hedef hesap durumuna ilişkin zorunlu kural atlanır.

### H-06: Aynı Hesaba Transferin Reddedilmemesi

- **Gereksinim:** R-4.4.
- **Yeniden üretme:** ACTIVE ve 1.000 TL bakiyeli hesabı hem kaynak hem hedef seç; 250 TL transfer dene.
- **Beklenen:** İşlem reddedilir; API 400.
- **Gerçekleşen:** Beklenen istisna oluşmaz; API 200.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`transfer_ayniHesap_reddedilmeli` (DT-04); BDD-17; API-43.
- **Etki:** Yüksek; yasaklı işlem kabul edilir.

### H-07: Bakiyesi Sıfır Olmayan Hesapların Kapatılmasının Reddedilmemesi

- **Gereksinim:** R-7.2.
- **Yeniden üretme:** 1.000 TL bakiyeli ACTIVE hesabı kapatmayı dene; ayrı FROZEN hesap için tekrarla.
- **Beklenen:** Ret; bakiye ve durum korunur; API 409.
- **Gerçekleşen:** Beklenen istisna oluşmaz; BDD-21’de hesap kapanır, API-35 200 döndürür.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`hesap_aktifBakiyeliHesapKapatilamaz` (ST-04), `hesap_dondurulmusBakiyeliHesapKapatilamaz` (ST-08); BDD-21; API-35.
- **Etki:** Yüksek; bakiyeli hesabın kapatılması kabul edilir. Bu testlerde doğrudan para kaybı ölçülmemiştir.

### H-08: Dondurulmuş Hesabın Tekrar Dondurulmasının Reddedilmemesi

- **Gereksinim:** R-5.1.
- **Yeniden üretme:** FROZEN hesabı tekrar dondurmayı dene.
- **Beklenen:** İşlem reddedilir; API 409.
- **Gerçekleşen:** Beklenen istisna oluşmaz; API 200.
- **Yakalayan testler:** AccountServiceBlackBoxTest.`hesap_dondurulmusHesapTekrarDondurulamaz` (ST-05); BDD-22; API-29.
- **Etki:** Yüksek; geçersiz durum geçişi kabul edilir.

### H-09: Negatif Başlangıç Bakiyesinin Reddedilmemesi

- **Gereksinim:** R-1.4.
- **Yeniden üretme:** STANDARD hesap açma isteğinde başlangıç bakiyesini -100 TL yap.
- **Beklenen:** İşlem reddedilir; API 400.
- **Gerçekleşen:** Beklenen IllegalArgumentException oluşmaz; API 201.
- **Yakalayan testler:** AccountServiceWhiteBoxTest.`createAccount_negatifBakiye_reddedilmeli` (WB-05); BDD-05; API-05.
- **Kök neden:** createAccount metodunda negatif başlangıç bakiyesi kontrolü yoktur.
- **Etki:** Yüksek; zorunlu hesap açma kuralı atlanır.

### H-10: Para Çekme İşleminde Hesap Durumunun Kontrol Edilmemesi

- **Gereksinim:** R-3.3; Bölüm 7.
- **Yeniden üretme:** 1.000 TL bakiyeli FROZEN hesaptan 100 TL çek; 0 TL bakiyeli CLOSED hesaptan 100 TL çekmeyi dene.
- **Beklenen:** Her iki işlem de hesap durumu nedeniyle reddedilir; API 409.
- **Gerçekleşen:** FROZEN hesapta ret oluşmaz (API 200); CLOSED hesapta hesap durumu hatası yerine yetersiz bakiye hatası oluşur (API 422).
- **Yakalayan testler:** AccountServiceWhiteBoxTest.`withdraw_dondurulmusHesap_reddedilmeli` (WB-10), `withdraw_kapaliHesap_reddedilmeli` (WB-11); BDD-11; API-21, API-22.
- **Kök neden:** withdraw metodunda ACTIVE durum kontrolü eksiktir.
- **Etki:** Yüksek; FROZEN hesapta yasaklı para çekme yapılabilir, CLOSED hesap için hata kodu da yanlıştır.

### H-11: Faiz Hesaplamasında Ondalık Hassasiyet Kaybı

- **Gereksinim:** R-8.3, R-8.4.
- **Yeniden üretme:** 1.000 TL bakiyeli STANDARD ve PREMIUM ACTIVE hesaplara ayrı ayrı aylık faiz uygula.
- **Beklenen:** Yarım yukarı yöntemle kuruşa yuvarlanan yeni bakiyeler sırasıyla 1.002,50 TL ve 1.004,17 TL.
- **Gerçekleşen:** 1.002,00 TL ve 1.004,00 TL.
- **Yakalayan testler:** AccountServiceWhiteBoxTest.`calculateInterest_standartHesap_dogruFaiz` (WB-13), `calculateInterest_premiumHesap_dogruFaiz` (WB-14); BDD-24, BDD-25; API-38.
- **Kök neden:** Tam sayı dönüşümünde ondalık hassasiyet kaybolur.
- **Etki:** Kritik; hesap bakiyesine eksik faiz eklenir.

### H-12: Önceki Günün Çekimlerinin Günlük Limite Dahil Edilmesi

- **Gereksinim:** R-3.5, G-6, Bölüm 3.
- **Yeniden üretme:** Önceki gün 2.000 TL, bugün 1.000 TL başarılı çekim kaydı olan hesap için günlük çekim toplamını sorgula.
- **Beklenen:** 1.000 TL.
- **Gerçekleşen:** 3.000 TL.
- **Yakalayan test:** TransactionServiceWhiteBoxTest.`getDailyWithdrawalTotal_oncekiGunuSaymamali` (WB-28).
- **Kök neden:** Repository sorgusunda işlem tarihine göre filtreleme yapılmaz.
- **Etki:** Orta; günlük limit yanlış hesaplanır.

### H-13: Bulunmayan Hesap Sorgusunda Yanlış HTTP Durum Kodu

- **Gereksinim:** R-10.2, Bölüm 7; API Referansı.
- **Yeniden üretme:** Mevcut olmayan hesap numarasıyla GET /api/accounts/{accountNumber} isteği gönder.
- **Beklenen:** HTTP 404 ve gerekli hata JSON biçimi.
- **Gerçekleşen:** HTTP 200 ve boş yanıt; durum kodu doğrulaması başarısızdır.
- **Yakalayan test:** AccountControllerIntegrationTest.`getAccount_bulunamayan_404Donmeli` (API-10). [Test çıktısı](test-sonuclari/api-hata-testleri.txt).
- **Kök neden:** AccountController.getAccount metodunda boş Optional durumunda `orElse(ResponseEntity.ok(null))` çalışır.
- **Etki:** Orta; istemci bulunamayan hesabı başarılı sorgu olarak değerlendirebilir.

### H-14 — Eşzamanlı Para Yatırma İşlemlerinde Bakiye Kaybı

- **Gereksinim:** R-2.5.
- **Yeniden üretme:** Canlı serviste 1.000 TL bakiyeli ACTIVE STANDARD hesap aç. JMeter’da 50 kullanıcı, 5 sn ramp-up, planlanan 60 sn süreyle aynı hesaba 10 TL yatırma ve sorgulama çalıştır. Başarılı yatırmaları CSV’den say, Postman ile son bakiyeyi sorgula.
- **Beklenen:** 3.125 başarılı yatırma için 32.250 TL.
- **Gerçekleşen:** 28.950 TL; 3.300 TL eksik bakiye. Tüm HTTP istekleri başarılıdır.
- **Yakalayan test:** JMeter `bankaccount-yuk-testi.jmx`, ikinci yük testi; [CSV](../performans/sonuclar/tutarlilik-testi.csv), [bakiye kanıtı](img/jmeter-bakiye-tutarliligi.png). Ayrıntılı ölçüm Bölüm 7.4’te.
- **Olası kök neden:** Eşzamanlı güncelleme kaybı (Lost Update); canlı kaynak kodu ve işlem izolasyonu incelenmediğinden kesin neden doğrulanmamıştır.
- **Etki:** Kritik; başarılı yatırmaların tümü bakiyeye yansımamıştır.
- **Öneri:** Atomik bakiye güncelleme, optimistic veya pessimistic locking teknikleri değerlendirilmelidir.

### Hata kanıtları ve izlenebilirlik

Her hata için test kimliği ve test metodu yukarıda, ilgili test sonuçları Bölüm 2–7’de yer almaktadır. Aynı görseller tekrar basılmamıştır. Beyaz kutu ilk hata çıktısı:

![Beyaz kutu ilk test sonuçları](img/whitebox-ilk-test-sonuclari.png)

[Ayrıntılı beyaz kutu test çıktısı](test-sonuclari/whitebox-ilk-test-sonuclari.txt)

## 10. Sonuç ve Değerlendirme

Nihai yerel otomatik test toplamı 184’tür: 132 normal test başarılı, 52 hata etiketli test beklenen biçimde başarısızdır (47 FAIL, 5 ERROR). Ayrıntılı teknik dağılım ve kod kapsamı Bölüm 3.6’da verilmiştir. Postman assertion’ları, JMeter istekleri ve Kısım 2 UI senaryoları bu sayıya dahil değildir.

| Etki Seviyesi | Hata Sayısı | Hata Kimlikleri |
|---|---:|---|
| Kritik | 2 | H-11, H-14 |
| Yüksek | 6 | H-05–H-10 |
| Orta | 5 | H-01, H-03, H-04, H-12, H-13 |
| Düşük | 1 | H-02 |
| **Toplam** | **14** | |

**Tekniklerin katkısı:** EP/BVA geçersiz girdileri, limit eşitliğini ve işlem kaydı eksikliklerini (H-01–H-04); karar tablosu transfer koşullarını (H-05–H-06); durum geçişi geçersiz hesap işlemlerini (H-07–H-08) ortaya çıkarmıştır. Beyaz kutu eksik kontrolleri, faiz ve gün hesabı hatalarını (H-09–H-12) belirlemiştir. BDD, daha önce bulunan dokuz hatayı iş senaryolarında yeniden doğrulamıştır. MockMvc, HTTP katmanına özgü H-13’ü; canlı JMeter testi ise yalnızca eşzamanlı çalıştırmada gözlemlenen H-14’ü ortaya çıkarmıştır.

**Kalite değerlendirmesi:** Servis dal kapsamı %100 ile %80 hedefini aşmış, proje geneli dal kapsamı %98,15 (53/54), pozitif ve negatif temel endpoint kapsamı ayrı ayrı %100 (12/12) olarak doğrulanmış, Checkstyle sıfır ihlal bildirmiştir. Yük testlerinde HTTP hata oranı %0 olsa da ikinci testte bakiye tutarlılığı bozulmuştur. Kapsama ve yanıt kodu tek başına doğruluk kanıtı değildir.

**Yeniden başlanırsa:** Test tasarımından itibaren gereksinim–test–bulgu izlenebilirliği tek tabloda yönetilebilir, ret doğrulamaları FAILED kayıt doğrulamalarından baştan ayrılabilir, canlı yük testi sonunda bakiye sorgusu otomatikleştirilebilir ve ham sonuçlar her çalıştırmada saklanabilir. H-11 ve H-14 öncelikli incelenmelidir. Proje kuralına uygun olarak mevcut kasıtlı hatalar düzeltilmemiştir.

---

## KISIM 2 — Selenium + Cucumber (Web Otomasyonu)

## K2.1 Seçilen Uygulama

- **Site / uygulama:** The Internet
- **Adres:** https://the-internet.herokuapp.com
- **GitHub deposu:** https://github.com/Nisanur1954/bil002-selenium-24010903078

**Neden seçildi:**

The Internet, web otomasyon testleri için geliştirilmiş bir
uygulamadır. Kullanıcı kimlik doğrulama, dinamik içerik,
form elemanları, dosya yükleme ve pencere yönetimi gibi farklı
test alanları içermesi nedeniyle tercih edilmiştir.

**Test edilen akışlar:**

- Kullanıcı girişi ve oturum kapatma
- Dinamik içerik yükleme
- Dinamik form kontrolleri
- Checkbox ve dropdown işlemleri
- Dosya yükleme
- JavaScript uyarı pencereleri
- Tarayıcı pencere yönetimi
- Tablo verilerinin doğrulanması ve sıralanması

## K2.2 Senaryo Tablosu

| Feature Dosyası | Senaryo Sayısı | Pozitif/Negatif | Scenario Outline? | Kısa Açıklama |
|---|---:|---|---|---|
| giris.feature | 8 | 2/6 | Evet | Geçerli ve geçersiz giriş, çıkış ve yetkisiz erişim |
| dinamik_yukleme.feature | 4 | 4/0 | Hayır | Dinamik içeriklerin oluşturulması ve görünürlüğü |
| dinamik_kontroller.feature | 4 | 4/0 | Hayır | Eleman ekleme, kaldırma, etkinleştirme ve devre dışı bırakma |
| form_elemanlari.feature | 4 | 4/0 | Evet | Checkbox ve dropdown seçimleri |
| dosya_yukleme.feature | 2 | 1/1 | Hayır | Geçerli dosya yükleme ve dosyasız yükleme |
| javascript_uyarilari.feature | 4 | 4/0 | Hayır | Alert, Confirm ve Prompt işlemleri |
| pencere_yonetimi.feature | 2 | 2/0 | Hayır | Yeni pencere açma ve ana pencereye dönme |
| tablo.feature | 2 | 2/0 | Hayır | Tablo verileri ve alfabetik sıralama |
| **Toplam** | **30** | **23/7** | **2** | |

Pozitif sütunu normal veya beklenen alternatif davranışları; negatif sütunu geçersiz giriş, yetkisiz erişim ve dosyasız yükleme senaryolarını kapsar.

Senaryolar Gherkin diliyle Türkçe olarak yazılmıştır.
Scenario Outline kullanılarak farklı girdiler aynı senaryo
taslağı üzerinden test edilmiştir.

## K2.3 Page Object Model Yapısı

| Page Sınıfı | Sorumluluğu |
|---|---|
| BasePage | Ortak WebDriver işlemleri ve bekleme yöntemleri |
| LoginPage | Kullanıcı adı, şifre, giriş ve hata mesajları |
| SecurePage | Güvenli alan ve oturum kapatma |
| DynamicLoadingPage | Dinamik içerik yükleme işlemleri |
| DynamicControlsPage | Dinamik form elemanlarının yönetimi |
| CheckboxPage | Checkbox seçim işlemleri |
| DropdownPage | Açılır menü işlemleri |
| FileUploadPage | Dosya yükleme ve sonuç doğrulama |
| JavaScriptAlertsPage | Alert, Confirm ve Prompt işlemleri |
| WindowsPage | Tarayıcı pencerelerinin yönetimi |
| DataTablesPage | Tablo verilerinin okunması ve sıralanması |

Page Object Model kullanılarak sayfa elemanlarının
locator tanımları ve tarayıcı işlemleri Page sınıflarında
toplanmıştır. Step Definition sınıflarında doğrudan
locator kullanılmamıştır.

DriverFactory sınıfı WebDriver yönetiminden, Hooks sınıfı
ise testlerin başlangıç ve bitiş işlemlerinden sorumludur.

Her senaryoda bağımsız bir tarayıcı oturumu oluşturulmuş
ve senaryo sonunda kapatılmıştır.

## K2.4 Bekleme (Wait) Stratejisi

Testlerde sabit bekleme süreleri yerine Explicit Wait
yaklaşımı kullanılmıştır.

BasePage sınıfında 15 saniyelik WebDriverWait tanımlanmıştır.

Kullanılan başlıca bekleme koşulları:

- visibilityOfElementLocated
- elementToBeClickable
- invisibilityOfElementLocated
- urlContains
- numberOfElementsToBe
- stalenessOf
- alertIsPresent
- numberOfWindowsToBe
- textToBePresentInElementLocated

Dinamik içeriklerin yüklenmesi, elemanların kaldırılması,
sayfa yönlendirmeleri ve yeni tarayıcı pencerelerinin
açılması ilgili koşullar gerçekleşene kadar beklenmiştir.

Thread.sleep() kullanılmamıştır. Implicit Wait süresi
sıfır olarak ayarlanmıştır.

## K2.5 Karşılaşılan Sorunlar ve Çözümler

| Sorun | Çözüm |
|---|---|
| Türkçe Gherkin adımlarının Java anotasyonlarıyla eşleştirilmesi | Cucumber tarafından desteklenen Given, When ve Then anotasyonları kullanılmıştır. |
| Yerel ChromeDriver çalıştırma sorunu | Windows güvenlik ayarları değiştirilmeden uyumlu Microsoft EdgeDriver kullanılmıştır. |
| Dinamik içeriklerin farklı sürelerde yüklenmesi | WebDriverWait ve ExpectedConditions kullanılmıştır. |
| CI ortamında StaleElementReferenceException oluşması | Giriş işleminden sonra sonuç mesajının görünmesi beklenmiş ve tekrarlanan görünürlük kontrolleri kaldırılmıştır. |
| Chrome Headless ortamında oturum kapatma yönlendirmesinin gerçekleşmemesi | Firefox desteği eklenmiş ve CI testleri Firefox Headless ortamına taşınmıştır. |
| Selenium CDP sürüm uyarıları | WebDriver komutlarıyla gerçekleştirilen testlerde sonuçlar ayrıca doğrulanmıştır. |

Chrome ortamındaki oturum kapatma probleminin kesin kök
nedeni doğrulanamamıştır. Test senaryosu silinmeden veya
beklenen davranış değiştirilmeden alternatif tarayıcı
ortamı kullanılmıştır.

Başarısız senaryolarda Hooks sınıfı aracılığıyla otomatik ekran görüntüsü alma mekanizması oluşturulmuştur. Önceki Chrome/Linux CI çalıştırmasının Cucumber XML raporunda 30 senaryonun 3’ü başarısızdır: UI-04 (StaleElementReferenceException), UI-06 (Inspector node hatası), UI-07 (oturum kapatma sırasında TimeoutException). Artifact arşivinde bu üç senaryoya ait otomatik ekran görüntüleri bulunur. Aşağıdaki gerçek kanıtta başarısız UI-07 sonrasında tarayıcı Secure Area sayfasında kalmıştır. Bu çalışma zamanı sorunları BankAccount hata listesine eklenmemiştir.

![Selenium CI — UI-07 oturum kapatma hatasında otomatik alınan ekran görüntüsü](img/selenium-ci-oturum-hatasi.png)

## K2.6 Çalıştırma Sonucu

Kullanılan teknolojiler:

- Java 17
- Apache Maven
- Selenium WebDriver 4.27.0
- Cucumber 7.18.1
- JUnit 5.10.3
- GitHub Actions

İlk tam kapsamlı yerel test çalıştırmasının sonuçları:

| Ölçüt | Sonuç |
|---|---:|
| Toplam senaryo | 30 |
| Başarılı | 30 |
| Başarısız | 0 |
| Çalışma zamanı hatası | 0 |
| Atlanan | 0 |
| Başarı oranı | %100 |
| Maven çalışma süresi | 1 dakika 52 saniye |

Maven test sonucu:

    Tests run: 30, Failures: 0, Errors: 0, Skipped: 0
    BUILD SUCCESS

![İlk yerel Selenium/Cucumber çalıştırması — 30 başarılı senaryo](img/selenium-nihai-sonuc.png)

GitHub Actions üzerinden testlerin otomatik çalıştırılması
ve test raporlarının artifact olarak saklanması sağlanmıştır.

- [GitHub Actions sonuçları](https://github.com/Nisanur1954/bil002-selenium-24010903078/actions)
- [Cucumber test raporları](https://github.com/Nisanur1954/bil002-selenium-24010903078/tree/main/docs/test-sonuclari)

**Nihai doğrulanan GitHub Actions sonucu:**

Ubuntu ortamında Firefox Headless kullanılarak yapılan
test çalıştırmasında 30 senaryonun tamamı başarıyla
tamamlanmıştır. Başarısız veya atlanan senaryo bulunmamaktadır.

- Başarılı commit: `a1aca19`
- Toplam test: 30; başarısız: 0; hata: 0; atlanan: 0.
- Başarı oranı: %100
- [Nihai Cucumber HTML ve XML raporları](https://github.com/Nisanur1954/bil002-selenium-24010903078/tree/main/docs/test-sonuclari)
