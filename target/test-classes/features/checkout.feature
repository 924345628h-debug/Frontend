Feature: Checkout

  Scenario: Compra completa
    Given usuario con producto en carrito
    When completa el checkout
    Then valida compra exitosa