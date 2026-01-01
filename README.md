# TP-21 Architecture Micro-services avec WebClient

Author: [Halmaoui Abdellah](https://github.com/ABDELLAH1234512345)

This project demonstrates a microservices architecture with Spring Cloud Eureka service discovery.

## Project Structure

- **eureka-server**: Service discovery server using Spring Cloud Eureka
- **service-car**: Car service microservice
- **service-client**: Client service microservice

## Build and Run

```bash
# Build all services
mvn clean install

# Run Eureka Server
cd eureka-server
mvn spring-boot:run

# Run Car Service
cd service-car
mvn spring-boot:run

# Run Client Service
cd service-client
mvn spring-boot:run
```
