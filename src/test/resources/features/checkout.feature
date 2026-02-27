Feature: Proceso de checkout

  @Checkout @HappyPath @TEST-1
  Scenario: Compra exitosa
    Given el usuario tiene productos en el carrito
    When el usuario completa el formulario con datos validos
    And confirma la compra
    Then debe visualizar mensaje de compra exitosa

  @Checkout @UnhappyPath @TEST-2
  Scenario: Checkout con campos vacios
    Given el usuario tiene productos en el carrito
    When el usuario intenta continuar sin completar datos
    Then debe visualizar mensaje de error de checkout

  @Checkout @UnhappyPath @TEST-3
  Scenario: Checkout sin codigo postal
    Given el usuario tiene productos en el carrito
    When el usuario completa nombre y apellido pero no codigo postal
    Then debe visualizar mensaje de error de checkout