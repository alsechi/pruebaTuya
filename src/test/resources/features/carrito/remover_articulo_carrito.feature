# language: es
@carrito @CP-006
Característica: Remover artículos del carrito de compras en SwagLabs
  Yo como cliente de SwagLabs
  Necesito poder remover artículos del carrito
  Para gestionar mi compra correctamente

  Antecedentes:
    Dado que el usuario está en la página de login de SwagLabs
    Cuando el usuario ingresa el usuario "standard_user" y la contraseña "secret_sauce"
    Y hace clic en el botón de login

  @remover-desde-catalogo
  Escenario: Remover un artículo del carrito desde el catálogo
    Cuando agrega al carrito el producto "Sauce Labs Backpack"
    Entonces el contador del carrito debería mostrar "1"
    Cuando remueve del carrito el producto "Sauce Labs Backpack"
    Entonces el contador del carrito no debería ser visible
