# 🚀 Reactive MongoDB Change Stream Example

A fully reactive Spring Boot 3 application demonstrating **MongoDB Change Streams**, allowing you to react in real-time to document changes such as `insert`, `update`, `replace`, and `delete`.

This project is built with:

- **Spring Boot 3.5.8**
- **Spring WebFlux**
- **Reactive MongoDB (Reactor + Spring Data)**
- **MongoDB Change Streams**
- **Java 25**

---

## 📂 Project Structure

    src/main/java/az/agil/changestreammongodb/
    │
    ├── controller/
    │     └── PersonController.java
    │
    ├── service/
    │     └── PersonService.java
    │
    ├── repository/
    │     └── PersonRepository.java
    │
    ├── document/
    │     └── PersonDocument.java
    │
    ├── model/
    │     ├── PersonRequest.java
    │     └── PersonResponse.java
    │
    └── listener/
        └── ChangeStreamListener.java
    │
    └── ChangeStreamMongodbApplication.java

---

## 🔥 Features

### ✔ Reactive CRUD API
All endpoints return **Mono<T>** using WebFlux.

### ✔ Real-Time MongoDB Change Stream Listener
Automatically listens to:

- `insert`
- `update`
- `replace`
- `delete`

### ✔ Uses `Aggregation.match()` for filtering
The correct and recommended way to filter Change Stream events.

### ✔ Full document lookup enabled
Allows retrieving updated documents on `update` operations.

---

## ⚙️ Requirements

| Tool | Version |
|------|---------|
| Java | 17+ |
| Spring Boot | 3.x |
| MongoDB | 4.2+ with ReplicaSet |
| Maven/Gradle | Any |

⚠ **Important:** Change Streams **require a MongoDB Replica Set**.

Start MongoDB using Docker:

```bash
    docker run -d -p 27017:27017 --name mongo \
      mongo:6.0 --replSet rs0
```

Initialize the replica set:
```bash
    docker exec -it mongo mongosh --eval "rs.initiate()"
```

---
📘 Spring Configuration (application.yml)

    spring:
      data:
        mongodb:
          uri: mongodb://localhost:27017/reactive-changestream?replicaSet=rs0
---

📡 Curl Examples

Create
```bash
    curl -X POST http://localhost:8080/api/persons \
    -H "Content-Type: application/json" \
    -d '{"name":"Ali","age":27}'
```

Update
```bash
    curl -X PUT http://localhost:8080/api/persons/ID_HERE \
      -H "Content-Type: application/json" \
      -d '{"name":"New Name","age":28}'
```

Delete
```bash
    curl -X DELETE http://localhost:8080/api/persons/ID_HERE
```
---
👤 Author

    Developed by Agil
    Reactive + MongoDB = ⚡ Real-Time Event Processing
