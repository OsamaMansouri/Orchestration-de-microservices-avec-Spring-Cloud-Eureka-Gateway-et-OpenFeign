# Microservices Orchestration with Spring Cloud

This project demonstrates a microservices architecture using Spring Cloud Eureka for service discovery, Spring Cloud Gateway for API routing, and OpenFeign for inter-service communication.

## Features

- **Service Discovery**: Eureka Server for centralized service registration and discovery
- **API Gateway**: Spring Cloud Gateway for routing and load balancing
- **Inter-Service Communication**: OpenFeign for declarative REST clients
- **Database**: H2 in-memory database for development and testing
- **Service Monitoring**: Spring Boot Actuator for health checks and metrics

## Technologies

- Java 17
- Spring Boot 3.5.7
- Spring Cloud 2025.0.0
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud OpenFeign
- Spring Data JPA
- H2 Database
- Lombok

## Project Structure

```
.
├── TP18 Serveur/          # Eureka Discovery Server (Port 8761)
├── TP18 GateWay/          # API Gateway (Port 8888)
├── TP18 Client/           # Client Service (Port 8088)
└── TP18 Voiture/          # Voiture Service (Port 8089)
```

## Services

### TP18 Serveur (Eureka Server)
- **Port**: 8761
- **Description**: Service discovery server that registers and manages all microservices
- **URL**: http://localhost:8761

### TP18 GateWay (API Gateway)
- **Port**: 8888
- **Description**: Central entry point that routes requests to appropriate services
- **Routes**: 
  - `/clients/**` → SERVICE-CLIENT
  - `/voitures/**` → SERVICE-VOITURE

### TP18 Client (Client Service)
- **Port**: 8088
- **Description**: Manages client data
- **Endpoints**:
  - `GET /clients` - List all clients
  - `GET /client/{id}` - Get client by ID

### TP18 Voiture (Voiture Service)
- **Port**: 8089
- **Description**: Manages car data and communicates with Client service via OpenFeign
- **Endpoints**:
  - `GET /voitures` - List all cars
  - `GET /voitures/{id}` - Get car by ID
  - `GET /voitures/client/{id}` - Get cars by client ID
  - `POST /voitures/{clientId}` - Create a new car
  - `PUT /voitures/{id}` - Update a car

## Installation & Running

1. **Prerequisites**
   - JDK 17 or higher
   - Maven 3.6+

2. **Start Services (in order)**
   ```bash
   # 1. Start Eureka Server
   cd TP18\ Serveur
   mvn spring-boot:run
   
   # 2. Start API Gateway
   cd TP18\ GateWay
   mvn spring-boot:run
   
   # 3. Start Client Service
   cd TP18\ Client
   mvn spring-boot:run
   
   # 4. Start Voiture Service
   cd TP18\ Voiture
   mvn spring-boot:run
   ```

3. **Verify Services**
   - Eureka Dashboard: http://localhost:8761
   - Gateway Routes: http://localhost:8888
   - Client Service: http://localhost:8088/clients
   - Voiture Service: http://localhost:8089/voitures

## Configuration

All services are configured via `application.properties`:
- Service names and ports
- Eureka client configuration
- Database settings (H2 in-memory)

## Notes

- Services automatically register with Eureka on startup
- The Gateway uses load balancing (`lb://`) for service discovery
- H2 console is enabled for the Client service at http://localhost:8088/h2-console
