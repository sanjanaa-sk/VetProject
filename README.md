# VetHospital

A veterinary hospital management website with a Spring Boot backend and HTML, CSS, and JavaScript frontend.

## Features

- Admin, doctor, and animal owner pages
- Animal and owner management
- Appointment booking and management
- Medical records and vaccinations
- Billing pages
- Session-based sign-in

## Project folders

- `backend/` — Spring Boot REST API and MySQL persistence
- `frontend/` — static website pages

## Requirements

- A JDK version supported by the Java version configured in `backend/pom.xml`
- MySQL Server
- Maven (or the included Maven wrapper)

## Run locally

1. Create a MySQL database for the project.
2. Copy `backend/src/main/resources/application-example.properties` to `backend/src/main/resources/application-local.properties`.
3. Set the database URL, username, and password in your local `application-local.properties`. This file is ignored by Git.
4. From the `backend` folder, run `mvnw.cmd spring-boot:run` on Windows (or `./mvnw spring-boot:run` on macOS/Linux).
5. Open `frontend/index.html` with a local static web server.

The local `application-local.properties` is intentionally excluded from Git so database credentials are not published. Do not commit real passwords, API keys, or personal/medical data.

## API

The backend API uses port `8080` by default. Frontend API requests target the local backend during development and use the website's own address after deployment.

## Deployment

The Dockerfile packages the frontend into the Spring Boot application so the website and API use one address. For deployment, configure `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` in the hosting provider. Never commit real database credentials or personal/medical data.
