Feature: Inventario de productos

  @Inventory @HappyPath @TEST-1
  Scenario: Visualizar lista de productos
    Given el usuario inicia sesion correctamente
    Then debe visualizar la lista de productos

  @Inventory @HappyPath @TEST-2
  Scenario: Ordenar productos por precio menor a mayor
    Given el usuario inicia sesion correctamente
    When el usuario ordena productos por precio ascendente
    Then los productos deben ordenarse correctamente

  @Inventory @UnhappyPath @TEST-3
  Scenario: Intentar acceder al inventario sin login
    When el usuario navega directamente a la pagina de inventario sin login
    Then debe ser redirigido al login