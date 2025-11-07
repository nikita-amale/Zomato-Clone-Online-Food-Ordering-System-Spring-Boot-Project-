# Zomato-like Backend (Spring Boot + Hibernate) + Simple Frontend

This is a starter project (Maven) for a simplified Zomato-like application:
- Java 17, Spring Boot 3.x, Spring Data JPA (Hibernate)
- H2 in-memory DB by default
- Simple static frontend (HTML/CSS/JS) served from `src/main/resources/static`

How to run:
1. Import as Maven project in Eclipse (File → Import → Existing Maven Projects → point to this folder).
2. Run `com.example.zomato.ZomatoApplication` as a Java Application (or use `mvn spring-boot:run`).
3. Open http://localhost:8080 in your browser to see the simple frontend.
4. H2 console: http://localhost:8080/h2-console

Notes:
- Passwords are stored in plain text for demo only — do NOT use in production.
- Suggested next steps: add JWT auth, use MySQL, add unit tests.
