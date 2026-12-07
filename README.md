En caso de no funcionar el POST para agregar una deuda, utilizar en la terminar de Android Studio:

& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" reverse tcp:8080 tcp:8080

---

## Documentación de la API (Swagger / OpenAPI)

Con el microservicio en ejecución (`./mvnw spring-boot:run` o desde el IDE):

* Swagger UI: http://localhost:8080/swagger-ui.html
* Especificación OpenAPI (JSON): http://localhost:8080/v3/api-docs
* Consola de la base H2: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:pagoflexdb`, usuario `sa`, sin contraseña)

| Método | Ruta | Descripción | Rol que lo usa |
|---|---|---|---|
| GET | `/api/compromisos` | Listar todos | Agente / Ejecutivo |
| GET | `/api/compromisos/usuario/{rut}` | Listar por RUT | Usuario Final |
| POST | `/api/compromisos` | Crear (estado por defecto PENDIENTE) | Ejecutivo |
| PUT | `/api/compromisos/{id}/pagar` | Marcar como PAGADO | Usuario Final |
| PUT | `/api/compromisos/{id}` | Actualizar datos | Ejecutivo |
| DELETE | `/api/compromisos/{id}` | Eliminar | Agente / Ejecutivo |

Librería: `springdoc-openapi-starter-webmvc-ui` 3.2.1 (compatible con Spring Boot 4.2).
