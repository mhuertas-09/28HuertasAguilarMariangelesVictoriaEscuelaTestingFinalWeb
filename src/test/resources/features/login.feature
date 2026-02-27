Feature: Login en SauceDemo

  @Login @HappyPath @TEST-1
  Scenario: Login exitoso con usuario valido
    When el usuario ingresa credenciales validas
    Then debe visualizar el inventario

  @Login @UnhappyPath @TEST-2
  Scenario: Login con usuario bloqueado
    When el usuario ingresa usuario bloqueado
    Then debe visualizar mensaje de error de login

  @Login @UnhappyPath @TEST-3
  Scenario: Login con password incorrecto
    When el usuario ingresa password incorrecto
    Then debe visualizar mensaje de error de login

  @Login @UnhappyPath @TEST-4
  Scenario: Login con campos vacios
    When el usuario intenta iniciar sesion sin credenciales
    Then debe visualizar mensaje de error de login