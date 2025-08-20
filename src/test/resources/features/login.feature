Feature: Inicio de sesion en la web

  Background:
    Given que el usuario abre el sitio web

  Scenario Outline: Inicio de sesión exitoso
    When el usuario inicia sesion con las credenciales "<username>" y "<password>"
    Then deberia ver el mensaje "Products"

    Examples:
      | username                                | password     |
      | standard_user                           | secret_sauce |
      | problem_user                            | secret_sauce |