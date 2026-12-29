# Arquitectura

**Para quién es:** quien va a cambiar el código o quiere evaluar cómo está hecho.

**Alcance:** la API de este repositorio. Los endpoints están en [api.md](api.md) y las variables en
[configuracion.md](configuracion.md).

## Contexto

GastroLink recibe peticiones HTTP con JSON y guarda los datos en PostgreSQL. No llama a otros
servicios. Este repositorio no incluye un cliente.

## Componentes

| Paquete | Responsabilidad | De qué depende |
|---|---|---|
| `web.controller` | Traduce HTTP a llamadas al servicio | `domain` |
| `web.dto` | Entrada y salida del login | Nada |
| `domain` | Modelos `Dish`, `Table`, `Order`, `OrderDetail` y `User` | Nada |
| `domain.service` | Reglas de negocio | `domain.repository`, con las excepciones de abajo |
| `domain.repository` | Puertos: interfaces de acceso a datos | `domain` |
| `persistence` | Adaptadores que implementan los puertos con JPA | `domain`, `domain.repository` |
| `security` | JWT, contraseñas, rutas públicas y Swagger | `domain`, `domain.repository` |

Los servicios y controladores no usan las entidades JPA: MapStruct las convierte a los modelos en
`persistence.mapper`. El dominio está en inglés y las entidades y tablas en español, por ejemplo
`Dish` y `Platillo`.

El dominio no está aislado por completo:

- `AuthService` depende de `security.JwtUtil` y de `web.dto.LoginRequest`.
- Los servicios lanzan `ResponseStatusException`, que es de Spring Web.

Ninguna prueba ni regla del build vigila estas dependencias.

## Modelo de datos

```mermaid
erDiagram
    mesas ||--o{ pedidos : recibe
    pedidos ||--o{ detalles_pedido : contiene
    platillos ||--o{ detalles_pedido : aparece_en
    usuarios {
        int id PK
        string correo UK
        string contrasena
        boolean activo
    }
    mesas {
        int id PK
        int numero
        string estado
        int capacidad
        string ubicacion
        boolean activa
    }
    pedidos {
        int id PK
        datetime fecha_hora
        double total
        int id_mesa FK
    }
    detalles_pedido {
        int id PK
        int cantidad
        double subtotal
        int pedido_id FK
        int platillo_id FK
    }
    platillos {
        int id PK
        string nombre
        double precio
        string detalle
        boolean estado
    }
```

`usuarios` no se relaciona con los pedidos: no queda registrado quién hizo cada uno.

## Flujo principal: agregar un platillo a un pedido

```mermaid
sequenceDiagram
    actor C as Cliente
    participant F as JwtFilter
    participant W as OrderDetailController
    participant S as OrderDetailService
    participant R as Repositorios
    participant B as PostgreSQL

    C->>F: POST /order-details con token
    F->>B: busca al usuario del token
    F->>W: petición autenticada
    W->>S: save(detalle)
    S->>R: busca el pedido y el platillo
    R->>B: SELECT
    S->>S: subtotal = precio × cantidad
    S->>R: guarda el detalle
    R->>B: INSERT
    S->>R: suma los subtotales y guarda el total
    R->>B: SELECT y UPDATE
    S-->>W: detalle guardado
    W-->>C: 201 con el detalle
```

El motivo de calcular el subtotal en el servidor está en el
[ADR 0001](adr/0001-subtotal-en-el-servidor.md).

## Manejo de fallos

- **Reglas de negocio.** El servicio lanza `ResponseStatusException` con el código que recibe el
  cliente. La tabla está en [api.md](api.md#códigos-de-respuesta).
- **Borrar un registro en uso.** PostgreSQL rechaza borrar un platillo o una mesa con pedidos por la
  clave foránea. Nadie captura ese error, así que responde 500.
- **Fallo a medio guardar.** Los servicios no usan `@Transactional`. Si falla la actualización del
  total, el detalle ya quedó guardado y el total no coincide.
- **Peticiones simultáneas.** Los nombres de platillo y los números de mesa se comprueban antes de
  guardar, pero la base no tiene una restricción única: dos peticiones a la vez podrían repetirlos.
- **Mover un detalle.** Si se actualiza un detalle con otro `orderId`, solo se recalcula el pedido
  nuevo. El anterior conserva su total.

## Seguridad

- El token se firma con HMAC y contiene el correo, la fecha de emisión y la de vencimiento.
- No hay sesión en el servidor. En cada petición se vuelve a leer al usuario, así que desactivarlo
  invalida sus tokens. No hay otra forma de revocarlos.
- Las contraseñas se comparan con un hash BCrypt.
- Son públicas `/auth/login`, `/error`, `/swagger-ui/**` y `/v3/**`.
- No hay roles, límite de intentos de login ni configuración de CORS.

## Decisiones

- [0001: calcular el subtotal en el servidor](adr/0001-subtotal-en-el-servidor.md)
