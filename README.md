<p align="center">
  <img src="docs/assets/banner.svg" alt="GastroLink: pedidos y mesas de restaurante, por API REST. Un plato de pasta sobre un mantel a cuadros y, debajo, la comanda del pedido." width="100%">
</p>

# GastroLink

![Java 21](https://img.shields.io/badge/Java-21-lightgrey)
![Spring Boot 4.1](https://img.shields.io/badge/Spring%20Boot-4.1-lightgrey)
[![Licencia MIT](https://img.shields.io/badge/licencia-MIT-lightgrey)](LICENSE)

GastroLink es una API REST que administra el menú, las mesas y los pedidos de un restaurante, para
quien desarrolla la aplicación que usa el personal.

Cada pedido pertenece a una mesa y se compone de detalles: un platillo y su cantidad. El servidor
calcula el subtotal con el precio guardado del platillo y actualiza el total del pedido, sin usar el
subtotal que manda el cliente.

## Estado

Proyecto escolar. No tiene versiones publicadas ni está preparado para producción: revisa las
[limitaciones conocidas](#limitaciones-conocidas).

## Qué hace

- **Administra el menú.** Busca platillos por nombre o precio máximo y rechaza nombres repetidos, sin
  distinguir mayúsculas.
- **Administra las mesas.** Las filtra por número, estado o capacidad y no permite dos con el mismo
  número.
- **Registra pedidos.** Solo acepta mesas que existan y estén activas, y los consulta por mesa o por
  rango de fechas.
- **Calcula los importes.** Al agregar o quitar un detalle, vuelve a sumar el total del pedido.
- **Protege los datos con JWT.** Todo pide un token, salvo el login y la documentación de la API.
- **Se documenta sola.** Swagger UI muestra los endpoints y permite probarlos.

La lista completa está en [docs/api.md](docs/api.md).

## Inicio rápido

Necesitas JDK 21, Docker y los puertos 5432 y 8080 libres. Si el 5432 está ocupado, usa
[otro puerto](docs/configuracion.md#base-de-datos).

```bash
git clone https://github.com/Joako601/GastroLink.git
cd GastroLink
cp src/main/resources/application.properties.example src/main/resources/application.properties

export DB_PASSWORD=local
export JWT_SECRET=$(openssl rand -base64 32)

docker run -d --name gastrolink-db -p 127.0.0.1:5432:5432 \
  -e POSTGRES_DB=gastrolink -e POSTGRES_USER=gastrolink -e POSTGRES_PASSWORD="$DB_PASSWORD" \
  postgres:17-alpine

./gradlew bootRun
```

La app está lista cuando aparece `Started GastroLinkApplication`. No hay registro de usuarios, así
que crea el primero desde otra terminal:

```bash
docker exec gastrolink-db psql -U gastrolink \
  -c "CREATE EXTENSION IF NOT EXISTS pgcrypto" \
  -c "INSERT INTO usuarios (correo, contrasena, activo) VALUES ('admin@gastrolink.com', crypt('1234', gen_salt('bf', 10)), true)"

curl -X POST http://localhost:8080/auth/login \
  -H 'Content-Type: application/json' \
  -d '{"email":"admin@gastrolink.com","password":"1234"}'
```

Funcionó si la respuesta trae un `token`. Pégalo en **Authorize**, en
<http://localhost:8080/swagger-ui/index.html>, para probar los demás endpoints. Ese usuario es solo
para desarrollo.

## Arquitectura

Java 21, Spring Boot 4.1, Spring Data JPA, PostgreSQL y MapStruct, en capas con puertos y adaptadores.

```mermaid
flowchart LR
    cliente(["Cliente HTTP"])
    filtro["JwtFilter<br/>valida el token"]
    web["web<br/>controladores"]
    servicios["domain.service<br/>reglas"]
    puertos["domain.repository<br/>puertos"]
    persistencia["persistence<br/>adaptadores JPA"]
    bd[("PostgreSQL")]

    cliente --> filtro --> web --> servicios --> puertos
    persistencia -.->|implementa| puertos
    persistencia --> bd
```

| Paquete | Qué contiene |
|---|---|
| `web` | Controladores REST y los objetos del login |
| `domain` | Modelos, reglas de negocio e interfaces de los repositorios |
| `persistence` | Entidades JPA, consultas y conversión entre entidades y modelos |
| `security` | Filtro y firma de JWT, rutas públicas y configuración de Swagger |

El flujo de un pedido y el manejo de fallos están en [docs/architecture.md](docs/architecture.md).

## Limitaciones conocidas

- `POST /orders` acepta el `total` que manda el cliente, también sobre un pedido existente. Se corrige
  al agregar o quitar un detalle.
- Borrar un platillo o una mesa con pedidos responde 500 en lugar de 409.
- No hay roles: cualquier usuario activo puede leer, crear y borrar todo.
- Los importes usan `double`, que no representa con exactitud todos los decimales.
- Guardar un detalle y actualizar el total son operaciones separadas, sin una transacción común.

## Pruebas

```bash
./gradlew test
```

Necesita la base de datos y las variables del inicio rápido. Hoy hay una sola prueba, que comprueba
que la aplicación arranca; las reglas de negocio no tienen pruebas automáticas.

## Documentación

- [API](docs/api.md): endpoints, reglas y códigos de respuesta.
- [Arquitectura](docs/architecture.md): capas, flujo de un pedido, fallos y seguridad.
- [Configuración](docs/configuracion.md): variables, base de datos y usuarios.
- [ADR 0001](docs/adr/0001-subtotal-en-el-servidor.md): por qué el servidor calcula el subtotal.

## Autor

**Joaquin Uriona**, Backend Developer Jr. Autor de la API, desarrollada como proyecto escolar.
[GitHub](https://github.com/Joako601) · [LinkedIn](https://www.linkedin.com/in/joaquin-uriona-3b47133ab/)

## Licencia

Publicado con la [licencia MIT](LICENSE): puedes usar, modificar, distribuir y vender el código si
conservas el aviso de copyright.
