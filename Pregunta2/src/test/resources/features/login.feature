Feature: Inicio de sesion

  Scenario: Login exitoso
    Given que el usuario abre el navegador
    And ingresa a la pagina de login
    When ingresa el usuario "tomsmith"
    And ingresa la password "SuperSecretPassword!"
    And hace clic en Login
    Then se muestra el mensaje de inicio de sesion exitoso
    When hace clic en Logout
    Then retorna a la pagina de login