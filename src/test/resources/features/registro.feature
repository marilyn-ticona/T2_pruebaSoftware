@registro
Feature: Registro de clientes en ParaBank

  Como cliente nuevo de ParaBank
  Quiero registrarme con mis datos personales
  Para poder abrir cuentas y realizar operaciones

  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke
  Scenario: Registro exitoso de un cliente nuevo
    When registra un cliente con los siguientes datos:
      | campo        | valor                  |
      | nombre       | Ana                    |
      | apellido     | Ticona                 |
      | direccion    | Av. Siempre Viva 742   |
      | ciudad       | Lima                   |
      | estado       | Lima                   |
      | codigoPostal | 15001                  |
      | telefono     | 987654321              |
      | ssn          | 123456789              |
      | clave        | Clave123               |
      | confirmacion | Clave123               |
    Then debería ver el título de bienvenida del usuario registrado
    And debería ver el mensaje "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validación de campos obligatorios del registro
    When registra un cliente con los siguientes datos:
      | campo        | valor                  |
      | nombre       | <nombre>               |
      | apellido     | Ticona                 |
      | direccion    | Av. Siempre Viva 742   |
      | ciudad       | Lima                   |
      | estado       | Lima                   |
      | codigoPostal | 15001                  |
      | telefono     | 987654321              |
      | ssn          | <ssn>                  |
      | clave        | Clave123               |
      | confirmacion | <confirmacion>         |
    Then debería ver el mensaje de error "<mensaje>"

    Examples:
      | nombre | ssn       | confirmacion | mensaje                             |
      |        | 123456789 | Clave123     | First name is required.             |
      | Ana    |           | Clave123     | Social Security Number is required. |
      | Ana    | 123456789 | OtraClave    | Passwords did not match.            |
