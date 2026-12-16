Feature: Hesap açma
  Müşteri geçerli bilgilerle STANDARD veya PREMIUM hesap açabilmelidir.
  Geçersiz bilgilerle yapılan hesap açma talepleri reddedilmelidir.

  Scenario Outline: <kimlik> - <tür> hesap başarıyla açılır
    Given hesap açmak isteyen bir müşteri var
    When müşteri "<ad>" adıyla "<tür>" türünde <bakiye> TL bakiyeli hesap açar
    Then açılan hesabın sahibi "<ad>" olmalı
    And açılan hesabın türü "<tür>" olmalı
    And açılan hesap aktif durumunda olmalı
    And açılan hesabın bakiyesi <bakiye> TL olmalı
    And açılan hesabın numarası 10 haneli olmalı

    Examples:
      | kimlik | ad           | tür      | bakiye |
      | BDD-01 | Ayşe Yılmaz  | STANDARD | 1000   |
      | BDD-02 | Mehmet Demir | PREMIUM  | 2500   |

  Scenario: BDD-03 - Boş müşteri adı reddedilir
    Given hesap açmak isteyen bir müşteri var
    When müşteri adını boş bırakarak "STANDARD" türünde 100 TL bakiyeli hesap açmaya çalışır
    Then hesap açma talebi reddedilmeli
    And sistemde yeni hesap oluşmamalı

  Scenario: BDD-04 - Geçersiz hesap türü reddedilir
    Given hesap açmak isteyen bir müşteri var
    When müşteri "Ali Veli" adıyla "GOLD" türünde 100 TL bakiyeli hesap açmaya çalışır
    Then hesap açma talebi reddedilmeli
    And sistemde yeni hesap oluşmamalı

  # R-1.4 | Rapor: H-09
  @hata
  Scenario: BDD-05 - Negatif başlangıç bakiyesi reddedilmelidir
    Given hesap açmak isteyen bir müşteri var
    When müşteri "Ali Veli" adıyla "STANDARD" türünde -100 TL bakiyeli hesap açmaya çalışır
    Then hesap açma talebi reddedilmeli
    And sistemde yeni hesap oluşmamalı
