Feature: Realizar login com usuario valido
  Scenario: Login com usuario valido
    Given que o cliente deseje realizar o login
    And informe um "standard_user" e "secret_sauce" validos
    When clicar no botão de login
    Then ele será redirecionado para a tela de produtos
