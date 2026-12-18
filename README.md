# Data Access Control Management System – Backend API (FSD-25)

A Spring Boot REST API that lets administrators create datasets and assign/revoke dataset access. Users can view only datasets explicitly assigned to them. All users, datasets and access mappings are persisted in MongoDB.

## Tech stack
- Java 21, Spring Boot 3.5.7, Maven
- Spring Security, JWT (JJWT), BCrypt password hashing
- MongoDB Atlas / MongoDB
- Swagger UI (springdoc-openapi)
- Docker (multi-stage image)

## Roles and permissions

| Feature | USER | ADMIN |
|---|---:|---:|
| Register and log in | Yes | Yes, via protected admin registration |
| List datasets | Assigned datasets only | All datasets |
| Read dataset details | Assigned datasets only | All datasets |
| Create/update/delete datasets | No | Yes |
| Assign/revoke dataset access | No | Yes |
| View all access mappings | No | Yes |

**Critical rule:** the backend checks the access-mapping collection when a USER requests a dataset by ID. An unassigned dataset returns HTTP 403. Hiding a dataset in the frontend is not treated as authorization.

## Project structure

```text
data-access-control-management-api/
├── .mvn/wrapper/
├── src/main/java/com/training/datacontrol/
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── model/
│   ├── repository/
│   ├── security/
│   └── service/
├── src/main/resources/application.properties
├── .dockerignore
├── .env.example
├── .gitattributes
├── .gitignore
├── Dockerfile
├── mvnw
├── mvnw.cmd
├── pom.xml
├── PROJECT_PROGRESS.md
└── README.md
```

## MongoDB collections

- `users`: `fullName`, unique `email`, BCrypt `password`, `role`, `createdAt`
- `datasets`: `name`, `description`, `source`, `createdBy`, `createdAt`, `updatedAt`
- `access_mappings`: `userId`, `datasetId`, `assignedBy`, `assignedAt`; unique compound index on `(userId, datasetId)`

## Configure and run locally

Requirements: JDK 21, Maven 3.9+, and a MongoDB Atlas cluster or local MongoDB.

1. Extract the ZIP and open the `data-access-control-management-api` folder in VS Code.
2. Copy `.env.example` to `.env` and fill in your MongoDB URI and secrets.
3. In PowerShell, set environment variables for the current terminal (replace placeholders):

```powershell
$env:MONGODB_URI="mongodb+srv://USERNAME:PASSWORD@CLUSTER/data_access_control_db?retryWrites=true&w=majority"
$env:JWT_SECRET="replace-with-a-random-secret-at-least-32-bytes-long"
$env:ADMIN_REGISTRATION_KEY="your-private-admin-registration-key"
$env:SERVER_PORT="8080"
$env:CORS_ALLOWED_ORIGINS="http://localhost:5173"
mvn spring-boot:run
```

Swagger UI: `http://localhost:8080/swagger-ui.html`  
OpenAPI JSON: `http://localhost:8080/v3/api-docs`  
Health: `http://localhost:8080/actuator/health`
## API & RBAC Verification Report

**Service:** `data-access-control-management-api`  
**Health Check:** `GET /actuator/health` → `200 OK` (`{"status": "UP"}`)  
**Tested Date:** December 18, 2026

### Test Accounts & Sample Resources
* **USER:** `user1@example.com` (`6b25533de9510dcb5227460e`)
* **ADMIN:** `admin1@example.com` (`6b255553e9510dcb5227460f`)
* **Sales Dataset (Assigned & Revoked):** `6b2558c1e9510dcb52274611`
* **Finance Dataset (Restricted, Updated & Deleted):** `6b255a69e9510dcb52274613`

### Endpoint Test Matrix

|# API Endpoints – Data Access Control Management API

**Base URL:** `http://localhost:8080`  
**Swagger UI:** `http://localhost:8080/swagger-ui.html`  
**Auth Type:** Bearer JWT (`Authorization: Bearer <token>`)

