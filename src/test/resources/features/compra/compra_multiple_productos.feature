# language: es
@compra @CP-008
Característica: Compra de múltiples productos en SwagLabs
  Yo como cliente de SwagLabs
  Necesito seleccionar entre 3 y 5 productos
  Para poder generar una compra exitosa

  Antecedentes:
    Dado que el usuario está en la página de login de SwagLabs
    Cuando el usuario ingresa el usuario "standard_user" y la contraseña "secret_sauce"
    Y hace clic en el botón de login

  @compra-exitosa
  Escenario: Realizar compra con 3 productos seleccionados
    Cuando agrega al carrito el producto "Sauce Labs Backpack"
    Y agrega al carrito el producto "Sauce Labs Bike Light"
    Y agrega al carrito el producto "Sauce Labs Bolt T-Shirt"
    Y hace clic en el ícono del carrito
    Entonces debería ver 3 productos en el carrito
    Cuando procede al checkout
    Y ingresa los datos de envío con nombre "Juan", apellido "QA" y código postal "05001"
    Y hace clic en continuar
    Entonces debería ver el resumen de la compra
    Cuando finaliza la compra
    Entonces debería ver el mensaje de confirmación "Thank you for your order!"
