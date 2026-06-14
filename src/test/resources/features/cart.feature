Feature: Carrito

  Scenario: Agregar producto
    Given usuario logueado
    When agrega producto al carrito
    Then valida producto en carrito