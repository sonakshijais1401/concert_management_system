# 🎵 Concert Management System

A full-stack Spring Boot application for managing concerts and bookings.

---

## 🛠 Tech Stack
- **Backend:** Java 17, Spring Boot 3.2, Spring Data JPA
- **Database:** H2 (in-memory)
- **Frontend:** Plain HTML/CSS/JS (served by Spring Boot)
- **Build Tool:** Maven

---

## 🚀 How to Run

### Prerequisites
Make sure you have installed:
- Java JDK 17 → https://adoptium.net
- Maven → https://maven.apache.org/download.cgi

Verify:
```bash
java -version
mvn -version
```

### Run the App
```bash
cd concert-management
mvn clean package
mvn spring-boot:run
```

### Access
| URL | Description |
|-----|-------------|
| http://localhost:8080 | Main UI |
| http://localhost:8080/api/concerts | REST API - All Concerts |
| http://localhost:8080/api/bookings | REST API - All Bookings |
| http://localhost:8080/h2-console | H2 Database Console |

**H2 Console settings:**
- JDBC URL: `jdbc:h2:mem:concertdb`
- Username: `sa`
- Password: *(leave blank)*

---

## 📡 REST API Reference

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/concerts` | Get all concerts |
| POST | `/api/concerts` | Add a concert |
| DELETE | `/api/concerts/{id}` | Delete a concert |
| POST | `/api/concerts/{id}/book` | Book seats |
| GET | `/api/bookings` | Get all bookings |

### Example: Add Concert (POST /api/concerts)
```json
{
  "name": "Rock Night",
  "artist": "The Beatles",
  "venue": "Mumbai Arena",
  "date": "2025-12-01",
  "price": 1500,
  "totalSeats": 200
}
```

### Example: Book Seats (POST /api/concerts/1/book)
```json
{
  "userName": "Rahul Sharma",
  "userEmail": "rahul@example.com",
  "numberOfSeats": 2
}
```

---

## 📁 Project Structure
```
concert-management/
├── src/main/java/com/concert/
│   ├── ConcertManagementApplication.java
│   ├── model/
│   │   ├── Concert.java
│   │   └── Booking.java
│   ├── repository/
│   │   ├── ConcertRepository.java
│   │   └── BookingRepository.java
│   ├── service/
│   │   └── ConcertService.java
│   └── controller/
│       └── ConcertController.java
├── src/main/resources/
│   ├── application.properties
│   └── static/index.html
├── pom.xml
├── Dockerfile         (Phase 2)
└── Jenkinsfile        (Phase 2)
```

---

## 🐳 Docker (Phase 2)
```bash
docker build -t concert-management .
docker run -p 8080:8080 concert-management
```

---

## 📝 Git Setup
```bash
git init
git add .
git commit -m "Phase 1 complete - Concert Management System"
git remote add origin https://github.com/YOUR_USERNAME/concert-management-system.git
git push -u origin main
```
