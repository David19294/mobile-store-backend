# API Tienda de Móviles

Backend REST para consultar un catálogo de teléfonos móviles y crear checkouts. Está desarrollado con Java, Spring Boot, MongoDB y una arquitectura basada en puertos y adaptadores.

## Tecnologías

- Java 25
- Spring Boot 4.1.1
- Spring MVC
- Spring Data MongoDB
- OpenAPI 3 y OpenAPI Generator
- Maven
- Docker Compose
- JUnit 5 y Mockito

## Arquitectura

```text
HTTP / OpenAPI
      ↓
Controllers
      ↓
Application Services
      ↓
Input / Output Ports
      ↓
Persistence Adapters
      ↓
MongoDB
```

Las clases generadas por OpenAPI se crean en `target/generated-sources` durante la compilación. Esa carpeta no debe editarse ni subirse al repositorio.

## Requisitos

- JDK 25
- Docker Desktop con Docker Compose

## Ejecución con Docker

1. Copia `.env.example` a `.env`.
2. Cambia `API_KEY` por una clave propia.
3. Inicia MongoDB, carga los productos y levanta la API:

```bash
docker compose --env-file .env -f docker/docker-compose-full.yml up --build
```

La API estará disponible en `http://localhost:8080`.

Para detener los servicios:

```bash
docker compose --env-file .env -f docker/docker-compose-full.yml down
```

Para eliminar también los datos persistidos de MongoDB:

```bash
docker compose --env-file .env -f docker/docker-compose-full.yml down -v
```

## Ejecución local

Inicia MongoDB y carga los datos de ejemplo con Docker:

```bash
docker compose -f docker/docker-compose.yml up -d mongodb mongo-seed
```

Define la API key y ejecuta la aplicación:

```bash
set API_KEY=change-me-in-development
./mvnw spring-boot:run
```

En PowerShell:

```powershell
$env:API_KEY = "change-me-in-development"
./mvnw spring-boot:run
```

## API

Las peticiones normales requieren la cabecera:

```http
x-api-key: change-me-in-development
```

### Obtener productos

```http
GET /products?search=google%20pixel&limit=10&offset=0
```

Parámetros:

- `search`: búsqueda por marca o nombre.
- `limit`: entre 1 y 500; por defecto 10.
- `offset`: desplazamiento; por defecto 0.

### Obtener un producto

```http
GET /products/{id}
```

Devuelve `404 Not Found` si el producto no existe.

### Crear checkout

```http
POST /checkout
Content-Type: application/json
```

```json
{
  "items": [
    {
      "id": "apple-iphone-13",
      "colorName": "Negro",
      "storageCapacity": "128 GB"
    }
  ]
}
```

Devuelve `201 Created` con un `checkoutId`.

## Tests

Las pruebas unitarias no requieren MongoDB. Las pruebas de integración sí necesitan MongoDB disponible.

```bash
./mvnw test
```

Para ejecutar toda la verificación del proyecto:

```bash
./mvnw verify
```

El workflow de GitHub Actions inicia MongoDB, carga los productos de prueba y ejecuta `verify` automáticamente.

## Configuración

| Variable | Descripción | Valor por defecto |
|---|---|---|
| `API_KEY` | Clave requerida por el filtro HTTP | Ninguno; la API rechaza peticiones sin clave |
| `CORS_ALLOWED_ORIGIN` | Origen permitido por CORS | `http://localhost:5173` |
| `SPRING_MONGODB_URI` | URI de conexión a MongoDB | `mongodb://localhost:27017/tienda_moviles` |

## Seguridad

La API utiliza una API key compartida mediante la cabecera `x-api-key`. No implementa usuarios, roles, JWT, OAuth2 ni pagos.

La clave de ejemplo es exclusivamente para desarrollo. En producción debe proporcionarse mediante un gestor de secretos o una variable segura del entorno.

## Estado actual

El checkout valida que el producto, color y almacenamiento existan en el catálogo, y guarda la selección. No calcula todavía el precio final, no valida stock y no procesa pagos.
