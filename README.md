# MS-School - Academic Report MVP

Microservicio desarrollado en Spring Boot para la gestión de reportes académicos y mensajes escolares para padres.

## 🏗️ Arquitectura

El proyecto sigue los principios de **Clean Architecture** con las siguientes capas:

- **Domain**: Entidades del negocio (User, Student, Report, Subject, Message)
- **Application**: Casos de uso, servicios y puertos (in/out)
- **Infrastructure**: Adaptadores, controladores y configuración
- **Web**: Controladores REST y configuración de seguridad

## 🚀 Tecnologías Utilizadas

- **Spring Boot 3.2.0**: Framework principal
- **Spring Security**: Autenticación y autorización con JWT
- **Spring Data JPA**: Persistencia de datos
- **H2 Database**: Base de datos embebida para desarrollo
- **MapStruct**: Mapeo de entidades a DTOs
- **Lombok**: Reducción de código boilerplate
- **JUnit 5 + Mockito**: Pruebas unitarias
- **JaCoCo**: Cobertura de código
- **Swagger/OpenAPI**: Documentación de API
- **Gradle**: Gestión de dependencias

## 📋 Requisitos

- Java 17 o superior
- Gradle 8.5 o superior

## 🛠️ Instalación y Configuración

### 1. Clonar el repositorio
```bash
git clone <repository-url>
cd ms-school
```

### 2. Configurar variables de entorno
El proyecto incluye configuraciones por defecto, pero puedes personalizar:

```yaml
# application.yml
jwt:
  secret: your-secret-key-here-make-it-very-long-and-secure-for-production
  expiration: 86400000 # 24 horas
```

### 3. Ejecutar la aplicación
```bash
./gradlew bootRun
```

La aplicación estará disponible en: `http://localhost:8080/api/v1`

## 📚 API Endpoints

### Autenticación
- `POST /auth/login` - Iniciar sesión

### Perfil
- `GET /profile` - Obtener perfil del usuario autenticado

### Estudiantes
- `GET /students` - Obtener lista de estudiantes (hijos)

### Reportes Académicos
- `GET /students/{id}/report` - Obtener reporte actual del estudiante
- `GET /students/{id}/history` - Obtener historial académico del estudiante

### Mensajes
- `GET /messages` - Obtener mensajes del usuario autenticado

## 🔐 Autenticación

La API utiliza JWT (JSON Web Tokens) para la autenticación:

1. Realizar POST a `/auth/login` con email y password
2. Obtener el token JWT en la respuesta
3. Incluir el token en el header `Authorization: Bearer <token>` para las siguientes peticiones

### Ejemplo de Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "carlos.gomez@school.edu",
    "password": "password"
  }'
```

## 🗄️ Base de Datos

### Configuración
- **Desarrollo**: H2 Database (memoria)
- **Producción**: Configurar base de datos externa (PostgreSQL, MySQL, etc.)

### Datos de Prueba
El proyecto incluye datos de prueba que se cargan automáticamente:

**Usuarios de prueba:**
- `carlos.gomez@school.edu` / `password` (Parent)
- `maria.rodriguez@school.edu` / `password` (Parent)
- `admin@school.edu` / `password` (Admin)

## 🧪 Pruebas

### Ejecutar todas las pruebas
```bash
./gradlew test
```

### Ejecutar pruebas con cobertura
```bash
./gradlew test jacocoTestReport
```

### Verificar cobertura mínima
```bash
./gradlew jacocoTestCoverageVerification
```

## 📊 Cobertura de Código

El proyecto está configurado con JaCoCo para medir la cobertura de código:

- **Cobertura mínima requerida**: 80%
- **Reportes generados**: HTML y XML
- **Ubicación de reportes**: `build/reports/jacoco/test/html/index.html`

## 📖 Documentación API

### Swagger UI
Acceder a la documentación interactiva:
```
http://localhost:8080/api/v1/swagger-ui.html
```

### OpenAPI JSON
Especificación OpenAPI:
```
http://localhost:8080/api/v1/api-docs
```

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/schoolapp/
│   │   ├── domain/
│   │   │   └── model/           # Entidades del dominio
│   │   ├── application/
│   │   │   ├── dto/             # DTOs de respuesta
│   │   │   ├── mapper/          # Mappers con MapStruct
│   │   │   ├── port/
│   │   │   │   ├── in/          # Puertos de entrada (casos de uso)
│   │   │   │   └── out/         # Puertos de salida (repositorios)
│   │   │   └── service/         # Servicios (implementación de casos de uso)
│   │   └── infrastructure/
│   │       ├── persistence/
│   │       │   ├── adapter/     # Adaptadores de persistencia
│   │       │   └── repository/  # Repositorios JPA
│   │       ├── security/        # Configuración de seguridad
│   │       └── web/
│   │           ├── controller/   # Controladores REST
│   │           ├── config/       # Configuración web
│   │           └── exception/    # Manejo de excepciones
│   └── resources/
│       ├── application.yml       # Configuración principal
│       ├── application-test.yml  # Configuración de pruebas
│       └── data.sql             # Datos de prueba
└── test/
    └── java/com/schoolapp/
        ├── application/service/  # Pruebas de servicios
        └── infrastructure/web/controller/  # Pruebas de controladores
```

## 🔧 Configuración de Desarrollo

### H2 Console
Acceder a la consola de H2 para inspeccionar la base de datos:
```
http://localhost:8080/api/v1/h2-console
```

**Configuración de conexión:**
- JDBC URL: `jdbc:h2:mem:schoolapp`
- Username: `sa`
- Password: `password`

### Logs
Los logs están configurados para mostrar:
- SQL queries (desarrollo)
- Autenticación
- Operaciones de negocio

## 🚀 Despliegue

### JAR Executable
```bash
./gradlew build
java -jar build/libs/ms-school-1.0.0.jar
```

### Docker (opcional)
```dockerfile
FROM openjdk:17-jre-slim
COPY build/libs/ms-school-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📝 Notas de Desarrollo

### Convenciones de Código
- **Naming**: camelCase para métodos y variables
- **Documentación**: JavaDoc en clases públicas
- **Logging**: SLF4J con Lombok @Slf4j
- **Validación**: Bean Validation en DTOs

### Seguridad
- JWT tokens con expiración configurable
- CORS configurado para desarrollo
- Contraseñas encriptadas con BCrypt
- Validación de entrada en todos los endpoints

### Escalabilidad
- Arquitectura modular preparada para microservicios
- Separación clara de responsabilidades
- Configuración externalizada
- Logging estructurado

## 🤝 Contribución

1. Fork el proyecto
2. Crear una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 📞 Soporte

Para soporte técnico o preguntas sobre el proyecto, contactar al equipo de desarrollo. 