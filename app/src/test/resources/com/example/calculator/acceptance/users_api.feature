Feature: API de Usuarios - Pruebas de Aceptación

  Background:
    * url 'https://jsonplaceholder.typicode.com'

  Scenario: Obtener usuario existente retorna status 200
    Given path '/users/1'
    When method GET
    Then status 200
    And match response.id == 1
    And match response.name == 'Leanne Graham'

    Scenario: Verifica que el username sea Bret
    Given path '/users/1'
    When method GET
    Then status 200
    And match response.username == "Bret"

    Scenario: Respuesta contiene exactamente los campos requeridos
      Given path '/users/1'
      When method GET
      Then status 200
      And match response ==
      """
      {
        id:       '#number',
        name:     '#string',
        email:    '#string',
        username: '#string',
        address:  '#object',
        phone:    '#string',
        website:  '#string',
        company:  '#object'
      }
      """


  Scenario: Usuario inexistente retorna status 404
    Given path '/users/9999'
    When method GET
    Then status 404

  Scenario: Crear usuario retorna status 201
    Given path '/users'
    And request { "name": "Daniel Cetina", "email": "daniel@test.com" }
    When method POST
    Then status 201
    And match response.name == 'Daniel Cetina'

  Scenario Outline: Usuarios del 1 al 3 existen
    Given path '/users/<userId>'
    When method GET
    Then status 200
    And match response.id == <userId>

    Examples:
      | userId |
      | 1      |
      | 2      |
      | 3      |
