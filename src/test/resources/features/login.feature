@JH
Feature: Login

  Scenario Outline: Login con multiples usuarios
    Given el usuario abre la pagina
    When inicia sesion con "<user>" y "<pass>"
    Then valida "<resultado>"

    Examples:
      | user            | pass         | resultado |
      | standard_user   | secret_sauce | success   |
      | locked_out_user | secret_sauce | error     |
      | locked_out_user | secret_sauce | success   |
