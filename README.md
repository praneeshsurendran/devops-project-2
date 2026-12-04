# Ultimate CI/CD with Java

A small Spring Boot web application with a welcome page and a live current-time widget.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

## Run

```bash
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The page requests the server time from `GET /api/time` once per second and displays it in the browser's local time zone.

Set the listening port with the `PORT` environment variable. If it is not set, the app uses port `8080`:

```bash
PORT=9090 mvn spring-boot:run
```

Then open [http://localhost:9090](http://localhost:9090).

## Structure

```text
src/main/java/com/ultimatecicd/
├── UltimateCicdApplication.java
├── controller/
│   ├── HomeController.java
│   └── TimeController.java
├── dto/
│   └── CurrentTimeResponse.java
└── service/
    └── TimeService.java

src/main/resources/
├── static/
│   ├── css/styles.css
│   └── js/clock.js
└── templates/index.html
```

The MVC controller serves the Thymeleaf page, the REST controller exposes the time API, and the service provides the current timestamp.
