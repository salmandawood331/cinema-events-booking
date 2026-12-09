# Cinema & Events Booking System (CS3809)

A full-stack web application for managing and booking cinema movies and live events, developed as a course project for **Software Implementation Systems (CS3809)**.

## Tech Stack
* **Backend:** Java, Spring Boot, Spring Security, Spring Data JPA
* **Database:** MySQL (`cinema_events_db`)
* **Frontend:** HTML5, CSS3, JavaScript (`index.html`)
* **Build & Testing:** Maven, JUnit 5 (`BookingServiceTests`)

## Project Structure
* `model/` – JPA Entities (`User`, `Item`, `Showtime`, `Booking`)
* `repository/` – Spring Data JPA Repositories (`UserRepository`, `ItemRepository`, `ShowtimeRepository`, `BookingRepository`)
* `service/` – Business logic & seat availability management (`BookingService`)
* `controller/` – REST API endpoints & input validation (`CatalogController`, `BookingController`)
* `config/` – Authentication, role-based access control & initial data (`SecurityConfig`, `CustomUserDetailsService`, `DataSecurityInitializer`)
* `resources/static/` – Interactive web interface (`index.html`)
* `test/` – Unit tests (`BookingServiceTests`)

## Features
* Browse available movies and events with real-time seat availability.
* Book tickets with automatic input validation and prevention of overbooking.
* Cancel existing bookings and automatically restore available seats.
* Role-based authentication and password hashing with `BCrypt`.

## Setup & Running Locally
1. Ensure **MySQL** is running and create a database named `cinema_events_db`.
2. Update your database username and password in `src/main/resources/application.properties` if needed.
3. Run the application using the Maven Wrapper:
   ```bash
   .\mvnw.cmd spring-boot:run
