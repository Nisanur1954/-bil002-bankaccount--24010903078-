Feature: Hesaplar arası transfer
  Müşteri iki aktif hesap arasında bakiyesi yettiği ölçüde transfer yapabilmelidir.
  Reddedilen transferde hiçbir hesabın bakiyesi değişmemelidir.

  Scenario: BDD-12 - İki aktif hesap arasında transfer başarılı olur
    Given gönderen müşterinin aktif durumunda ve 1000 TL bakiyeli bir hesabı var
    And alıcı müşterinin aktif durumunda ve 200 TL bakiyeli bir hesabı var
    When gönderen hesaptan alıcı hesaba 300 TL transfer edilir
    Then gönderen hesabın bakiyesi 700 TL olmalı
    And alıcı hesabın bakiyesi 500 TL olmalı

  Scenario: BDD-13 - Yetersiz bakiye nedeniyle transfer reddedilir
    Given gönderen müşterinin aktif durumunda ve 100 TL bakiyeli bir hesabı var
    And alıcı müşterinin aktif durumunda ve 200 TL bakiyeli bir hesabı var
    When gönderen hesaptan alıcı hesaba 300 TL transfer edilmeye çalışılır
    Then transfer reddedilmeli
    And iki hesabın bakiyesi de transferden önceki gibi kalmalı

  Scenario Outline: <kimlik> - Aktif olmayan hesap içeren transfer reddedilir
    Given gönderen müşterinin <gönderen_durumu> durumunda ve 1000 TL bakiyeli bir hesabı var
    And alıcı müşterinin <alıcı_durumu> durumunda ve <alıcı_bakiyesi> TL bakiyeli bir hesabı var
    When gönderen hesaptan alıcı hesaba 300 TL transfer edilmeye çalışılır
    Then transfer reddedilmeli
    And iki hesabın bakiyesi de transferden önceki gibi kalmalı

    Examples:
      | kimlik | gönderen_durumu | alıcı_durumu | alıcı_bakiyesi |
      | BDD-14 | dondurulmuş     | aktif        | 200            |

    # R-4.3 | Rapor: H-05
    @hata
    Examples:
      | kimlik | gönderen_durumu | alıcı_durumu | alıcı_bakiyesi |
      | BDD-15 | aktif           | dondurulmuş  | 200            |
      | BDD-16 | aktif           | kapalı       | 0              |

  # R-4.4 | Rapor: H-06
  @hata
  Scenario: BDD-17 - Aynı hesaba transfer reddedilmelidir
    Given gönderen müşterinin aktif durumunda ve 1000 TL bakiyeli bir hesabı var
    When gönderen hesaptan kendi hesabına 100 TL transfer edilmeye çalışılır
    Then transfer reddedilmeli
    And gönderen hesabın bakiyesi transferden önceki gibi kalmalı
