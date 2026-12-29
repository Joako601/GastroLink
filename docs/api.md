# API

Referencia de los 29 endpoints y sus reglas, para quien consume la API. Con la aplicación encendida,
los esquemas y ejemplos están en `/swagger-ui/index.html` y el documento OpenAPI en `/v3/api-docs`.

## Autenticación

`POST /auth/login` recibe `email` y `password`, y devuelve `token` y `tokenType`. Las demás peticiones
llevan el token en la cabecera:

```http
Authorization: Bearer TOKEN
```

## Platillos

| Método y ruta | Resultado |
|---|---|
| `GET /dishes` | Todos los platillos |
| `GET /dishes/{id}` | Un platillo |
| `GET /dishes/available` | Los activos |
| `GET /dishes/search?name=` | Los que contienen el texto, sin distinguir mayúsculas |
| `GET /dishes/available/price/{price}` | Los activos con precio menor o igual |
| `POST /dishes` | Crea o actualiza |
| `DELETE /dishes/{id}` | Borra |

El nombre es obligatorio y no se repite, sin distinguir mayúsculas. El precio no puede ser negativo.

## Mesas

| Método y ruta | Resultado |
|---|---|
| `GET /tables` | Todas las mesas |
| `GET /tables/{id}` | Una mesa |
| `GET /tables/active` | Las activas |
| `GET /tables/status/{status}` | Las que tienen ese estado |
| `GET /tables/number/{number}` | La mesa con ese número |
| `GET /tables/available/capacity/{capacity}` | Las activas con esa capacidad o más |
| `POST /tables` | Crea o actualiza |
| `DELETE /tables/{id}` | Borra |

El número es obligatorio y no se repite. La capacidad debe ser mayor que cero. `status` es texto libre:
crear un pedido no lo cambia, y la búsqueda por capacidad no lo toma en cuenta.

## Pedidos

| Método y ruta | Resultado |
|---|---|
| `GET /orders` | Todos los pedidos |
| `GET /orders/{id}` | Un pedido |
| `GET /orders/table/{tableId}` | Los de una mesa |
| `GET /orders/table/{tableId}/ordered` | Los de una mesa, del más reciente al más antiguo |
| `GET /orders/range?start=&end=` | Los de un rango, con fechas como `2026-07-01T00:00:00` |
| `POST /orders` | Crea o actualiza |
| `DELETE /orders/{id}` | Borra el pedido y sus detalles |

La mesa debe existir y estar activa. `dateTime` es opcional: si falta, queda vacío.

## Detalles de pedido

| Método y ruta | Resultado |
|---|---|
| `GET /order-details` | Todos los detalles |
| `GET /order-details/{id}` | Un detalle |
| `GET /order-details/order/{orderId}` | Los de un pedido |
| `GET /order-details/dish/{dishId}` | Los que incluyen un platillo |
| `POST /order-details` | Crea o actualiza y recalcula el total del pedido |
| `DELETE /order-details/{id}` | Borra y recalcula el total del pedido |

La cantidad debe ser mayor que cero. El pedido y el platillo deben existir, y el platillo debe estar
activo. El `subtotal` recibido se reemplaza por precio × cantidad.

## Crear y actualizar

No hay `PUT` ni `PATCH`. `POST` crea un registro si el cuerpo no lleva su identificador (`dishId`,
`tableId`, `orderId` u `orderDetailId`) y actualiza el existente si lo lleva. En ambos casos responde
201. Al actualizar se reemplazan todos los campos.

Estos campos son obligatorios aunque el servidor los recalcule, porque no admiten un valor vacío:

| Recurso | Campos |
|---|---|
| Platillo | `price`, `active` |
| Mesa | `active` |
| Pedido | `total` |
| Detalle | `subtotal` |

## Códigos de respuesta

| Código | Cuándo |
|---|---|
| 200 | Consulta, borrado o login correctos |
| 201 | `POST` correcto, salvo el login |
| 400 | Falta un dato o su valor no es válido |
| 401 | Correo o contraseña incorrectos, o usuario inactivo, en el login |
| 403 | Petición sin token, o con uno vencido o no válido |
| 404 | El registro no existe |
| 409 | Nombre o número repetido, o platillo o mesa inactivos |
| 500 | Error no controlado, como borrar un platillo o una mesa con pedidos |

El cuerpo del error trae `timestamp`, `status`, `error` y `path`, pero no el motivo.
