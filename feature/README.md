# Feature implementation

Java feature source code is under `src/main/java/com/example/datacontrol/` and is added to the Maven build by `1.main/pom.xml`.

- `controller/` — REST endpoints.
- `dto/` — validated request and response objects.
- `exception/` — API error handling and domain exceptions.
- `model/` — MongoDB documents and roles.
- `repository/` — MongoDB repositories.
- `security/` — JWT token handling and authenticated-user loading.
- `service/` — authentication, dataset and access-assignment business rules.


## 1. Authentication and roles
- `POST /api/auth/register` creates a USER account. The client cannot choose a role.
- `POST /api/auth/login` returns a signed JWT.
- The administrator account is bootstrapped from environment variables on first startup.
- All other API routes require `Authorization: Bearer <token>`.

## 2. Dataset management
- ADMIN can create, update, delete and list all datasets.
- USER receives only datasets found through their access mappings.
- A dataset detail request checks the mapping again on the backend.

## 3. Access assignment
- ADMIN can assign or revoke a dataset for a USER.
- Duplicate assignments are rejected.
- Access mappings store user ID, dataset ID, assigning administrator and timestamp.

## Database collections
- `users`: name, email, BCrypt password hash, role, createdAt.
- `datasets`: name, description, source, createdBy, createdAt, updatedAt.
- `access_mappings`: userId, datasetId, assignedBy, assignedAt; unique user/dataset pair.

## Security note
Never rely on frontend filtering. The API checks authorization before returning a dataset. Do not commit `.env` or production secrets.
