# 🛒 E-Commerce API REST

API RESTful desarrollada con **Java 17** y **Spring Boot** para la gestión de un E-commerce básico con 4 entidades relacionales: **Categoría, Producto, Cliente y Pedido**.

## 🛠️ Tecnologías Utilizadas
*   **Java 17**
*   **Spring Boot 3** (Spring Web, Spring Data JPA, Validation)
*   **MySQL** (Base de datos relacional)
*   **Hibernate / JPA** (ORM para persistencia)
*   **Lombok** (Reducción de código boilerplate)
*   **Maven** (Gestor de dependencias)

## 🏗️ Arquitectura
El proyecto sigue una arquitectura en capas para garantizar bajo acoplamiento y alta cohesión:
*   **Controller:** Recibe las peticiones HTTP y devuelve respuestas con `ResponseEntity`.
*   **Service:** Contiene la lógica de negocio y transacciones.
*   **Repository:** Interfaces que heredan de `JpaRepository` para el acceso a datos.
*   **DTOs & Mappers:** Separación de datos internos (Entidades) de los datos externos (DTOs) para proteger información sensible.
*   **GlobalExceptionHandler:** Manejo centralizado de errores con `@ControllerAdvice` (404, 400, 409, 500).

## 🔗 Endpoints Principales

### Categorías
| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| GET | `/api/v1/categorias` | Lista todas las categorías |
| GET | `/api/v1/categorias/{id}` | Busca una categoría por ID |
| POST | `/api/v1/categorias` | Crea una nueva categoría |
| DELETE | `/api/v1/categorias/{id}` | Elimina una categoría (con validación de integridad) |

### Productos
| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| GET | `/api/v1/productos` | Lista todos los productos |
| GET | `/api/v1/productos/{id}` | Busca un producto por ID |
| POST | `/api/v1/productos` | Crea un producto (asociado a una categoría) |
| DELETE | `/api/v1/productos/{id}` | Elimina un producto |

### Clientes
| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| GET | `/api/v1/clientes` | Lista todos los clientes |
| GET | `/api/v1/clientes/{id}` | Busca un cliente por ID |
| POST | `/api/v1/clientes` | Crea un cliente |
| DELETE | `/api/v1/clientes/{id}` | Elimina un cliente (con validación de integridad) |

### Pedidos
| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| GET | `/api/v1/pedidos` | Lista todos los pedidos |
| GET | `/api/v1/pedidos/{id}` | Busca un pedido por ID |
| POST | `/api/v1/pedidos` | Crea un pedido (asociado a un cliente) |
| DELETE | `/api/v1/pedidos/{id}` | Elimina un pedido |

## 🚀 Cómo ejecutar el proyecto
1.  Clona el repositorio: `git clone https://github.com/ErickSanz1/ecommerce-spring-boot-api.git`
2.  Crea una base de datos en MySQL llamada `ecommerce`.
3.  Configura tus credenciales de MySQL en el archivo `src/main/resources/application.properties`.
4.  Ejecuta la aplicación con Maven: `mvn spring-boot:run`
5.  Prueba los endpoints usando Postman.

## 🧪 Ejemplos de Peticiones (JSON)

**Crear Categoría:**
```json
POST /api/v1/categorias
{
    "nombre": "Tecnología",
    "descripcion": "Laptops y celulares"
}