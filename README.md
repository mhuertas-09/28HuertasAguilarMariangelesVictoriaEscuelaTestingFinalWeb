## Automatización Web – SauceDemo
Proyecto de Pruebas Automatizadas con Cucumber + Selenium
 Descripción del Proyecto

Este proyecto consiste en la automatización de pruebas funcionales sobre la aplicación web SauceDemo utilizando:

- Java

- Selenium WebDriver

- Cucumber (BDD)

- JUnit

- Maven

La automatización valida los principales flujos del sistema mediante escenarios Happy Path y Unhappy Path, siguiendo buenas prácticas como:

- Patrón Page Object Model (POM)

- Uso de Hooks para configuración del navegador

- Separación de credenciales fuera de los archivos feature

- Organización por tags

- No repetición de apertura del navegador

- Alcance de la Automatización

Se automatizaron los siguientes módulos:

## Login

- Inicio de sesión correcto

- Usuario bloqueado

- Password incorrecto

- Intento sin credenciales

## Inventario

- Visualización de productos

- Ordenamiento por precio

- Intento de acceso sin login

## Carrito

- Agregar producto

- Eliminar producto

- Validación de carrito vacío

## Checkout

- Compra exitosa

- Validaciones de formulario incompleto

## Logout

- Cierre de sesión correcto

- Intento de acceso al inventario después de cerrar sesión

🏗 Estructura del Proyecto


- features → Escenarios en Gherkin

- pages → Métodos de interacción con la web

- steps → Definición de pasos Cucumber

- hooks → Configuración del navegador

- runners → Configuración de ejecución y tags

## Uso de Tags

Los escenarios están organizados con tags como:

- @Login

- @Inventory

- @Cart

- @Checkout

- @Logout

- @HappyPath

- @UnhappyPath

Esto permite ejecutar pruebas específicas según necesidad.

Ejemplo de ejecución por tag:

- mvn test -Dcucumber.filter.tags="@Login"