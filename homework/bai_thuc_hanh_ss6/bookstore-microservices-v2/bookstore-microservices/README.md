# Bookstore Management Microservices

Hệ thống Quản lý Cửa hàng Sách sử dụng Spring Boot, Spring Cloud Gateway, PostgreSQL và Docker Compose.

## Kiến trúc hệ thống
- **api-gateway** (Port `8080`): Spring Cloud Gateway định tuyến `/api/books/**` và `/api/inventory/**`.
- **book-service** (Port `8081`): Quản lý thông tin sách (`id`, `title`, `author`, `price`).
- **inventory-service** (Port `8082`): Quản lý tồn kho sách (`id`, `bookId`, `quantity`).
- **postgres-db** (Port `5432`): Cơ sở dữ liệu PostgreSQL 15 (`bookstore_db`).

## Hướng dẫn khởi chạy
```bash
docker compose up -d --build
```

## Kiểm thử API qua Gateway
```bash
curl http://localhost:8080/api/books
curl http://localhost:8080/api/inventory
```
