# Hotel Rating Management Service

A Spring Boot microservices project built with Java, Netflix Eureka, REST APIs, and MySQL. It separates user accounts, hotel listings, and reviews into standalone services connected through a central registry.

## Architecture Overview

```text
                +--------------------+
                |  Service Registry  |
                |     Port: 8761     |
                +---------+----------+
                          ^
         +----------------+----------------+
         |                |                |
         v                v                v
  +------+------+  +------+------+  +------+------+
  | UserService |  |HotelService |  |RatingService|
  |  Port: 8081 |  | Port: 8082  |  | Port: 8083  |
  +------+------+  +------+------+  +------+------+
         |                |                |
         +--------------->+--------------->+
         v                v                v
    [User MySQL]     [Hotel MySQL]   [Rating MySQL]
```

### How It Works

1. **ServiceRegistry:** Runs the Eureka discovery server where every microservice registers on startup.
2. **UserService:** Handles user accounts and uses a load-balanced `RestTemplate` to fetch user ratings and hotel info.
3. **HotelService:** Stores and retrieves hotel records.
4. **RatingService:** Stores hotel reviews and fetches ratings by user or hotel ID.

## Tech Stack

* **Language:** Java 17+
* **Frameworks:** Spring Boot 3, Spring Web, Spring Data JPA
* **Discovery & Routing:** Spring Cloud Netflix Eureka, `@LoadBalanced` `RestTemplate`
* **Database & Build:** MySQL, Maven

## Services & Ports

* **ServiceRegistry (`SERVICE-REGISTRY`):** Port `8761` — Eureka server dashboard
* **UserService (`USER-SERVICE`):** Port `8081` — User management and combined profile view (MySQL)
* **HotelService (`HOTEL-SERVICE`):** Port `8082` — Hotel management (MySQL)
* **RatingService (`RATING-SERVICE`):** Port `8083` — Rating submission and queries (MySQL)

## API Endpoints

### User Service (`http://localhost:8081`)

* `POST /users` — Add a user
* `GET /users` — List all users
* `GET /users/{userId}` — Get one user with their ratings and hotel details

```json
{
  "name": "Rahul Sharma",
  "email": "rahul@example.com",
  "about": "Weekend traveler"
}
```

### Hotel Service (`http://localhost:8082`)

* `POST /hotels` — Create a hotel
* `GET /hotels` — List all hotels
* `GET /hotels/{hotelId}` — Get hotel details by ID

```json
{
  "name": "Sea View Resort",
  "location": "Goa",
  "about": "Beachfront stay"
}
```

### Rating Service (`http://localhost:8083`)

* `POST /ratings` — Submit a rating
* `GET /ratings` — List all ratings
* `GET /ratings/users/{userId}` — Get ratings by user ID
* `GET /ratings/hotels/{hotelId}` — Get ratings by hotel ID

```json
{
  "userId": "10",
  "hotelId": "205",
  "rating": 4,
  "feedback": "Great service and clean rooms"
}
```

## Quick Start

### Prerequisites

* Java JDK 17+
* Maven 3.8+
* Local MySQL instance

### Run Order

1. Start **ServiceRegistry** first and open `http://localhost:8761`:
   ```bash
   cd ServiceRegistry && mvn spring-boot:run
   ```
2. Start the remaining services and refresh Eureka:
   ```bash
   cd UserService && mvn spring-boot:run
   cd HotelService && mvn spring-boot:run
   cd RatingService && mvn spring-boot:run
   ```
