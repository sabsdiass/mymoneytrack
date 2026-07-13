<div align="center">

# MyMoneyTrack

### Personal finance management with calendar visualization and role-based access control

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.4-6DB33F?logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-Role--based-6DB33F?logo=springsecurity&logoColor=white)
![H2](https://img.shields.io/badge/Database-H2-1A73E8)
![JavaScript](https://img.shields.io/badge/JavaScript-Vanilla-F7DF1E?logo=javascript&logoColor=black)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)

</div>

![MyMoneyTrack overview](docs/assets/mymoneytrack-overview.png)

## About the project

**MyMoneyTrack** is a full-stack personal finance manager developed as part of my Web Application Development studies.

The application allows authenticated users to register income and expenses, view financial movements in a calendar, follow the current balance, and interact with the system according to their assigned role.

The project was designed to practise backend architecture, REST communication, authentication, authorization, persistence, and frontend integration in a single Spring Boot application.

## Main features

- Create and view income and expense movements
- Edit or delete movements according to user permissions
- Calendar-based financial visualization with FullCalendar
- Automatic balance calculation
- Authentication with Spring Security
- Role-based authorization at server level
- Notification panel for relevant system activity
- H2 in-memory database for local demonstration
- REST communication between the JavaScript frontend and Spring Boot backend

## Roles and permissions

| Role | View movements | Create | Edit | Delete |
|---|:---:|:---:|:---:|:---:|
| `USER` | ✅ | ✅ | ❌ | ❌ |
| `ADMIN` | ✅ | ✅ | ❌ | ✅ |
| `SUPERADMIN` | ✅ | ✅ | ✅ | ✅ |

Authorization is enforced by Spring Security on the backend. Requests made without the required role receive an HTTP `403 Forbidden` response.

## Architecture

The backend follows a **Vertical Slice Architecture**, organizing the application around use cases instead of grouping every controller, service, and repository into large shared folders.

```text
src/main/java/com/mymoneytrack/mymoneytrack/
├── create/
├── read/
├── update/
├── delete/
├── domain/
├── infrastructure/
└── notification/
```

Each operation contains the components required by that specific use case. This structure supports separation of responsibilities and reduces the impact of changes across unrelated features.

The project also applies principles associated with **SOLID**, especially the Single Responsibility Principle.

## Application flow

```text
Browser
   │
   │ HTTP request / JSON
   ▼
Spring Security
   │ verifies authentication and role
   ▼
Controller
   │ receives the request
   ▼
Service
   │ applies business logic
   ▼
Repository
   │ accesses data
   ▼
H2 Database
   │
   └── JSON response → JavaScript → Calendar interface
```

## Technologies

### Backend

- Java 21
- Spring Boot 3.2.4
- Spring Web
- Spring Security
- Spring Data JPA
- Hibernate
- Lombok
- Maven

### Frontend

- HTML5
- CSS3
- Vanilla JavaScript
- Fetch API
- FullCalendar 6

### Database

- H2 in-memory database

## Running locally

### Requirements

- Java 21
- Git

No external database installation is required.

### 1. Clone the repository

```bash
git clone https://github.com/sabsdiass/mymoneytrack.git
cd mymoneytrack
```

### 2. Run the application

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

### 3. Open the application

```text
http://localhost:8080
```

## Demo accounts

| Role | Email | Password |
|---|---|---|
| User | `user@teste.com` | `123` |
| Admin | `admin@teste.com` | `123` |
| SuperAdmin | `super@teste.com` | `123` |

> These credentials and the in-memory authentication configuration are intended only for local demonstration.

## H2 console

The development database can be inspected at:

```text
http://localhost:8080/h2-console
```

Use the following connection settings:

```text
JDBC URL: jdbc:h2:mem:moneytrackdb
User: sa
Password: [leave blank]
```

Because the database runs in memory, its data remains available only while the application is running.

## Tests and build verification

Run the automated Maven checks with:

```bash
./mvnw clean test
```

Create the application package with:

```bash
./mvnw clean package
```

## Project documentation

- [View the complete project presentation](docs/mymoneytrack-presentation.pdf)
- [Download the editable architecture diagram](docs/assets/vertical-architecture.ai)

The presentation explains the project objective, Vertical Slice Architecture, SOLID principles, Spring Security configuration, frontend-backend communication, and H2 persistence flow.

## Current scope

This version focuses on demonstrating CRUD operations, application architecture, and role-based permissions.

The current database is temporary and the financial movements are not yet isolated into individual user accounts. A future version could introduce persistent storage, user registration, and independent financial data for each account.

## Author

**Sabrina Dias**  
Web Application Developer & Digital Designer

[GitHub](https://github.com/sabsdiass)
