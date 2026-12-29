# Configuración

Cómo preparar el entorno para desarrollo. Los comandos básicos están en el
[inicio rápido](../README.md#inicio-rápido).

## Archivo de propiedades

`src/main/resources/application.properties.example` es la plantilla. Su copia,
`application.properties`, está en `.gitignore` y lee estas variables de entorno:

| Variable | Obligatoria | Valor por defecto | Uso |
|---|---|---|---|
| `DB_URL` | No | `jdbc:postgresql://localhost:5432/gastrolink` | Dirección de la base |
| `DB_USER` | No | `gastrolink` | Usuario de la base |
| `DB_PASSWORD` | Sí | | Contraseña de la base |
| `JWT_SECRET` | Sí | | Clave en Base64 de al menos 256 bits |
| `JWT_EXPIRATION_MS` | No | `3600000` (1 hora) | Duración del token en milisegundos |

Para usar otro puerto HTTP, define `SERVER_PORT`, que Spring Boot reconoce por sí solo.

Genera la clave con `openssl rand -base64 32`. Si cambia, los tokens emitidos dejan de ser válidos.

## Base de datos

No hay scripts SQL ni migraciones. La plantilla usa `spring.jpa.hibernate.ddl-auto=update`, con el que
Hibernate crea las tablas al arrancar. Sirve para desarrollo: no elimina columnas ni guarda un
historial de cambios.

Si el puerto 5432 está ocupado, usa `-p 127.0.0.1:5433:5432` en `docker run` y define la dirección
antes de arrancar la aplicación:

```bash
export DB_URL=jdbc:postgresql://localhost:5433/gastrolink
```

Para borrar la base del inicio rápido y todos sus datos:

```bash
docker rm -f -v gastrolink-db
```

## Usuarios

La API no tiene un endpoint para crear usuarios. Se insertan en la tabla `usuarios` con la contraseña
en BCrypt, como muestra el inicio rápido con la extensión `pgcrypto` de PostgreSQL.

Para impedir el acceso de un usuario, pon `activo` en `false`: deja de poder iniciar sesión y sus
tokens dejan de funcionar.
