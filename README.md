# Weather Notifier (Spring Boot)

A simple Spring Boot web application (backend + Thymeleaf frontend) that:
- Stores weather alerts in an embedded H2 database.
- Periodically (every 5 minutes) checks current temperature via OpenWeatherMap API and logs alerts to console.
- Provides a small web UI to add/toggle alerts.
- Exposes a REST endpoint `/api/weather/{city}` that fetches live weather.

## Requirements
- Java 17+ (JDK)
- Maven
- (Optional) VS Code with Java extensions for convenient editing

## Setup & Run

1. Unzip the project and open it in VS Code (or terminal).
2. Add your OpenWeatherMap API key:
   - Edit `src/main/resources/application.properties` and set `openweathermap.apikey=YOUR_KEY`
   - Or set environment variable: `OPENWEATHERMAP_APIKEY` (not wired automatically; prefer properties file)
3. Build and run:
   ```bash
   mvn clean package
   mvn spring-boot:run
   ```
   Or run the generated jar:
   ```bash
   java -jar target/weather-notifier-0.0.1-SNAPSHOT.jar
   ```

4. Open browser:
   - App UI: http://localhost:8080/alerts
   - H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:weathernotifierdb`, user `sa`, no password)

## Notes & Next steps
- The scheduler uses OpenWeatherMap and **requires** an API key. Get one at https://openweathermap.org/.
- Notifications are currently printed to the application console. You can extend to email, SMS, or push notifications.
- To change check frequency, edit `@Scheduled` fixedRate in `AlertChecker.java`.

Enjoy! — Generated on 2025-11-08T06:44:24.152230 UTC
