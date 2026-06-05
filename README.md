# Spring Cloud Microservices Architecture

A microservices-based application built with **Spring Boot** and **Spring Cloud**, demonstrating service discovery, centralized configuration, API gateway routing, inter-service communication with fault tolerance, and JWT-based authentication.

---

## Architecture Overview

```
Client
  │
  ▼
┌─────────────────────┐
│   API Gateway        │  :8090
│ (Spring Cloud GW)   │
└──────┬──────┬───────┘
       │      │      └────────────────────┐
       ▼      ▼                           ▼
┌──────────┐ ┌──────────────┐   ┌────────────────┐
│ Medianos │ │ Photos       │   │ User Service   │
│ Service  │ │ Service      │   │ (Auth + JWT)   │
│  :9001   │ │  :9000       │   │  :8083         │
└──────────┘ └──────┬───────┘   └────────────────┘
                    │  OpenFeign
                    └──► Medianos Service

All services register with:
┌─────────────────────┐         ┌────────────────────────┐
│   Eureka Server     │  :9003  │  Cloud Config Server   │  :8888
│ (Service Registry)  │         │ (Centralized Config)   │
└─────────────────────┘         └────────────────────────┘
```

---

## Project Structure

```
Microservicios-Spring/
├── Eureka/               # Service Discovery Server
├── Gateway/              # API Gateway
├── SpringCloudConfig/    # Centralized Configuration Server
├── User/                 # User Authentication Microservice
├── Medianos/             # Medianos Business Microservice
└── Photos/               # Photos Business Microservice
```

---

## Services

### Eureka — Service Discovery (`Eureka/eurekaserver`, port `9003`)

Netflix Eureka server that acts as the service registry. All microservices register themselves here so they can be discovered by name instead of hardcoded URLs.

### Spring Cloud Config — Centralized Configuration (`SpringCloudConfig/cloudconfig`, port `8888`)

Serves configuration files for all microservices from a remote Git repository. Services that support it import their config from this server on startup.

- Config repository: `https://github.com/ElRicky17/config-repo.git`

### API Gateway (`Gateway/gateway`, port `8090`)

Single entry point for all external requests. Routes traffic to the appropriate microservice based on URL path:

| Path prefix     | Target service   | Port  |
|-----------------|------------------|-------|
| `/api/medianos` | Medianos Service | 9001  |
| `/api/fotos`    | Photos Service   | 9000  |
| `/auth`         | User Service     | 8083  |

Also handles global CORS configuration.

### User Service — Authentication (`User/serviceuser`, port `8083`)

Handles user registration, login, and JWT token issuance. Runs as a Docker container alongside a local PostgreSQL database (via Docker Compose).

**Key features:**
- JWT authentication with a custom filter chain
- User registration and login endpoints (`POST /auth/register`, `POST /auth/login`)
- Uses environment variables (`.env`) to keep credentials out of source code

**Run with Docker Compose:**
```bash
cd User/serviceuser
docker-compose up --build
```

### Medianos Service (`Medianos/servicemedianos`, port `9001`)

Business microservice managing "Medianos" entities. Persists data in a PostgreSQL database (hosted on Supabase). Registers with Eureka for service discovery.

**Endpoints:** `GET/POST/PUT/DELETE /api/medianos/**`

### Photos Service (`Medianos/servicephotos`, port `9000`)

Business microservice managing Photos. Persists data in a separate PostgreSQL database (Supabase). Communicates with the Medianos service via **OpenFeign** to validate referenced entities.

**Key features:**
- **OpenFeign** declarative HTTP client to call Medianos Service by name (no hardcoded URL)
- **Resilience4j Circuit Breaker** — trips after 50 % failure rate, waits 10 s before retrying
- **Resilience4j Retry** — up to 3 attempts with 2 s wait between retries

---

## Technologies

| Technology | Purpose |
|---|---|
| Spring Boot | Base framework for all services |
| Spring Cloud Netflix Eureka | Service discovery and registry |
| Spring Cloud Gateway | API gateway and routing |
| Spring Cloud Config | Centralized external configuration |
| Spring Cloud OpenFeign | Declarative inter-service HTTP clients |
| Resilience4j | Circuit breaker and retry patterns |
| Spring Security + JWT | Authentication and authorization |
| Spring Data JPA | ORM and database access |
| PostgreSQL | Relational database (Supabase + local Docker) |
| Docker / Docker Compose | Containerization of the User service |

---

## How to Run

> Start services in this order to avoid registration failures.

1. **Spring Cloud Config** — `SpringCloudConfig/cloudconfig`
2. **Eureka Server** — `Eureka/eurekaserver`
3. **User Service** — `cd User/serviceuser && docker-compose up --build`
4. **Medianos Service** — `Medianos/servicemedianos`
5. **Photos Service** — `Photos/servicephotos`
6. **API Gateway** — `Gateway/gateway`

Each Spring Boot service can be started with:
```bash
./mvnw spring-boot:run
```

---

## Environment Variables

The User service requires a `.env` file at `User/serviceuser/.env`:

```env
POSTGRES_DB=your_db
POSTGRES_USER=your_user
POSTGRES_PASSWORD=your_password
SPRING_APPLICATION_NAME=ServiceUser
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5434/your_db
SPRING_DATASOURCE_USERNAME=your_user
SPRING_DATASOURCE_PASSWORD=your_password
SPRING_DATASOURCE_DRIVER_CLASS_NAME=org.postgresql.Driver
```

---

## Port Summary

| Service | Port |
|---|---|
| Spring Cloud Config | 8888 |
| Eureka Server | 9003 |
| API Gateway | 8090 |
| User Service | 8083 |
| Medianos Service | 9001 |
| Photos Service | 9000 |
