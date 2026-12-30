Hotel Rating Management Service

A Spring Boot microservices application built with Java, Spring Cloud Netflix Eureka, REST APIs, and MySQL. The system decouples user management, hotel management, and user ratings into independent services that communicate seamlessly through a central service registry.

Architecture Overview

The application follows a Microservices Architecture with service discovery:
Show Code
Download diagram SVG

How It Works

1. Service Registry (ServiceRegistry): Acts as the Netflix Eureka Server where all microservices register themselves on startup.
2. User Service (UserService): Manages user profiles. When fetching a specific user by ID, it uses a load-balanced RestTemplate (resolving service names via Eureka) to call Rating Service for that user's ratings, and then calls Hotel Service to populate the hotel details for each rating.
3. Hotel Service (HotelService): Handles hotel records (creation, retrieval by ID, and listing all hotels).
4. Rating Service (RatingService): Manages hotel ratings submitted by users and supports querying ratings by user ID or hotel ID.

Tech Stack

• Language: Java 17+
• Framework: Spring Boot 3.x, Spring Web, Spring Data JPA
• Service Discovery: Spring Cloud Netflix Eureka (Server & Client)
• Inter-Service Communication: Spring RestTemplate (@LoadBalanced)
• Database: MySQL
• Build Tool: Maven

Microservices & Default Ports


Service Folder	Application Name	Default Port	Database	Description
ServiceRegistry
	SERVICE-REGISTRY	8761	—	Eureka Discovery Server dashboard & registry
UserService
	USER-SERVICE	8081	MySQL	User CRUD & aggregated user-rating-hotel view
HotelService
	HOTEL-SERVICE	8082	MySQL	Hotel CRUD operations
RatingService
	RATING-SERVICE	8083	MySQL	Rating creation & lookup by user or hotel

(Note: Verify the server.port values in each service's application.properties or application.yml if you have customized them.)

API Endpoints


1. User Service (http://localhost:8081)


HTTP Method	Endpoint	Description
POST
	/users	Create a new user
GET
	/users	Retrieve all users
GET
	/users/{userId}	Retrieve a single user along with their ratings and rated hotel details

Sample Request Body (POST /users):
json
{
  "name": "Amit",
  "email": "amit@example.com",
  "about": "Frequent business traveler"
}
Use code with caution.

2. Hotel Service (http://localhost:8082)


HTTP Method	Endpoint	Description
POST
	/hotels	Add a new hotel
GET
	/hotels	Retrieve all hotels
GET
	/hotels/{hotelId}	Retrieve a specific hotel by ID

Sample Request Body (POST /hotels):
json
{
  "name": "Grand Plaza Hotel",
  "location": "Mumbai",
  "about": "Luxury business and leisure hotel"
}
Use code with caution.

3. Rating Service (http://localhost:8083)


HTTP Method	Endpoint	Description
POST
	/ratings	Submit a new rating for a hotel
GET
	/ratings	Retrieve all ratings
GET
	/ratings/users/{userId}	Retrieve all ratings submitted by a specific user
GET
	/ratings/hotels/{hotelId}	Retrieve all ratings for a specific hotel

Sample Request Body (POST /ratings):
json
{
  "userId": "1",
  "hotelId": "101",
  "rating": 5,
  "feedback": "Excellent hospitality and clean rooms"
}
Use code with caution.

Getting Started


Prerequisites

• JDK 17 or higher
• Maven 3.8+
• MySQL Server running locally

Startup Order

Start the applications in the following sequence so services register properly:
1. Start ServiceRegistry first:bash
cd ServiceRegistry
mvn spring-boot:run
Use code with caution.
Open http://localhost:8761 in your browser to confirm the Eureka Dashboard is running.
2. Start UserService, HotelService, and RatingService:bash
cd UserService && mvn spring-boot:run
cd HotelService && mvn spring-boot:run
cd RatingService && mvn spring-boot:run
Use code with caution.
Refresh http://localhost:8761 to verify that all three services appear under Instances currently registered with Eureka.