🍽️ Zomato-like Application (Spring Boot + Hibernate + Simple Frontend)

A simplified Zomato-like application built using Java 17, Spring Boot 3.x, Spring Data JPA (Hibernate), and H2 Database.
Includes a very simple static HTML/CSS/JavaScript frontend served directly from Spring Boot.

This project is perfect for learning or demonstrating backend + frontend integration, REST APIs, and basic food-ordering workflows.

🚀 Technologies Used
Backend

Java 17

Spring Boot 3.x

Spring Web

Spring Data JPA (Hibernate)

H2 In-Memory Database

Maven

Frontend

Vanilla HTML

CSS

JavaScript

Served from: src/main/resources/static

📦 Project Structure
zomato-app/
│── src/
│   ├── main/
│   │   ├── java/com/example/zomato/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── entity/
│   │   │   └── ZomatoApplication.java
│   │   ├── resources/
│   │   │   ├── static/   (simple HTML/CSS/JS)
│   │   │   └── application.properties
│── pom.xml
│── README.md

▶️ How to Run the Project
1. Import into Eclipse

Open Eclipse

Go to File → Import

Choose Existing Maven Projects

Select the project root folder

Finish import

2. Run Application

You can run in two ways:

Option A – Eclipse

Right-click on ZomatoApplication

Select Run As → Java Application

Option B – Terminal
mvn spring-boot:run

🌐 Access the Application
Feature	URL
Simple Frontend	http://localhost:8080

H2 Database Console	http://localhost:8080/h2-console
H2 Console Credentials
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (empty)

⚠️ Important Notes

Passwords are stored in plain text – only for demo purposes.
🚫 Do not use this approach in production.

✅ Suggested Next Steps (Improvements)

To make the project more realistic:

🔐 1. Add JWT Authentication

Secure user login

Protect APIs

Add token validation filters

🗄️ 2. Replace H2 with MySQL / PostgreSQL

Update application.properties and add DB credentials.

🧪 3. Add Unit Tests

Service layer tests using JUnit

Controller tests using MockMVC

🛒 4. Add More Features

Restaurant listing

Menu items

Cart

Order placement

Payment simulation

🤝 Contribution

Feel free to fork this project and enhance it.
Contributions are welcome!

📄 License

This project is for educational and demo purposes only.
