# API endpoints

All endpoints except registration and login require a JWT bearer token.

| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register as USER |
| POST | `/api/auth/login` | Public | Login and receive JWT |
| GET | `/api/datasets` | USER, ADMIN | USER sees assigned only; ADMIN sees all |
| GET | `/api/datasets/{id}` | USER, ADMIN | Read dataset if authorized |
| POST | `/api/datasets` | ADMIN | Create dataset |
| PUT | `/api/datasets/{id}` | ADMIN | Update dataset metadata |
| DELETE | `/api/datasets/{id}` | ADMIN | Delete dataset and its mappings |
| POST | `/api/access/assign` | ADMIN | Assign dataset to USER |
| DELETE | `/api/access/{userId}/{datasetId}` | ADMIN | Revoke access |
| GET | `/api/access` | ADMIN | View all access mappings |

### Example error behaviour
A logged-in USER requesting an unassigned dataset receives HTTP `403 Forbidden`. A missing dataset or user receives `404 Not Found`.
