@pagos
Feature: Pago de servicios (Bill Pay)

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @regresion
  Scenario Outline: Realizar un pago de servicios desde la cuenta principal
    When realiza un pago con los datos del beneficiario
      | nombre             | <beneficiario> |
      | direccion          | Av. Espana 123 |
      | ciudad             | Trujillo       |
      | estado             | La Libertad    |
      | codigoPostal       | 13001          |
      | telefono           | 987654321      |
      | cuenta             | 123456         |
      | verificarCuenta    | 123456         |
      | monto              | <monto>        |
    Then debería ver el titulo de pago "Bill Payment Complete"
    And debería ver la confirmacion del pago a "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Validar que los numeros de cuenta del beneficiario coincidan
    When realiza un pago con los datos del beneficiario
      | nombre          | Luz del Sur    |
      | direccion       | Av. Espana 123 |
      | ciudad          | Trujillo       |
      | estado          | La Libertad    |
      | codigoPostal    | 13001          |
      | telefono        | 987654321      |
      | cuenta          | 123456         |
      | verificarCuenta | 654321         |
      | monto           | 120.50         |
    Then debería ver el error de pago "The account numbers do not match."