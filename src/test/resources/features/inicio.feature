@inicio
Feature: Página principal de ParaBank
  Escenario de ejemplo para comprobar que el proyecto está bien configurado.

  @smoke
  Scenario: Abrir el formulario de registro desde la página principal
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    Then ve el título "Signing up is easy!"
