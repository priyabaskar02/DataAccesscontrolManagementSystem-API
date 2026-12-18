# Project Progress – FSD-25 Backend

## Included
- [x] Spring Boot 3.5.7 / Java 21 Maven project
- [x] MongoDB repositories and persistent collections
- [x] USER and ADMIN roles
- [x] BCrypt password hashing
- [x] JWT login and request authentication filter
- [x] Admin registration protected by a registration key
- [x] ADMIN dataset create, update and delete
- [x] USER dataset listing restricted to assigned datasets
- [x] Backend check blocks direct access to unassigned dataset IDs
- [x] ADMIN access assign/revoke and mapping list
- [x] Swagger/OpenAPI configuration
- [x] Multi-stage Dockerfile and Docker ignore file
- [x] Git branches: main, development, features

## Before deployment
- [ ] Set production MongoDB URI and strong JWT/admin registration secrets
- [ ] Configure MongoDB Atlas Network Access for deployment provider
- [ ] Build and run with Docker in your target environment
- [ ] Test USER access to an assigned dataset (expect 200)
- [ ] Test USER access to an unassigned dataset (expect 403)
- [ ] Test USER attempts to create a dataset (expect 403)
- [ ] Verify deployment health endpoint

## Important
The build was not executed in the generation environment because Maven is not installed there. Run `mvn clean package` or `docker build -t data-access-control-api .` on a machine with Maven/Docker access to verify the dependency download and compilation.
