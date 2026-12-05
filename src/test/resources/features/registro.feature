@registro
Feature: Registro de clientes en ParaBank

  @smoke @regresion
  Scenario: Registro exitoso de un cliente
    Given que Ana ingresa a la pagina de registro
    When completa el formulario de registro con los datos
      | nombre       | Ana         |
      | apellido     | Garcia      |
      | direccion    | Av. Espana  |
      | ciudad       | Trujillo    |
      | estado       | La Libertad |
      | codigoPostal | 13001       |
      | telefono     | 987654321   |
      | ssn          | 123456789   |
      | clave        | Banco2026   |
      | confirmacion | Banco2026   |
    Then deberia ver el titulo de bienvenida con su usuario
    And deberia ver el mensaje "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana ingresa a la pagina de registro
    When completa el formulario de registro con los datos
      | nombre       | <nombre>       |
      | apellido     | Garcia         |
      | direccion    | Av. Espana     |
      | ciudad       | Trujillo       |
      | estado       | La Libertad    |
      | codigoPostal | 13001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | clave        | Banco2026      |
      | confirmacion | <confirmacion> |
    Then deberia ver el error "<mensaje>"

    Examples:
      | nombre | ssn       | confirmacion | mensaje                             |
      |        | 123456789 | Banco2026    | First name is required.             |
      | Ana    |           | Banco2026    | Social Security Number is required. |
      | Ana    | 123456789 | Banco2027    | Passwords did not match.            |