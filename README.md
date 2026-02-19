# Selenium RestAssured Test Framework

![API Tests](https://github.com/JPatell/selenium-restassured-framework/actions/workflows/api-tests.yml/badge.svg)
![UI Tests](https://github.com/JPatell/selenium-restassured-framework/actions/workflows/ui-tests.yml/badge.svg)

Enterprise-grade test automation framework with **Selenium WebDriver** for UI testing and **RestAssured** for API testing.

## Tech Stack

- Java 17
- Selenium 4.18
- RestAssured 5.4
- TestNG 7.9
- Allure Reporting
- Docker + Selenium Grid

## Quick Start

```bash
# Install dependencies
mvn clean install -DskipTests

# Run all tests
mvn test

# Run API tests
mvn test -P api

# Run UI tests
mvn test -P ui

# Generate Allure report
mvn allure:serve
```

## Docker

```bash
# Start Selenium Grid
docker-compose up -d selenium-hub chrome firefox

# Run tests against Grid
mvn test -Duse.grid=true -Dgrid.url=http://localhost:4444/wd/hub

# Stop Grid
docker-compose down
```

## Project Structure

```
src/
├── main/java/com/framework/
│   ├── api/          # REST API clients, models, specs
│   ├── ui/           # Page Objects, WebDriver
│   ├── config/       # Configuration (Owner library)
│   └── utils/        # Utilities
└── test/
    ├── java/com/tests/
    │   ├── api/      # API tests
    │   ├── ui/       # UI tests
    │   └── integration/  # Hybrid tests
    └── resources/
        ├── config/   # Environment configs
        ├── schemas/  # JSON schemas
        └── *.xml     # TestNG suites
```

## Configuration

Edit `src/test/resources/config/default.properties`:

```properties
browser=chrome
headless=false
ui.base.url=https://the-internet.herokuapp.com
api.base.url=https://reqres.in
```

## Author

Jay Patel - [@JPatell](https://github.com/JPatell)
