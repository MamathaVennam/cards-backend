# Cards Backend API

Spring Boot backend application developed for Cards IT assignment.

## Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- Microsoft SQL Server
- Maven


## Features Implemented

- Create Card API
- Update Card API
- Retrieve Cards with Pagination
- Request and Response Logging
- External API Integration
- Transaction Management using @Transactional


## Database

Database Name:TESTDB

Table:
cards


## API Endpoints

### Get Cards with Pagination
GET http://localhost:8080/cards?page=0

Pagination size:
10 records per page


### Create Card
POST http://localhost:8080/cards


### Update Card
PUT http://localhost:8080/cards/{id}


### External API Call
GET http://localhost:8080/cards/external


## Logging

Application logs are generated at:
logs/cards.log





## Run Application

```bash
mvn spring-boot:run
