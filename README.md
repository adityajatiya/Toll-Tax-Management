# Toll Management System - Backend API

A complete Spring Boot REST API application for managing toll booths and vehicle entries.

## 🚀 Tech Stack

- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA** & Hibernate
- **MySQL 8.0+**
- **Maven**
- **Lombok**

---

## ✨ Features

- ✅ RESTful API with comprehensive CRUD operations
- ✅ Auto toll calculation based on vehicle type and distance
- ✅ Data validation using Jakarta Validation
- ✅ Exception handling with proper HTTP status codes
- ✅ Clean, interview-ready code structure
- ✅ Service and Repository layer separation
- ✅ DTO pattern for data transfer

---

## 📋 Prerequisites

Before starting, ensure you have:

1. **Java 17** (JDK 17)
   - Download: https://adoptium.net/
   - Verify: `java -version`

2. **Maven 3.6+**
   - Download: https://maven.apache.org/download.cgi
   - Verify: `mvn -version`

3. **MySQL 8.0+**
   - Download: https://dev.mysql.com/downloads/mysql/
   - Install and start MySQL service

---

## 🗄️ Database Setup

1. **Start MySQL Service**
   - On Windows: Start MySQL service from Services
   - On Linux/Mac: `sudo systemctl start mysql`

2. **Create Database** (Optional - auto-created if configured)
   ```sql
   CREATE DATABASE IF NOT EXISTS toll_management_db;
   ```

3. **Update Database Credentials**
   
   Edit `src/main/resources/application.yml`:
   ```yaml
   spring:
     datasource:
       username: ${DB_USERNAME:root}        # Your MySQL username
       password: ${DB_PASSWORD:root}        # Your MySQL password
   ```

---

## 🔧 Setup & Run

1. **Navigate to project root**
   ```bash
   cd F:\MY_Resume_Project\Toll_Test_management
   ```

2. **Build the Project** (Optional)
   ```bash
   mvn clean install
   ```

3. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

4. **Verify Backend is Running**
   - Application will start on: `http://localhost:8080`
   - Check console for: `Started TollManagementApplication`

---

## 📡 API Endpoints

### Toll Booth APIs

#### 1. Register Toll Booth
- **POST** `/tollbooths`
- **Request Body:**
  ```json
  {
    "boothCode": "TB101",
    "locationName": "Jaipur Highway",
    "laneCount": 6
  }
  ```
- **Response:** 201 Created

#### 2. Get All Toll Booths
- **GET** `/tollbooths`
- **Response:** 200 OK with list of toll booths

#### 3. Get Toll Booth by ID
- **GET** `/tollbooths/{id}`
- **Response:** 200 OK

### Vehicle Entry APIs

#### 4. Register Vehicle Entry
- **POST** `/vehicles/entry`
- **Request Body:**
  ```json
  {
    "vehicleNumber": "RJ14AB1234",
    "vehicleType": "CAR",
    "entryTollBooth": "TB101",
    "exitTollBooth": "TB102",
    "distanceTravelled": 120
  }
  ```
- **Response:** 201 Created
- **Note:** `ratePerKm` and `totalToll` are auto-calculated based on vehicle type

#### 5. Get All Vehicle Entries
- **GET** `/vehicles`
- **Response:** 200 OK with list of all vehicle entries

#### 6. Get Vehicle Toll History by Vehicle Number
- **GET** `/vehicles/{vehicleNumber}`
- **Example:** `GET /vehicles/RJ14AB1234`
- **Response:** 200 OK with list of entries for that vehicle

#### 7. Delete Vehicle Toll Record
- **DELETE** `/vehicles/{id}`
- **Response:** 204 No Content

---

## 💰 Vehicle Toll Rates

- **CAR**: ₹1 per km
- **BUS**: ₹2 per km
- **TRUCK**: ₹3 per km

Toll is automatically calculated: `totalToll = distanceTravelled × ratePerKm`

---

## 🏗️ Project Structure

```
src/main/java/com/example/tollmanagement/
├── TollManagementApplication.java
├── controller/
│   ├── TollBoothController.java
│   └── VehicleEntryController.java
├── service/
│   ├── TollBoothService.java
│   └── VehicleEntryService.java
├── repository/
│   ├── TollBoothRepository.java
│   └── VehicleEntryRepository.java
├── model/
│   ├── TollBooth.java
│   ├── VehicleEntry.java
│   └── VehicleType.java (Enum)
├── dto/
│   ├── TollBoothDTO.java
│   ├── VehicleEntryDTO.java
│   └── VehicleEntryRequestDTO.java
├── config/
│   └── CorsConfig.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   ├── ResourceNotFoundException.java
│   └── ResourceAlreadyExistsException.java
└── util/
    ├── CurrencyUtil.java
    └── DateUtil.java
```

---

## 🧪 Testing with cURL

### Register a Toll Booth
```bash
curl -X POST http://localhost:8080/tollbooths \
  -H "Content-Type: application/json" \
  -d '{
    "boothCode": "TB101",
    "locationName": "Jaipur Highway",
    "laneCount": 6
  }'
```

### Register Vehicle Entry
```bash
curl -X POST http://localhost:8080/vehicles/entry \
  -H "Content-Type: application/json" \
  -d '{
    "vehicleNumber": "RJ14AB1234",
    "vehicleType": "CAR",
    "entryTollBooth": "TB101",
    "exitTollBooth": "TB102",
    "distanceTravelled": 120
  }'
```

### Get Vehicle History
```bash
curl -X GET http://localhost:8080/vehicles/RJ14AB1234
```

### Get All Toll Booths
```bash
curl -X GET http://localhost:8080/tollbooths
```

---

## 🔍 Troubleshooting

### Port 8080 already in use
```yaml
# Change port in application.yml
server:
  port: 8081
```

### Cannot connect to MySQL
- Verify MySQL service is running
- Check username/password in `application.yml`
- Verify MySQL is accessible on port 3306

### Database doesn't exist
- The app will auto-create it if `createDatabaseIfNotExist=true` is set
- Or manually create: `CREATE DATABASE toll_management_db;`

### Maven build fails
```bash
mvn clean
mvn install -DskipTests
```

---

## 📝 Configuration

Main configuration file: `src/main/resources/application.yml`

Key configurations:
- Database connection settings
- JPA/Hibernate settings
- Server port
- Logging levels

---

## ✨ Key Features

- ✅ RESTful API design
- ✅ DTOs for request/response handling
- ✅ Entity validation with Jakarta Validation
- ✅ Global exception handling
- ✅ Auto-calculation of toll charges
- ✅ Auto-generated timestamps
- ✅ MySQL database integration
- ✅ Clean, interview-ready code structure
- ✅ Proper HTTP status codes
- ✅ Service and Repository layer separation
- ✅ CORS configuration for frontend integration

---

## 📄 License

This project is open source and available for educational purposes.
