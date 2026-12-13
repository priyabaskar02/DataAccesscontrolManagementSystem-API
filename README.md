# Data Access Control Management System (FSD-25)

A Spring Boot REST API for managing datasets and controlling which users can access them. It follows the supplied FSD-25 brief: JWT authentication, USER/ADMIN roles, persistent MongoDB storage, and backend enforcement that users can read only datasets explicitly assigned to them.

## Technology
- Java 17
- Spring Boot 3.4.5, Spring Web, Spring Security, Spring Data MongoDB
- MongoDB
- JWT (JJWT) and BCrypt password hashing
- Maven

## Folder structure
- `1.main/` — Maven entry point, application bootstrap and shared configuration.
- `2.deployment/development/` — Dockerfile, Docker Compose and environment template.
- `3.feature/` — authentication, dataset, access-control feature source code, API notes and Postman collection.

## Run locally
1. Install JDK 17+, Maven 3.9+ and MongoDB 7+.
2. Start MongoDB locally (default URI: `mongodb://localhost:27017/data_access_control`).
3. Open a terminal in the project root and run:
   ```bash
   mvn -f 1.main/pom.xml spring-boot:run
   ```
4. API base URL: `http://localhost:8080`.
5. The first startup creates an ADMIN using `ADMIN_NAME`, `ADMIN_EMAIL` and `ADMIN_PASSWORD` environment variables. Defaults are for local development only; change them before use.

## Run with Docker Compose
1. Copy `2.deployment/development/.env.example` to `2.deployment/development/.env` and replace the secret and admin password.
2. From the project root run:
   ```bash
   docker compose --env-file 2.deployment/development/.env -f 2.deployment/development/docker-compose.yml up --build
   ```
3. API base URL: `http://localhost:8080`.

## Authentication flow
1. Register through `POST /api/auth/register`. Public registration always creates the `USER` role.
2. Sign in through `POST /api/auth/login` and copy the returned token.
3. Send `Authorization: Bearer <token>` on protected endpoints.
4. Sign in with the environment-configured administrator account to create datasets and assign access.

## Core authorization rule
The backend does not trust client-side filtering. A USER's dataset list is resolved from MongoDB access mappings, and every dataset detail request independently checks the mapping. An unassigned dataset request is rejected with HTTP 403.

## API and data model
See `3.feature/API-ENDPOINTS.md` and import `3.feature/Data-Access-Control.postman_collection.json` into Postman.

MongoDB collections:
- `users`
- `datasets`
- `access_mappings` (unique userId + datasetId pair)

## Configuration
Set `MONGODB_URI`, `JWT_SECRET`, `JWT_EXPIRATION_MS`, `ADMIN_NAME`, `ADMIN_EMAIL`, `ADMIN_PASSWORD` and `CORS_ALLOWED_ORIGINS` as environment variables. Never commit real credentials or `.env` files.

## Before submission
- Change all development secrets and default admin credentials.
- Test both roles, including a USER attempting to fetch a dataset that has not been assigned.
- Connect your frontend to this API and configure the deployed frontend origin in `CORS_ALLOWED_ORIGINS`.
- Add your actual deployment URLs after deployment; none are claimed by this starter backend.
