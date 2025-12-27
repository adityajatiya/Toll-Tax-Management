# Toll Management System - Architecture Documentation

## 🏗️ Microservice-Ready Architecture

### Current Structure (Monolithic - Microservice-Ready)

The current codebase is organized in a way that makes it easy to split into microservices later. Here's the structure:

```
src/main/java/com/example/tollmanagement/
├── controller/          # REST API endpoints
│   ├── TollBoothController.java
│   └── VehicleEntryController.java
├── service/            # Business logic layer
│   ├── TollBoothService.java
│   └── VehicleEntryService.java
├── repository/         # Data access layer
│   ├── TollBoothRepository.java
│   └── VehicleEntryRepository.java
├── model/             # Entity models
│   ├── TollBooth.java
│   ├── VehicleEntry.java
│   └── VehicleType.java
├── dto/               # Data Transfer Objects
│   ├── TollBoothDTO.java
│   ├── VehicleEntryDTO.java
│   └── VehicleEntryRequestDTO.java
├── config/            # Configuration classes
│   └── CorsConfig.java
├── exception/         # Exception handling
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── ResourceAlreadyExistsException.java
└── util/              # Utility classes
    ├── DateUtil.java
    └── CurrencyUtil.java
```

### 🎯 How to Split into Microservices

The current monolithic application can be split into the following independent microservices:

#### 1. **Toll Booth Management Service**
- **Current Code**: `TollBoothController`, `TollBoothService`, `TollBoothRepository`
- **Database**: Own database/schema for toll booth data
- **API**: `/tollbooths/*`
- **Independent**: Yes - No dependency on vehicle entries
- **Deployment**: Can be deployed separately

#### 2. **Vehicle Entry Service**
- **Current Code**: `VehicleEntryController`, `VehicleEntryService`, `VehicleEntryRepository`
- **Database**: Own database/schema for vehicle entries
- **API**: `/vehicles/*`
- **Dependency**: Needs toll booth service for validation (can use API calls or event-driven)
- **Independent**: Mostly - requires toll booth validation

### 🔄 Microservices Communication Patterns

When split, services would communicate via:

1. **Synchronous API Calls** (REST/GraphQL)
   - Vehicle Entry Service → Toll Booth Service (validation)

2. **Asynchronous Events** (Recommended)
   - Message Queue: RabbitMQ, Apache Kafka, AWS SQS
   - Vehicle Entry Service publishes events
   - Other services subscribe to events

3. **API Gateway**
   - Single entry point: Spring Cloud Gateway, AWS API Gateway
   - Routes requests to appropriate microservices
   - Handles authentication, rate limiting, load balancing

### 📊 Service Independence Matrix

| Service | Can Run Standalone | Database | External Dependencies |
|---------|-------------------|----------|----------------------|
| Toll Booth Service | ✅ Yes | Own DB | None |
| Vehicle Entry Service | ⚠️ Partial | Own DB | Toll Booth Service (validation) |

### 🚀 Migration Strategy

1. **Phase 1**: Extract Toll Booth Service (easiest - no dependencies)
2. **Phase 2**: Extract Vehicle Entry Service (replace internal calls with REST API calls)
3. **Phase 3**: Add API Gateway for unified access
4. **Phase 4**: Implement service discovery (Eureka, Consul, Kubernetes services)

### 🔐 Shared Components (Extract to Common Library)

- `util/` package → Shared utility library
- `dto/` common DTOs → Shared DTO library
- `exception/` → Shared exception handling library
- Configuration classes → Configuration service or shared config

### 📦 Technology Stack for Microservices

- **Service Discovery**: Eureka, Consul, Kubernetes DNS
- **API Gateway**: Spring Cloud Gateway, AWS API Gateway
- **Load Balancing**: Ribbon, AWS ALB
- **Configuration**: Spring Cloud Config, AWS Parameter Store
- **Monitoring**: Spring Boot Actuator, Prometheus, CloudWatch
- **Distributed Tracing**: Zipkin, Jaeger, AWS X-Ray
- **Message Queue**: RabbitMQ, Apache Kafka, AWS SQS/SNS

### 🎯 Benefits of Current Architecture

1. **Clear Separation of Concerns**: Each layer has a single responsibility
2. **Dependency Injection**: Services are loosely coupled
3. **Interface-Based Design**: Easy to mock and test
4. **DTO Pattern**: Prevents entity exposure, allows versioning
5. **Repository Pattern**: Abstracts data access, easy to switch databases
