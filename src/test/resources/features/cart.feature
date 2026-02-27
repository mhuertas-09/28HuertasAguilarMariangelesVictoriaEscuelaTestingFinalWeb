Feature: Carrito de compras

  @Cart @HappyPath @TEST-1
  Scenario: Agregar producto al carrito
    Given el usuario inicia sesion correctamente
    When el usuario agrega un producto al carrito
    Then el producto debe visualizarse en el carrito

  @Cart @HappyPath @TEST-2
  Scenario: Eliminar producto del carrito
    Given el usuario tiene un producto en el carrito
    When el usuario elimina el producto del carrito
    Then el carrito debe quedar vacio

  @Cart @UnhappyPath @TEST-3
  Scenario: Intentar hacer checkout con carrito vacio
    Given el usuario inicia sesion correctamente
    When el usuario intenta hacer checkout sin productos
    Then debe navegar a la pagina de checkout