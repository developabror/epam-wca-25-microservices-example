# Spring Cloud microservices example

A minimal Spring Cloud setup: a Eureka service registry, an API gateway and two small services behind it. It shows the two ideas every microservice system starts with, service discovery and gateway routing, with as little code as possible.

## Architecture

```
client
  |
  v
gateway (:8080) ---- looks up services in ----> microservice-registery (Eureka, :8761)
  |
  |-- /seller/**  --> seller-management (:8088)
  `-- /payment/** --> payment
```

`seller-management` and `payment` register themselves in Eureka. The gateway resolves them by service name (`lb://seller-management`, `lb://payment`), so it never needs their host or port.

## Modules

| Module | Port | What it does |
|---|---|---|
| `microservice-registery` | 8761 | Eureka server. The other services register here. |
| `gateway` | 8080 (default) | Spring Cloud Gateway on WebFlux. Routes `/seller/**` and `/payment/**` to the matching service through the client-side load balancer. |
| `seller-management` | 8088 | Stub REST endpoints: `GET /seller/info`, `/seller/dashboard`, `/seller/products` |
| `payment` | not set | Stub REST endpoints: `GET /payment/invoices`, `/payment/paycheck` |

## Tech stack

- Java 17, Maven
- Spring Boot 4.0
- Spring Cloud 2025.1: Gateway (WebFlux), Netflix Eureka

## Running locally

You need JDK 17 or newer. Start the modules in this order, each in its own terminal from the repository root:

```bash
cd microservice-registery && ./mvnw spring-boot:run
cd seller-management      && ./mvnw spring-boot:run
cd payment                && SERVER_PORT=8081 ./mvnw spring-boot:run
cd gateway                && ./mvnw spring-boot:run
```

`payment` has no port in its configuration, so it would start on 8080 and clash with the gateway. `SERVER_PORT=8081` moves it to a free port; the gateway still finds it through Eureka. On Windows use `mvnw.cmd` and `set SERVER_PORT=8081`.

Then call the services through the gateway:

```bash
curl http://localhost:8080/seller/info        # seller info
curl http://localhost:8080/payment/invoices   # invoice list[]
```

The Eureka dashboard at `http://localhost:8761` shows which services have registered.

## Related

[microservices](https://github.com/developabror/microservices) is a fuller version of the same idea, with JWT authentication, PostgreSQL and Redis caching.

---

Built by [Abror Abduganiev](https://www.linkedin.com/in/abror-abduganiev).
