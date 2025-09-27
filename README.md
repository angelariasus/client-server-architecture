# Client-Server Architecture

This project implements a **Reservation System** following a **client-server architecture**. It was developed in **Java** with **Oracle Database** as the persistence engine.

The system was designed as part of the **Information Systems Design** course, with the objective of applying principles of **modularity, separation of concerns, and object-oriented design**, leading to scalable and maintainable software.

---

## Objectives

- Apply **client-server architecture** in a real-world case study.
- Separate **data persistence, business logic, and user interface** into independent modules.
- Implement a complete flow of reservation operations: **customers, rooms, reservations**.
- Strengthen the understanding of the relationship between **conceptual, logical, and physical models** in information systems.

---

## System Architecture

The system follows a **client-server design**, where each module has a clear responsibility:

- **Server** → Handles business logic, validations, and database access (DAOs, Services).
- **Client** → Provides console-based interface for users and administrators to create, list, or delete reservations.
- **Model** → Entities: `Customer`, `Room`, `Reservation`.
- **DAO** → Data access using JDBC and Oracle.
- **Services** → Core business rules and operations.
- **Admin functions** → Built into the client interface for managing all reservations, rooms, and customers from the console.

---

## Setup

### Clone the repository

```bash
git clone https://github.com/angelariasus/client-server-architecture
cd client-server-architecture
```
### Configure Oracle connection
Edit the DAOs (CustomerDAO.java, RoomDAO.java, ReservationDAO.java) or ClientConfig.java:

```java
private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
private static final String USER = "user";
private static final String PASSWORD = "pass";
```
### Build and run
1. Compile and start the server
```bash
cd server
mvn clean package
mvn exec:java -Dexec.mainClass="com.system.reservation.server.MainServer"
```
2. Compile and run the client
```bash
cd client
mvn clean compile
mvn exec:java -Dexec.mainClass="com.system.reservation.client.MainClient"
```
- Use the console menu to create, list, or delete reservations.
- Admin functions are available directly in the client menu.

### Key Learning Outcomes
- Practical application of client-server architecture in Java.
- Integration of Java applications with Oracle Database via JDBC.
- Implementation of console-based administration for real-time management.
- Development of a complete information flow for reservation management.

Project developed by **angelariasus**