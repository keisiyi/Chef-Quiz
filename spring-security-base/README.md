# Spring Security Base

Carpeta base con un proyecto Spring Boot y Spring Security.

## Incluye

- Autenticacion HTTP Basic
- Usuarios en memoria
- Control de acceso por roles

## Usuarios de ejemplo

- `admin` / `admin123`
- `user` / `user123`

## Endpoints

- `GET /public` acceso libre
- `GET /user` acceso para `USER` o `ADMIN`
- `GET /admin` acceso solo para `ADMIN`

## Ejecutar

```bash
mvn spring-boot:run
```
