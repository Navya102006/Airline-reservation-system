# Airline Reservation System ✈️

A full-stack Airline Reservation System developed using **Java Spring Boot**, **React.js**, and **MySQL**.  
This application allows users to register, login, search flights, book airline tickets, manage reservations, calculate baggage charges, and cancel bookings through an interactive web interface.

---

# 🚀 Features

## 🔐 User Authentication
- User Registration
- User Login
- BCrypt Password Encryption
- Simple session-based login flow

---

## ✈️ Flight Management
- View all available flights
- Search flights by origin or destination
- Dynamic seat availability updates

---

## 🎟️ Reservation System
- Book flight tickets
- Generate reservation codes automatically
- Store passenger details
- Reservation confirmation workflow

---

## 🧳 Baggage Management
- Calculate baggage charges
- Support for:
  - Carry-on baggage
  - Checked baggage
- Dynamic total fare calculation

---

## 📋 Reservation Management
- Search reservation using reservation code
- View reservation details
- Cancel reservations
- Automatic seat release after cancellation

---

## 🎨 Frontend Features
- Responsive UI using React
- Login/Register pages
- Navigation system
- Reservation forms
- Manage Booking page
- API integration using Axios

---

# 🛠️ Tech Stack

## Frontend
- React.js
- React Router
- Axios
- CSS

## Backend
- Java Spring Boot
- Spring Data JPA
- REST APIs
- Maven

## Database
- MySQL

---

# 📂 Project Structure

```text
AIRLINE-RESERVATION-SYSTEM
│
├── backend
│   │
│   ├── src/main/java/com/airline
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── model
│   │   ├── dto
│   │   ├── config
│   │
│   ├── src/main/resources
│   │
│   └── pom.xml
│
├── frontend
│   │
│   ├── src
│   │   ├── components
│   │   ├── pages
│   │   ├── services
│   │   ├── styles
│   │   └── App.js
│   │
│   ├── public
│   │
│   └── package.json
│
├── .gitignore
│
└── README.md
```
# ⚙️ Backend Setup

## 1️⃣ Navigate to backend folder

cd backend

---

## 2️⃣ Configure MySQL Database

Update:

src/main/resources/application.properties

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/airline_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

---

## 3️⃣ Run Spring Boot Application

mvn spring-boot:run

Backend runs on:

http://localhost:8080

---

# 💻 Frontend Setup

## 1️⃣ Navigate to frontend folder

cd frontend

---

## 2️⃣ Install Dependencies

npm install

---

## 3️⃣ Start React Application

npm start

Frontend runs on:

http://localhost:3000

---

# 🔗 API Endpoints

## Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register User |
| POST | /api/auth/login | Login User |

---

## Flight APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/flights | Get All Flights |
| GET | /api/flights/{id} | Get Flight By ID |

---

## Reservation APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/reservations | Create Reservation |
| GET | /api/reservations | Get All Reservations |
| GET | /api/reservations/code/{code} | Search Reservation |
| DELETE | /api/reservations/{id} | Cancel Reservation |

---

# 🧠 Project Workflow

User Login/Register
        ↓
View Available Flights
        ↓
Book Reservation
        ↓
Seat Count Updated
        ↓
Reservation Generated
        ↓
Manage / Cancel Booking

---

# 🌟 Key Learning Outcomes

- Full-stack web development
- REST API development
- Frontend-backend integration
- Database management with MySQL
- Spring Boot architecture
- React component-based UI
- CRUD operations
- API testing and debugging

---

# 👨‍💻 Author

Naga Lakshmi Velagala  
B.Tech CSE Student  
Sri Vasavi Engineering College

---

# 📌 Future Enhancements

- Online payment integration
- Admin dashboard
- Email notifications
- Cloud deployment
- Flight scheduling system
- Role-based authentication

---

# ⭐ Conclusion

This project demonstrates a complete full-stack airline reservation workflow using modern web technologies. It provides practical exposure to frontend development, backend REST APIs, database integration, and real-world business logic implementation.
