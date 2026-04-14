# Chef Quiz API

Repositorio base para una API con autenticacion por roles, gestion de chefs y cocinas.

## Modelo

- `User`: `id`, `username`, `password`, `role`
- `Chef`: `id`, `user`, `name`, `specialization`, `age`
- `Kitchen`: `id`, `restaurant`, `chef`, `capacity`

## Reglas de acceso

- El usuario con rol `CHEF` puede consultar:
  - `GET /api/chef/kitchens`
  - `GET /api/chef/me`
  - `GET /api/chef/my-kitchens`
- El usuario con rol `ADMIN` puede crear, actualizar, listar y eliminar usuarios, chefs y cocinas desde `/api/admin/**`

## Credenciales iniciales

- `admin` / `admin123`
- `chef.maria` / `chef123`

## Endpoints

### Admin

- `GET /api/admin/users`
- `POST /api/admin/users`
- `PUT /api/admin/users/{id}`
- `DELETE /api/admin/users/{id}`
- `GET /api/admin/chefs`
- `GET /api/admin/chefs/{id}`
- `POST /api/admin/chefs`
- `PUT /api/admin/chefs/{id}`
- `DELETE /api/admin/chefs/{id}`
- `GET /api/admin/kitchens`
- `GET /api/admin/kitchens/{id}`
- `POST /api/admin/kitchens`
- `PUT /api/admin/kitchens/{id}`
- `DELETE /api/admin/kitchens/{id}`

### Chef

- `GET /api/chef/me`
- `GET /api/chef/kitchens`
- `GET /api/chef/my-kitchens`

## Payloads de ejemplo

### Crear un usuario chef

```json
{
  "username": "chef.andres",
  "password": "segura123",
  "role": "CHEF"
}
```

### Crear un chef

```json
{
  "userId": 2,
  "name": "Andres Ruiz",
  "specialization": "Parrilla",
  "age": 28
}
```

### Crear una cocina

```json
{
  "restaurant": "Brasa Norte",
  "chefId": 1,
  "capacity": 60
}
```

## Ramas sugeridas

- `main`
- `develop`
- `feature/security`
- `feature/admin-chef-api`

## Nota

No pude ejecutar Maven en este entorno porque la maquina no tiene `java` ni `mvn` instalados. El proyecto queda listo para abrir en un IDE Java y ejecutar con `mvn spring-boot:run` una vez se instalen esas herramientas.
