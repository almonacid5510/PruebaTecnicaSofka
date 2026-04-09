# language: es
Característica: Comprar productos en OpenCart
  Como un usuario invitado
  Quiero agregar productos al carrito y realizar el checkout
  Para completar la compra exitosamente

  Escenario: Compra de dos productos como invitado
    Dado que el usuario abre la página de OpenCart
    Cuando agrega "iPhone" al carrito
    Y agrega "MacBook" al carrito
    Y procede al checkout completando los datos de invitado
    Entonces debería ver el mensaje de confirmación "Your order has been placed!"