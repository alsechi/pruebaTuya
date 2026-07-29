# language: es
@compra
Característica: Login y validación de productos en SwagLabs
  Yo como cliente de SwagLabs
  Necesito explorar la página y los artículos
  Para poder realizar una compra

  Antecedentes:
    Dado que el usuario está en la página de login de SwagLabs

  @CP-001 @login
  Escenario: Login exitoso con credenciales válidas
    Cuando el usuario ingresa el usuario "standard_user" y la contraseña "secret_sauce"
    Y hace clic en el botón de login
    Entonces debería ver el catálogo de productos

  @CP-003 @validacion-producto
  Escenario: Validar precio y descripción del producto Sauce Labs Backpack
    Cuando el usuario ingresa el usuario "standard_user" y la contraseña "secret_sauce"
    Y hace clic en el botón de login
    Y hace clic en el producto "Sauce Labs Backpack"
    Entonces debería ver el nombre del producto "Sauce Labs Backpack"
    Y debería ver el precio "$29.99"
    Y debería ver una descripción del producto no vacía
