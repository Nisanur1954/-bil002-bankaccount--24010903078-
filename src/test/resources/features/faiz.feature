Feature: Aylık faiz
  Aktif hesaplara hesap türüne göre aylık faiz uygulanmalıdır.
  Dondurulmuş ve kapalı hesaplara faiz uygulanmamalıdır.

  Scenario Outline: <kimlik> - <tür> hesaba aylık faiz doğru uygulanır
    Given faiz uygulanacak <tür> türünde aktif durumunda ve <bakiye> TL bakiyeli bir hesap var
    When aylık faiz hesaplanıp hesaba işlenir
    Then faiz sonrası hesap bakiyesi <yeni_bakiye> TL olmalı

    # R-8.3 | Rapor: H-11
    @hata
    Examples:
      | kimlik | tür      | bakiye | yeni_bakiye |
      | BDD-24 | STANDARD | 1000   | 1002.50     |
      | BDD-25 | PREMIUM  | 1000   | 1004.17     |

  Scenario Outline: <kimlik> - <durum> hesaba faiz uygulanamaz
    Given faiz uygulanacak STANDARD türünde <durum> durumunda ve <bakiye> TL bakiyeli bir hesap var
    When aylık faizin uygulanması denenir
    Then faiz uygulaması reddedilmeli
    And hesabın bakiyesi ve durumu faiz denemesinden önceki gibi kalmalı

    Examples:
      | kimlik | durum       | bakiye |
      | BDD-26 | dondurulmuş | 1000   |
      | BDD-27 | kapalı      | 0      |
