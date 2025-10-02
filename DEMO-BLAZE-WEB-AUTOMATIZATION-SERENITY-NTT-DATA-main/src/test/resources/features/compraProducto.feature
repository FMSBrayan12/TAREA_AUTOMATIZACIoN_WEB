@HU03-CompraProducto @CompraProducto
Feature: Realizar compra en la página web Demo Blaze

  @ESC03 @CompraExitosa
  Scenario Outline: Validar que el usuario realice una compra de manera exitosa
    Given el actor ingresa a la página web de Demon Blaze
    And selecciona el item Log in para el regisrto de usuario
    When se logea ingresando nombre de usuario "<usuario>"  y contrasenia "<contrasenia>"
    And selecciona un producto de la lista
    And añade el producto al carrito
    And va al carrito de compras
    And selecciona Place Order
    And completa el formulario de compra con nombre "<nombre>", país "<pais>", ciudad "<ciudad>", tarjeta "<tarjeta>", mes "<mes>" y año "<anio>"
    And hace clic en el botón Purchase
    Then se muestra el mensaje de confirmación "Thank you for your purchase!"

    Examples:
      | usuario    | contrasenia   | nombre   | pais | ciudad | tarjeta          | mes | anio |
      | rsoles23   | rsoles2025 | John Doe | Peru | Lima   | 1234567890123456 | 12  | 2025 |