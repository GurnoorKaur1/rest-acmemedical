# REST-ACMEMedical

This is a RESTful web service project for ACME Medical
## 1. Project Description

The system simulates core backend operations for a medical organization. It allows authorized clients to:

- Register, update, and delete physicians.
- Create and manage medical schools and training certificates.
- Associate physicians with user credentials and security roles.
- Perform secured RESTful CRUD operations.

This is a continuation and enhancement of Assignment 1, built using enterprise Java technologies.

## 2. Technologies Used

The application was developed using:

- Jakarta EE 9.0.0 (JPA, EJB, CDI, REST, Security)
- MySQL (version 8 or higher)
- Maven for build and dependency management
- Payara Server 6.x for deployment
- Log4J for logging
- JUnit 5 and Postman for testing
- Eclipse IDE for Enterprise Java Developers (2024-03)

## 3. Project Structure Overview

- acmemedical.entity: Contains all JPA entity classes
- acmemedical.ejb: Business logic layer (ACMEMedicalService)
- acmemedical.resource: RESTful API endpoints
- acmemedical.utility: Utility classes and constants
- WEB-INF: Deployment descriptors (beans.xml, payara-resources.xml)
- src/test/java: Unit and integration tests
- pom.xml: Maven configuration

## 4. How to Deploy the Project

### Requirements

- JDK 21 installed
- MySQL Server running locally
- Payara Server 6.x installed
- Eclipse IDE configured for Jakarta EE
- JDBC driver for MySQL added to Payara’s domain lib folder

### Steps

1. Set up the MySQL database using the as2-databank.sql script provided.
2. In Payara Admin Console, create a JDBC Connection Pool named acmemedicalPool and a JDBC Resource named jdbc/acmemedical.
3. Use Maven to build the project (mvn clean install).
4. Deploy the WAR file from the target folder into Payara using Eclipse or the Admin Console.
5. Access the API via: http://localhost:8080/rest-acmemedical/api/v1/

## 5. API Endpoints

The /physicians endpoint currently supports:

- GET /physicians — list all physicians
- GET /physicians/{id} — retrieve a physician by ID
- POST /physicians — create a new physician
- PUT /physicians/{id} — update physician details
- DELETE /physicians/{id} — remove a physician

Other endpoints such as /schools and /training are in progress.

## 6. Security Overview

Security is enforced using Jakarta Security with role-based access control.

- All users must authenticate with valid credentials.
- Roles are assigned to users (e.g., ACME-USER).
- New physicians are automatically linked to a SecurityUser and assigned a role.
- Passwords are hashed using PBKDF2 algorithm.

## 7. Testing

- Postman was used to test API endpoints with a collection file provided.
- JUnit 5 was used to implement over 50 unit tests.
- Tests include CRUD operations, role-based access verification, and service logic.

## 8. Team Contributions

Gurnoor Kaur worked on mapping all JPA entities and contributed to school and training logic.  
Naya Rocha developed and refined the ACMEMedicalService layer and helped implement security logic.  
Fatemeh Jalalian was responsible for creating REST APIs and configuring access control annotations.  
Melisa Martinez focused on integration testing with Postman and created the JUnit test suite.

## 9. Known Issues

- Some endpoints are not fully implemented (e.g., /training).
- The project has no web UI, only REST APIs.
- Swagger UI is not set up.

