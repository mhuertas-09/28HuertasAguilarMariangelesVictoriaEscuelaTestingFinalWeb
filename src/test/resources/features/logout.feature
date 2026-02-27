Feature: Cierre de sesion

  @Logout @HappyPath @TEST-1
  Scenario: Cerrar sesion correctamente
    Given el usuario inicia sesion correctamente
    When el usuario cierra sesion
    Then debe regresar a la pagina de login

  @Logout @UnhappyPath @TEST-2
  Scenario: Intentar acceder al inventario despues de logout
    Given el usuario inicia sesion correctamente
    When el usuario cierra sesion
    And el usuario intenta navegar al inventario
    Then debe ser redirigido al login