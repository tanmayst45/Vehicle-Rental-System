# Vehicle Rental System (Java OOP Mini Project)

A web application to rent Cars, Jeeps and Bikes.
Built with Java 17, Spring Boot, JPA/Hibernate, MySQL (or H2) and plain HTML/CSS/JS.

## OOP concepts used
| Concept | Where |
|---|---|
| Abstraction | `Rentable` interface, abstract class `Vehicle` |
| Encapsulation | private fields + getters/setters (with validation) in `Vehicle`, `Rental` |
| Inheritance | `Car`, `Jeep`, `Bike` extend `Vehicle` |
| Polymorphism | `calculateRent()` / `getType()` overridden in each subclass |
| Factory pattern | `VehicleFactory` |

## Run
1. Install JDK 17+ and Maven.
2. Set your MySQL password in `src/main/resources/application.properties`
   (or skip MySQL and use H2 below).
3. `mvn spring-boot:run`
   - H2 instead of MySQL: `mvn spring-boot:run -Dspring-boot.run.profiles=h2`
4. Open http://localhost:8080

## Exception handling
- `exception/RentalSystemException` – abstract base of custom exceptions (inheritance)
  - `ResourceNotFoundException` (404), `InvalidInputException` (400),
    `VehicleNotAvailableException` (409), `DuplicateResourceException` (409)
- `exception/GlobalExceptionHandler` – `@RestControllerAdvice` that turns every exception
  (custom, malformed JSON, DB down, unexpected) into a clean JSON `ErrorResponse`
- Services validate input and throw these exceptions; `@Transactional` rolls back on failure
- The frontend shows the `message` from the error response to the user
