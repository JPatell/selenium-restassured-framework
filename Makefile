.PHONY: help install clean test test-api test-ui test-smoke report docker-up docker-down docker-test

help:
	@echo "Available targets:"
	@echo "  install      - Install dependencies"
	@echo "  test         - Run all tests"
	@echo "  test-api     - Run API tests"
	@echo "  test-ui      - Run UI tests"
	@echo "  test-smoke   - Run smoke tests"
	@echo "  report       - Generate Allure report"
	@echo "  docker-up    - Start Selenium Grid"
	@echo "  docker-down  - Stop Selenium Grid"
	@echo "  docker-test  - Run tests in Docker"

install:
	mvn clean install -DskipTests

clean:
	mvn clean

test:
	mvn test -DsuiteFile=src/test/resources/testng.xml

test-api:
	mvn test -P api

test-ui:
	mvn test -P ui

test-smoke:
	mvn test -P smoke

report:
	mvn allure:serve

docker-up:
	docker-compose up -d selenium-hub chrome firefox
	@sleep 10
	@echo "Grid ready at http://localhost:4444"

docker-down:
	docker-compose down

docker-test:
	docker-compose up --build test-runner
