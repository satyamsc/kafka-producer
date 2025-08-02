# Kafka Producer Application

This Spring Boot application acts as a Kafka producer to send user data to a Kafka topic.

## Prerequisites

- Java 17
- Maven
- Docker and Docker Compose (for running Kafka locally)

## Setup

### Option 1: Running with Docker Compose (Recommended)

1. Clone the repository
2. Start all services using Docker Compose:
   ```
   docker-compose up -d
   ```
3. Access the application at http://localhost:8081
4. Access Kafka UI at http://localhost:8090 to monitor topics and messages

### Option 2: Running Locally (Development Mode)

1. Clone the repository
2. Start only Kafka services using the development Docker Compose file:
   ```
   docker-compose -f docker-compose.dev.yml up -d
   ```
3. Build the application: 
   ```
   mvn clean install
   ```
4. Run the application: 
   ```
   mvn spring-boot:run
   ```
5. Access the application at http://localhost:8080
6. Access Kafka UI at http://localhost:8090 to monitor topics and messages

## API Endpoints

### Send a single user

```
POST /api/users/send
Content-Type: application/json

{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": "123 Main St"
}
```

### Send a batch of users

```
POST /api/users/send-batch
Content-Type: application/json

[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "address": "123 Main St"
  },
  {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "address": "456 Oak Ave"
  }
]
```

## Configuration

The application is configured to use the following settings:

- Server port: 8080
- Kafka bootstrap servers: localhost:9092
- Kafka topic: users-topic

You can modify these settings in the `application.properties` file.

## Stopping the Services

To stop all services (including the application):

```
docker-compose down
```

To stop only the Kafka services in development mode:
```
docker-compose -f docker-compose.dev.yml down
```

## Docker Files

This project includes several Docker-related files:

1. **docker-compose.yml** - Main Docker Compose file that includes:
   - Zookeeper
   - Kafka broker
   - Kafka UI
   - Kafka Producer application

2. **docker-compose.dev.yml** - Development Docker Compose file that includes only:
   - Zookeeper
   - Kafka broker
   - Kafka UI (on port 8090)
   
3. **Dockerfile** - Builds the Kafka Producer application using a multi-stage build:
   - First stage: Builds the application with Maven
   - Second stage: Creates a lightweight runtime image

4. **.dockerignore** - Specifies files and directories to exclude from the Docker build context

## Project Structure

```
kafka-producer/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── example/
│   │   │           └── kafkaproducer/
│   │   │               ├── KafkaProducerApplication.java
│   │   │               ├── config/
│   │   │               │   └── KafkaConfig.java
│   │   │               ├── controller/
│   │   │               │   └── UserController.java
│   │   │               ├── exception/
│   │   │               │   └── GlobalExceptionHandler.java
│   │   │               ├── model/
│   │   │               │   └── User.java
│   │   │               └── service/
│   │   │                   └── KafkaProducerService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── kafkaproducer/
│       │               ├── KafkaProducerApplicationTests.java
│       │               ├── config/
│       │               │   └── KafkaConfigTest.java
│       │               ├── controller/
│       │               │   └── UserControllerTest.java
│       │               ├── exception/
│       │               │   └── GlobalExceptionHandlerTest.java
│       │               ├── integration/
│       │               │   ├── KafkaIntegrationTest.java
│       │               │   └── RestApiIntegrationTest.java
│       │               ├── model/
│       │               │   ├── UserLombokTest.java
│       │               │   └── UserTest.java
│       │               └── service/
│       │                   └── KafkaProducerServiceTest.java
│       └── resources/
│           └── application.properties
├── .dockerignore
├── docker-compose.dev.yml
├── docker-compose.yml
├── Dockerfile
├── pom.xml
└── README.md
```