## 1. Authentication (`auth-controller`)

| Method | Endpoint | Auth / Header | Status | Description |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Public | `201 Created` | Register a new `USER` account |
| `POST` | `/api/auth/register-admin` | `X-Admin-Registration-Key` header | `201 Created` | Register a new `ADMIN` account |
| `POST` | `/api/auth/login` | Public | `200 OK` | Authenticate and return Bearer JWT token |

## 2. Datasets (`dataset-controller`)

| Method | Endpoint | Role / Auth | Status | Description |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/datasets` | `ADMIN` | `201 Created` | Create a new dataset |
| `GET` | `/api/datasets` | `USER` / `ADMIN` | `200 OK` | List assigned datasets (`USER`) or all datasets (`ADMIN`) |
| `GET` | `/api/datasets/{id}` | `USER` (assigned) / `ADMIN` | `200 OK` / `403 Forbidden` | Get dataset by ID (`403` if unassigned or revoked) |
| `PUT` | `/api/datasets/{id}` | `ADMIN` | `200 OK` | Update dataset details |
| `DELETE` | `/api/datasets/{id}` | `ADMIN` | `204 No Content` | Delete a dataset |

## 3. Access Control (`access-controller`)

| Method | Endpoint | Role / Auth | Status | Description |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/access/assign` | `ADMIN` | `201 Created` | Assign dataset access to a user |
| `GET` | `/api/access` | `ADMIN` | `200 OK` / `403 Forbidden` | View all access mappings (`USER` gets `403`) |
| `GET` | `/api/access/my` | `USER` / `ADMIN` | `200 OK` | View current user's assigned access mappings |
| `DELETE` | `/api/access/revoke` | `ADMIN` | `204 No Content` | Revoke dataset access from a user |

## 4. Health Check (`health-controller`)

| Method | Endpoint | Role / Auth | Status | Description |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/actuator/health` | Public / `ADMIN` | `200 OK` | Check API health status (`{"status": "UP"}`) |



### Summary
All core flows—JWT authentication, dataset CRUD, role-based access enforcement (`200` allowed / `403` blocked), and live permission revocation (`204` followed by `403` and `[]`)—passed verification via Swagger UI.
### Example request bodies

Register USER:
```json
{
  "fullName": "Test User",
  "email": "user@example.com",
  "password": "StrongPassword123"
}
```

Register ADMIN: send the same JSON to `/api/auth/register-admin` with header `X-Admin-Registration-Key` set to your `ADMIN_REGISTRATION_KEY`.

Login:
```json
{
  "email": "user@example.com",
  "password": "StrongPassword123"
}
```

Create dataset:
```json
{
  "name": "Employee Dataset",
  "description": "Employee information dataset",
  "source": "INTERNAL"
}
```

Assign access:
```json
{
  "userId": "USER_MONGODB_ID",
  "datasetId": "DATASET_MONGODB_ID"
}
```

For protected endpoints, click **Authorize** in Swagger and enter `Bearer YOUR_JWT_TOKEN` (or paste the token if Swagger adds the Bearer prefix automatically).

## Docker

Build:
```bash
docker build -t data-access-control-api .
```

Run (PowerShell example):
```powershell
docker run --rm -p 8080:8080 `
  -e MONGODB_URI="YOUR_MONGODB_ATLAS_URI" `
  -e JWT_SECRET="YOUR_LONG_RANDOM_SECRET" `
  -e ADMIN_REGISTRATION_KEY="YOUR_ADMIN_KEY" `
  -e CORS_ALLOWED_ORIGINS="http://localhost:5173" `
  data-access-control-api
```

The Docker image uses a Maven/Java 21 build stage and a non-root Java 21 runtime stage. The application listens on port 8080 by default.

## Git branches included

The repository metadata this  contains:
- `main` – stable project baseline
- `development` – integration branch
- `features` – feature work branch

After extracting, run `git branch` to view them. Use `git switch development` or `git switch features` to change branches.

