# MonaArchives🔖

**A Personal Bookmark Management Application**

MonaArchives is a full-stack application built to organize, manage, and keep track of bookmarked manga, manhwa, manhua, LN, and webnovel.

## Tech Stack

### Backend
![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?logo=spring&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?logo=springsecurity&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)

### Frontend
![React](https://img.shields.io/badge/React-61DAFB?logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?logo=typescript&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-646CFF?logo=vite&logoColor=white)
![CSS](https://img.shields.io/badge/CSS-663399?logo=css&logoColor=white)

### Database & Container
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

### Testing
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc
- PostgreSQL integration testing

---

## Frontend Preview

Check out live demo version!

[![MonaArchives Frontend Preview](/docs/img/frontend.png)](https://monaarchives.netlify.app/)

---

## About the Project✨

MonaArchives is a personal bookmark management application designed to provide a centralized place to organize reading materials.

Rather than relying on browser bookmarks or manually tracking reading progress, users can manage their collections through a dedicated interface.

### What Can Users Do?

- **Add Bookmarks:** Save reading materials with a title, chapter, website, URL, status, and rating.
- **Edit Bookmarks:** Update existing bookmark information as reading progress changes.
- **Delete Bookmarks:** Remove bookmarks that are no longer needed.
- **Track Reading Progress:** Organize materials using different reading statuses.
- **Record Visits:** Keep track of when a bookmark was last visited.
- **Search and Filter:** Find bookmarks using search terms, reading status, ratings, and chapter ranges.
- **Sort Collections:** Organize bookmarks according to available sorting options.

The goal is to make managing a personal reading collection straightforward while providing a foundation for additional functionality in the future.

---

## Technical Overview 💻🔨

The primary focus of this project is backend development using Java and Spring Boot. The frontend serves as the user-facing interface, while the backend handles application logic, data management, and database interactions.

### Backend Architecture

![MonaArchives Backend Architecture](docs/img/backend.png)

The application is organized around the following layers:

| Layer | Responsibility |
|---|---|
| Controller | Handles incoming HTTP requests and API responses. |
| Service | Contains application logic and coordinates operations. |
| Repository | Handles database operations through Spring Data JPA. |
| Entity | Represents persistent database objects. |
| DTO | Defines the data transferred between the frontend and backend. |
| Mapper | Handles conversions between entities and DTOs. |

This separation helps keep the application maintainable, testable, and easier to extend.

### RESTful API

The backend exposes RESTful endpoints for bookmark management.

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/bookmarks` | Retrieve all bookmarks. |
| POST | `/api/v1/bookmarks` | Create a bookmark. |
| PUT | `/api/v1/bookmarks/{id}` | Replace an existing bookmark. |
| PATCH | `/api/v1/bookmarks/{id}` | Partially update a bookmark. |
| PATCH | `/api/v1/bookmarks/{id}/visit` | Record a bookmark visit. |
| DELETE | `/api/v1/bookmarks/{id}` | Delete a bookmark. |

The API uses standard HTTP methods and status codes to communicate the outcome of requests.

Input validation and exception handling are implemented to handle invalid requests and resources that cannot be found.

### Database & Persistence

PostgreSQL is used as the primary relational database.

Spring Data JPA and Hibernate handle object-relational mapping between Java entities and database tables.

The database stores bookmark information, including:

- Unique bookmark identifiers (UUID).
- Titles and URLs.
- Reading chapters.
- Reading statuses.
- Ratings.
- Creation, update, and last-visited timestamps.

Database constraints enforce important data rules, including valid rating ranges and supported bookmark statuses.

### Docker & Environment Configuration

Docker Compose is used to manage the PostgreSQL database environment.

This provides a consistent way to start and manage the database without requiring a separate manual PostgreSQL installation for the development environment.

Environment variables are used to separate application configuration and database credentials from the source code.

The PostgreSQL database uses a persistent Docker volume so that stored records remain available when the container is restarted.

---

## Testing

Testing is an important part of the development process.

The backend currently includes several levels of testing:

- **Service Unit Tests:** Verify application logic, including bookmark creation, updating, deletion, and visit tracking.
- **Controller Tests:** Verify HTTP endpoints, request validation, and expected response behavior.
- **Repository Tests:** Verify database operations against PostgreSQL.
- **Integration Tests:** Verify the application workflow across the controller, service, repository, and database layers.

These tests help ensure that application functionality behaves as expected and that changes do not unintentionally break existing features.

---

## Security & Future Improvements

Security is an ongoing area of development.

The goal is to strengthen the backend before considering a publicly accessible, multi-user application.

Areas of continued development and investigation include:

- SQL injection prevention and secure database interactions.
- Authentication and authorization using Spring Security.
- Input validation and request handling.
- Cross-Site Request Forgery (CSRF) protection.
- Cross-Origin Resource Sharing (CORS) configuration.
- Cross-Site Scripting (XSS) prevention.
- HTTP security headers and HTTPS.
- Rate limiting and abuse prevention.
- Secure configuration and secret management.
- Dependency updates and vulnerability management.

These improvements will be evaluated and implemented as the project evolves.

---

## Project Status 🏁

🚧 **MonaArchives is an ongoing personal project.** 🚧

This is a passion project developed independently as an opportunity to strengthen my software engineering skills, particularly in Java, Spring Boot, RESTful API development, relational databases, and backend architecture.

Although the frontend is part of the application, my primary focus is backend development and the continued implementation of application functionality, testing, and security improvements.

The project is not considered finished. New features, refinements, and architectural improvements will continue as development progresses.

At this stage, MonaArchives is maintained as a solo project. However, I may consider opening it to community contributions in the future.

Thank you for taking the time to explore Mona Archives!

---
⚠️
Copyright © 2026 Wilmer Soriano  
This project is licensed under the GNU Affero General Public License v3 (AGPLv3). See LICENSE for the full license text.  
Additional author attribution terms apply. See NOTICE.  
Originally developed by Wilmer Soriano.
