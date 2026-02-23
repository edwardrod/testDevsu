Feature: Completar compra exitosa desde el catalogo hasta la confirmacion de pedido
  Scenario Outline: Usuario finaliza una compra con multiples productos y recibe confirmacion del pedido
    Given el usuario accede al catalogo de productos en Demoblaze
    When selecciona el producto "<producto1>" y lo agrega al carrito
    And selecciona el producto "<producto2>" y lo agrega al carrito
    And va al carrito e inicia el proceso de compra diligenciando el formulario con los datos:
      | Campo        | Valor                |
      | Nombre       | <nombre>             |
      | Pais         | <pais>               |
      | Ciudad       | <ciudad>             |
      | Tarjeta      | <tarjeta>            |
      | Mes          | <mes>                |
      | Ano          | <año>                |
    Then el sistema presenta un mensaje de confirmacion exitoso

    Examples:
      | producto1 | producto2      | nombre     | pais      | ciudad   | tarjeta          | mes | año  |
      | Samsung galaxy s6   | Nexus 6  | Eduar Rodriguez | Colombia  | Medellin | 4111111111111111 | 12  | 2028 |