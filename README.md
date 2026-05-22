# Bibliotech - Proyecto Semestral Full Stack I

Sistema de gestion bibliotecaria basado en microservicios con Spring Boot, Eureka, Config Server, API Gateway, MySQL y Flyway.

## Arquitectura

Punto de entrada unico:

```text
http://localhost:62000
```

Servicios de infraestructura:

```text
eureka-service   -> http://localhost:56231
config-server    -> http://localhost:57184
api-gateway      -> http://localhost:62000
```

Microservicios de negocio con `server.port=0`:

```text
clientes-service
autor-service
libros-service
prestamos-service
multas-service
reserva-service
sucursal-service
empleado-service
```

## Base de Datos y Flyway

Cada microservicio usa MySQL y tiene su propia base de datos. Las URLs usan `createDatabaseIfNotExist=true`, por lo que MySQL crea la base automaticamente al iniciar el servicio. Flyway crea las tablas y carga 15 registros iniciales por base.

```text
bd_clientes_bibliotech
bd_autores_bibliotech
bd_libros_bibliotech
bd_prestamos_bibliotech
bd_multas_bibliotech
bd_reservas_bibliotech
bd_sucursales_bibliotech
bd_empleados_bibliotech
```

Importante: si ya habias ejecutado migraciones anteriores, elimina esas bases desde phpMyAdmin antes de probar esta version. Flyway guarda historial y puede rechazar cambios si una migracion vieja ya fue aplicada.

## Orden de Ejecucion

1. Levantar MySQL/XAMPP.
2. Levantar `eureka-service`.
3. Levantar `config-server`.
4. Levantar los microservicios de negocio.
5. Levantar `api-gateway`.

## Endpoints GET

Todos se consumen por el Gateway:

```text
GET http://localhost:62000/api/v1/autores
GET http://localhost:62000/api/v1/clientes
GET http://localhost:62000/api/v1/libros
GET http://localhost:62000/api/v1/prestamos
GET http://localhost:62000/api/v1/multas
GET http://localhost:62000/api/v1/reservas
GET http://localhost:62000/api/v1/sucursales
GET http://localhost:62000/api/v1/empleados
```

## Prueba Rapida

1. Abre Eureka:

```text
http://localhost:56231
```

2. Verifica que aparezcan los servicios registrados.

3. Prueba:

```text
GET http://localhost:62000/api/v1/autores
GET http://localhost:62000/api/v1/clientes
GET http://localhost:62000/api/v1/libros
```

Cada tabla deberia traer 15 registros cargados por Flyway.
