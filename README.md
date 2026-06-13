# ShopSphere Microservices Platform

This is a corrected local-first ShopSphere codebase that builds and runs with Docker Compose.

## Included

- Spring Boot microservices: API Gateway, User, Product, Order, Payment, Notification, Cart
- PostgreSQL, Kafka, Redis
- React + Vite frontend served with Nginx
- Local auth disabled so you can run the platform without Cognito first
- Kafka order flow enabled: order-service -> payment-service -> notification-service

## Run locally

```bash
docker compose up --build
```

Frontend: http://localhost:5173

Gateway: http://localhost:8080

## Seed sample products

```bash
curl -X POST http://localhost:8080/api/products -H "Content-Type: application/json" -d '{"name":"iPhone 15","description":"Latest Apple smartphone","price":79999,"stockQuantity":50,"category":"Electronics","brand":"Apple"}'
curl -X POST http://localhost:8080/api/products -H "Content-Type: application/json" -d '{"name":"Samsung Galaxy S24","description":"Flagship Android phone","price":69999,"stockQuantity":40,"category":"Electronics","brand":"Samsung"}'
curl -X POST http://localhost:8080/api/products -H "Content-Type: application/json" -d '{"name":"Sony WH-1000XM5","description":"Noise cancelling headphones","price":24999,"stockQuantity":25,"category":"Audio","brand":"Sony"}'
```

## Smoke test

1. Open the frontend.
2. Add a product to cart.
3. Go to checkout and place an order.
4. Open orders page.
5. Check payment-service and notification-service logs to verify Kafka processing.

## Notes

- `AUTH_ENABLED=false` is set in docker-compose so local development works without Cognito.
- Replace this with Cognito when moving to AWS.
