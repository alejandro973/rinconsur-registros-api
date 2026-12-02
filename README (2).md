# Rincón Sur — Microservicio de Registros

Microservicio REST desarrollado con **Java y Spring Boot** para administrar registros de acceso de Rincón Sur. El servicio expone operaciones CRUD y persiste la información en una base de datos Oracle mediante JPA.

## 🛠️ Tecnologías utilizadas

- **Java 21**
- **Spring Boot**
- **Spring Web MVC** para la API REST
- **Spring Data JPA** para persistencia
- **Hibernate** como proveedor ORM
- **Oracle Database**
- **Oracle JDBC** y Oracle Wallet para la conexión
- **Maven** para administración y construcción del proyecto
- **JUnit / Spring Boot Test** para pruebas

## ✨ Funcionalidades

- Crear registros de acceso.
- Consultar todos los registros.
- Consultar un registro por su identificador.
- Actualizar un registro existente.
- Eliminar un registro.
- Validar que la cantidad de personas sea mayor que cero.
- Limpiar espacios al inicio y al final de las observaciones.
- Retornar códigos HTTP según el resultado de cada operación.

## 🏗️ Estructura del proyecto

El proyecto Spring Boot se encuentra en la carpeta `acceso-microservice/`.

```text
acceso-microservice/
├── src/
│   ├── main/
│   │   ├── java/AccesoMicroservice/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── AccesoMicroserviceApplication.java
│   │   └── resources/
│   │       └── application.yaml
│   └── test/
├── pom.xml
├── mvnw
└── mvnw.cmd
```

| Componente | Responsabilidad |
|---|---|
| `controller/` | Recibe las solicitudes HTTP y devuelve las respuestas. |
| `model/` | Define la entidad `AccesoRegistro` que se persiste en Oracle. |
| `repository/` | Accede a los datos mediante Spring Data JPA. |
| `service/` | Contiene la lógica de negocio y las validaciones. |
| `application.yaml` | Configura el puerto y la conexión a la base de datos. |

## 🌐 API REST

La API utiliza el prefijo:

```text
/api/registros
```

| Método | Endpoint | Descripción |
|---|---|---|
| `GET` | `/api/registros` | Lista todos los registros. |
| `GET` | `/api/registros/{id}` | Obtiene un registro por ID. |
| `POST` | `/api/registros` | Crea un registro. |
| `PUT` | `/api/registros/{id}` | Actualiza un registro. |
| `DELETE` | `/api/registros/{id}` | Elimina un registro. |

### Ejemplo de JSON

```json
{
  "nombreAcceso": "Entrada principal",
  "tipoFlujo": "Ingreso",
  "movimiento": "Normal",
  "rangoEtario": "Adultos",
  "cantidadPersonas": 10,
  "observaciones": "Registro de prueba"
}
```

### Respuestas HTTP principales

- `200 OK`: consulta o actualización exitosa.
- `201 Created`: registro creado.
- `204 No Content`: registro eliminado.
- `400 Bad Request`: datos inválidos.
- `404 Not Found`: registro no encontrado.

## ⚙️ Requisitos

- JDK 21.
- Maven Wrapper incluido en el repositorio.
- Acceso a una base de datos Oracle.
- Oracle Wallet configurado para la conexión, cuando corresponda.

## 🔐 Configuración de la base de datos

La configuración se realiza mediante variables de entorno. **No colocar credenciales reales en el código fuente ni en archivos versionados.**

Variables utilizadas por `application.yaml`:

| Variable | Descripción |
|---|---|
| `DB_URL` | URL o alias de conexión JDBC de Oracle. |
| `DB_USERNAME` | Usuario de la base de datos. |
| `DB_PASSWORD` | Contraseña de la base de datos. |
| `DB_WALLET_PATH` | Ruta local a la carpeta Oracle Wallet. |

Si no se define `DB_URL`, la aplicación utiliza el alias configurado como valor predeterminado en `application.yaml`.

### Configurar variables en Windows PowerShell

Establecer las variables en la terminal antes de ejecutar el servicio:

```powershell
$env:DB_USERNAME="TU_USUARIO"
$env:DB_PASSWORD="TU_PASSWORD"
$env:DB_URL="jdbc:oracle:thin:@TU_ALIAS"
$env:DB_WALLET_PATH="RUTA_A_TU_WALLET"
```

Reemplazar los valores de ejemplo por la configuración propia. No copiar credenciales desde archivos públicos.

## 🚀 Ejecutar el microservicio

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/alejandro973/rinconsur-registros-api.git
   ```

2. Abrir una terminal en la carpeta `acceso-microservice`:

   ```powershell
   cd acceso-microservice
   ```

3. Configurar las variables de entorno de Oracle.
4. Confirmar que la carpeta Oracle Wallet esté disponible localmente y que la ruta sea correcta.
5. Ejecutar el microservicio:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

El servicio utiliza el puerto **8080**, según la configuración actual.

## 🧪 Ejecutar pruebas

Desde la carpeta `acceso-microservice`:

```powershell
.\mvnw.cmd test
```

## 🗄️ Persistencia

La entidad `AccesoRegistro` se almacena en la tabla `registros_remotos`.

La configuración actual de JPA utiliza `ddl-auto: update`, por lo que Hibernate puede actualizar el esquema de acuerdo con las entidades. Para ambientes productivos, se recomienda administrar los cambios de esquema de forma controlada.

## 🔒 Seguridad y configuración sensible

- No publicar archivos Oracle Wallet.
- No incluir contraseñas de Oracle ni secretos JWT en el repositorio.
- Mantener un `.env.example` con valores ficticios o vacíos.
- Utilizar variables de entorno o un gestor de secretos para la configuración real.
- Configurar HTTPS y las políticas de acceso adecuadas en producción.

## 📄 Repositorio

**Código fuente:** [rinconsur-registros-api](https://github.com/alejandro973/rinconsur-registros-api)
