# 0001: calcular el subtotal en el servidor

- **Estado:** aceptada
- **Fecha:** 2026-07-29

## Contexto

Al agregar un platillo a un pedido, el cliente manda un `subtotal`. La primera versión lo guardaba sin
comprobarlo, así que un cliente podía registrar un importe distinto al precio del platillo.

## Opciones consideradas

El historial solo muestra estas dos:

1. Guardar el `subtotal` que manda el cliente, como hacía la primera versión.
2. Calcularlo en el servidor con el precio guardado del platillo.

## Decisión

`OrderDetailService` calcula precio × cantidad y descarta el valor recibido. Después suma los
subtotales y guarda el resultado como total del pedido. El motivo, según el commit
[`63f7aaa`](https://github.com/Joako601/GastroLink/commit/63f7aaa), es no confiar en los datos del
cliente.

## Consecuencias

- El subtotal corresponde al precio del platillo en el momento de guardar el detalle. Un cambio de
  precio posterior no lo modifica.
- Cada alta o borrado de un detalle hace consultas adicionales para recalcular el total.
- El campo `subtotal` sigue siendo obligatorio en la petición aunque se ignore.
- La protección no es completa: `POST /orders` todavía acepta el `total` que manda el cliente.
