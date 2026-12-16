Feature: Para çekme
  Müşteri aktif hesabından bakiyesi ve günlük limiti dahilinde para çekebilmelidir.
  Kurallara aykırı çekim talepleri reddedilmeli, hesap bakiyesi değişmemelidir.

  Scenario: BDD-06 - Geçerli miktarda para çekilir ve bakiye doğru güncellenir
    Given çekim yapacak STANDARD türünde aktif bir hesap var ve bakiyesi 1000 TL
    When müşteri hesaptan 300 TL çeker
    Then çekim sonrası hesap bakiyesi 700 TL olmalı

  Scenario: BDD-07 - Bakiyeden fazla para çekme reddedilir ve bakiye değişmez
    Given çekim yapacak STANDARD türünde aktif bir hesap var ve bakiyesi 500 TL
    When müşteri hesaptan 800 TL çekmeye çalışır
    Then çekim talebi reddedilmeli
    And hesabın bakiyesi ve durumu çekim denemesinden önce olduğu gibi kalmalı

  # R-3.4 | Rapor: H-03
  @hata
  Scenario: BDD-08 - Bakiyenin tamamı çekilebilmelidir
    Given çekim yapacak STANDARD türünde aktif bir hesap var ve bakiyesi 750 TL
    When müşteri hesaptan 750 TL çeker
    Then çekim sonrası hesap bakiyesi 0 TL olmalı

  Scenario Outline: <kimlik> - <tür> hesapta günlük limit tutarında çekim yapılabilir
    Given çekim yapacak <tür> türünde aktif bir hesap var ve bakiyesi <bakiye> TL
    When müşteri hesaptan <çekim> TL çeker
    Then çekim sonrası hesap bakiyesi <kalan> TL olmalı

    Examples:
      | kimlik | tür      | bakiye | çekim | kalan |
      | BDD-09 | STANDARD | 8000   | 5000  | 3000  |

    # R-3.5 | Rapor: H-04
    @hata
    Examples:
      | kimlik | tür     | bakiye | çekim | kalan |
      | BDD-10 | PREMIUM | 25000  | 20000 | 5000  |

  # R-3.3 | Rapor: H-10
  @hata
  Scenario: BDD-11 - Dondurulmuş hesaptan para çekme reddedilmelidir
    Given çekim yapacak STANDARD türünde dondurulmuş bir hesap var ve bakiyesi 1000 TL
    When müşteri hesaptan 100 TL çekmeye çalışır
    Then çekim talebi reddedilmeli
    And hesabın bakiyesi ve durumu çekim denemesinden önce olduğu gibi kalmalı
