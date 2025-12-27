# Payment Service

## Prerequisites
- Java 17
- Maven

## Environment Variables
The application requires the following environment variables to be set in `application.yaml` or passed as command line arguments:

- `url`: The JDBC URL for the database (e.g., `jdbc:postgresql://host:port/database?sslmode=require`)
- `username`: Database username
- `password`: Database password

## Build
To build the project and install dependencies:

```bash
mvn clean install
```

## Run
To run the service:

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--url=YOUR_DB_URL --username=YOUR_DB_USER --password=YOUR_DB_PASSWORD"
```

Alternatively, you can set environment variables before running:

**Linux/macOS:**
```bash
export url='jdbc:postgresql://...'
export username='your_username'
export password='your_password'
mvn spring-boot:run
```

**Windows (PowerShell):**
```powershell
$env:url='jdbc:postgresql://...'
$env:username='your_username'
$env:password='your_password'
mvn spring-boot:run
```
