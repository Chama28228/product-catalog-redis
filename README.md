# Product Catalog API 🛒

A Spring Boot REST API for managing a product catalog with **Redis caching** for high-performance data retrieval.

---

## Tech Stack

| Layer | Technology |
|---|---|
| Backend | Java 17 + Spring Boot |
| Database | PostgreSQL |
| Cache | Redis |
| ORM | Spring Data JPA |

---

## Features

- ✅ Full CRUD for products
- ✅ Filter by category
- ✅ Search by name
- ✅ Filter by price range
- ✅ Redis caching with 10 minute TTL
- ✅ Cache auto-invalidation on write/delete

---

## Getting Started

### Prerequisites

- Java 17+
- PostgreSQL
- Redis

### 1. Start Redis

```bash
# WSL (Windows)
sudo service redis-server start
redis-cli ping  # should return PONG
```

### 2. Configure Database

Create a PostgreSQL database:

```sql
CREATE DATABASE productdb;
```

Create `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/productdb
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

spring.data.redis.host=localhost
spring.data.redis.port=6379

spring.cache.type=redis
spring.cache.redis.time-to-live=600000
```

### 3. Run the App

```bash
./mvnw spring-boot:run
```

App starts on `http://localhost:8080`

---

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| GET | `/api/products/category/{category}` | Filter by category |
| GET | `/api/products/search?name=x` | Search by name |
| GET | `/api/products/price?min=x&max=y` | Filter by price range |
| POST | `/api/products` | Add new product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

---

## Cache Behaviour

| Operation | Annotation | Effect |
|---|---|---|
| GET requests | `@Cacheable` | Returns from Redis on 2nd call |
| POST / DELETE | `@CacheEvict` | Clears all product cache |
| PUT | `@CachePut` | Updates specific cache entry |

---

## Sample Request

```json
POST /api/products
Content-Type: application/json

{
  "name": "iPhone 15",
  "description": "Latest Apple smartphone",
  "category": "Electronics",
  "price": 999.99,
  "stock": 50
}
```

---

## Project Structure

```
src/main/java/com/company/productcatalog/
├── config/
├── model/
├── repository/
├── service/
└── controller/
```
