@login
Feature: Login de usuarios en Automation Exercise

  Como usuario registrado de Automation Exercise
  Quiero iniciar sesión con mis credenciales
  Para acceder a mi cuenta dentro de la plataforma

  Background:
    Given el usuario navega a la página principal
    And accede a la opción Signup Login

  @login_success
  Scenario Outline: Login exitoso con credenciales válidas
    When inicia sesión con email "<emailAddress>" y contraseña "<password>"
    Then debe visualizar que inició sesión correctamente como "<userName>"

    Examples:
      | emailAddress              | password   | userName   |
      | walterflores056@gmail.com | Prueba123. | Walter     |
      | waltertest@gmail.com      | Prueba789. | WalterTest |

  @login_failed
  Scenario Outline: Login fallido con credenciales inválidas
    When inicia sesión con email "<emailAddress>" y contraseña "<password>"
    Then debe visualizar el mensaje de error "<errorMessage>"

    Examples:
      | emailAddress              | password         | errorMessage                         |
      | walterflores056@gmail.com | claveIncorrecta  | Your email or password is incorrect! |
      | usuario.fake@test.com     | Prueba123.       | Your email or password is incorrect! |