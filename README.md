# CommerceFlow — Retail Order & Inventory Management Service

A portfolio-grade Java backend that demonstrates the core skills requested in junior Java/backend roles: Java, Spring Boot, Spring MVC/Servlet stack, Hibernate/JPA, REST APIs, Maven, JUnit/Mockito, SQL, Git, CI/CD, Docker, Kubernetes, distributed-system readiness and Agile delivery.

## Business problem
Retail systems must keep inventory and orders consistent. CommerceFlow prevents overselling by validating and decrementing stock inside a transactional order workflow while exposing simple APIs for customers and associates.

## Tech stack
- Java 21
- Spring Boot + Spring MVC
- Spring Data JPA / Hibernate
- H2 for zero-setup local development
- MySQL for container/production profile
- Maven
- JUnit 5 + Mockito
- Docker + Docker Compose
- Kubernetes manifests
- GitHub Actions CI/CD
- Spring Boot Actuator health checks

> Spring MVC is built on the Jakarta Servlet stack, so the project demonstrates modern servlet-based Java web development without legacy JSP pages.

## Architecture
Client/Postman → REST Controllers → Services → Repositories → Hibernate/JPA → H2/MySQL

## Quick start
Requirements: Java 21. Use Maven 3.9+ or Docker Desktop. On macOS, Maven can be installed with `brew install maven`.

```bash
mvn spring-boot:run
```

Then open:
- API: `http://localhost:8080/api/products`
- Health: `http://localhost:8080/actuator/health`
- H2 console: `http://localhost:8080/h2-console`

H2 JDBC URL: `jdbc:h2:mem:commerceflow`

## One-command local helper
```bash
./scripts/run-local.sh
```

## Run tests
```bash
./scripts/test.sh
```

## Run with Docker + MySQL
```bash
docker compose up --build
```

The API will be available at `http://localhost:8080`.

## Sample API calls
List seeded products:
```bash
curl http://localhost:8080/api/products
```

Create a customer:
```bash
curl -X POST http://localhost:8080/api/customers \
  -H 'Content-Type: application/json' \
  -d '{"name":"Darshil Shah","email":"darshil@example.com"}'
```

Create an order using the seeded demo customer and products:
```bash
curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{"customerId":1,"items":[{"productId":1,"quantity":1},{"productId":2,"quantity":2}]}'
```

If stock is insufficient the API returns HTTP 400 instead of creating an invalid order.

## Main endpoints
- `GET /api/products`
- `GET /api/products/{id}`
- `POST /api/products`
- `GET /api/customers`
- `POST /api/customers`
- `GET /api/inventory/{productId}`
- `PUT /api/inventory/{productId}`
- `POST /api/orders`
- `GET /api/orders/{id}`
- `GET /api/orders/customer/{customerId}`
- `PUT /api/orders/{id}/status`
- `GET /actuator/health`

## CI/CD
`.github/workflows/ci.yml` builds and tests every push/PR to `main`. `docker-publish.yml` publishes an image to GitHub Container Registry when you push a version tag such as `v1.0.0` or run the workflow manually.

## Kubernetes
Update the image name in `k8s/deployment.yaml`, create a secret using `k8s/secret.example.yaml`, then apply:
```bash
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
```

## GitHub deployment
```bash
git init
git add .
git commit -m "Build CommerceFlow retail order and inventory service"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/commerceflow.git
git push -u origin main
```

## Interview explanation
“CommerceFlow is a Java/Spring Boot backend for a retail order and inventory workflow. I built it to prevent overselling and keep order and inventory data consistent. Spring MVC exposes REST APIs, Hibernate/JPA persists data, transactional service logic validates and decrements stock, JUnit and Mockito cover key behavior, Maven manages builds, Docker packages the service, GitHub Actions runs CI, and Kubernetes manifests demonstrate cloud/container deployment.”

## Resume-ready project title
**CommerceFlow — Retail Order & Inventory Management Service**
