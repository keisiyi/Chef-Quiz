# Spring Security Chef

Ejemplo sencillo de Spring Security con restricciones por rol.

## Reglas

- `ADMIN` puede ver todas las cocinas y crear, actualizar o eliminar.
- `CHEF` solo puede ver su perfil y la cocina que tiene asignada.
- Un chef no puede consultar la cocina de otro chef.

## Usuarios de prueba

- `admin` / `admin123`
- `chef.maria` / `chef123`
- `chef.juan` / `chef123`

## Endpoints

### Publicos

- `GET /api/public/health`

### Admin

- `GET /api/admin/kitchens`
- `POST /api/admin/kitchens`
- `PUT /api/admin/kitchens/{id}`
- `DELETE /api/admin/kitchens/{id}`

### Chef

- `GET /api/chef/me`
- `GET /api/chef/kitchen`
- `GET /api/chef/kitchen/{id}`

## Ejemplo de restriccion

Si `chef.maria` intenta consultar `GET /api/chef/kitchen/2`, la API responde `403` porque esa cocina pertenece a `chef.juan`.

## Ejecutar

```bash
mvn spring-boot:run
```
