Feature: Hesap durumu yönetimi
  Hesap; dondurulabilir, aktifleştirilebilir ve kapatılabilir.
  Geçersiz durum geçişleri reddedilmeli, hesabın durumu ve bakiyesi değişmemelidir.

  Scenario Outline: <kimlik> - Geçerli durum geçişi başarılı olur
    Given hesap durumu <başlangıç_durumu> ve bakiyesi <bakiye> TL olan bir hesap kayıtlı
    When hesaba <işlem> işlemi uygulanır
    Then hesabın yeni durumu <yeni_durum> olmalı
    And hesabın bakiyesi <bakiye> TL olarak korunmalı

    Examples:
      | kimlik | başlangıç_durumu | bakiye | işlem         | yeni_durum  |
      | BDD-18 | aktif            | 500    | dondurma      | dondurulmuş |
      | BDD-19 | dondurulmuş      | 500    | aktifleştirme | aktif       |
      | BDD-20 | aktif            | 0      | kapatma       | kapalı      |

  Scenario Outline: <kimlik> - Geçersiz durum geçişi reddedilir
    Given hesap durumu <başlangıç_durumu> ve bakiyesi <bakiye> TL olan bir hesap kayıtlı
    When hesaba <işlem> işlemi denenir
    Then durum değişikliği reddedilmeli
    And hesabın durumu ve bakiyesi işlemden önceki gibi kalmalı

    Examples:
      | kimlik | başlangıç_durumu | bakiye | işlem         |
      | BDD-23 | kapalı           | 0      | aktifleştirme |

    # BDD-21: R-7.2, Rapor H-07 | BDD-22: R-5.1, Rapor H-08
    @hata
    Examples:
      | kimlik | başlangıç_durumu | bakiye | işlem    |
      | BDD-21 | aktif            | 250    | kapatma  |
      | BDD-22 | dondurulmuş      | 400    | dondurma |
