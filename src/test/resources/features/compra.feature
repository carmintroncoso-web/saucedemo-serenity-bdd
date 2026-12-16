# language: es
Característica: Compra en SauceDemo

  @e2e
  Escenario: Comprar dos productos con el usuario estándar
    Dado que ingreso a SauceDemo con "standard_user" y "secret_sauce"
    Cuando agrego dos productos al carrito
    Y abro el carrito
    Entonces veo una unidad de cada producto seleccionado
    Cuando completo mis datos de compra con "Ana", "Pruebas" y "110111"
    Entonces el resumen incluye los dos productos seleccionados
    Cuando finalizo la compra
    Entonces veo la confirmación "THANK YOU FOR YOUR ORDER"

