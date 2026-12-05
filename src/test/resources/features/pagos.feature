@pagos
Feature: Pago de servicios en ParaBank

  Como cliente de ParaBank
  Quiero pagar mis servicios desde mi cuenta principal
  Para mantener mis obligaciones al día

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Pago exitoso de servicios desde la cuenta principal
    When paga "<monto>" al beneficiario con los siguientes datos:
      | campo        | valor           |
      | nombre       | <beneficiario>  |
      | direccion    | Av. Principal 123 |
      | ciudad       | Lima            |
      | estado       | Lima            |
      | codigoPostal | 15001           |
      | telefono     | 987654321       |
      | cuenta       | 123456789       |
    Then debería ver el título "Bill Payment Complete"
    And debería ver que el pago a "<beneficiario>" por "<monto>" fue exitoso

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: La cuenta de verificación no coincide con el número de cuenta
    When intenta pagar "45" al beneficiario con los siguientes datos:
      | campo        | valor           |
      | nombre       | Sedapal         |
      | direccion    | Av. Principal 123 |
      | ciudad       | Lima            |
      | estado       | Lima            |
      | codigoPostal | 15001           |
      | telefono     | 987654321       |
      | cuenta       | 123456789       |
    Then debería ver el mensaje de error "The account numbers do not match."
