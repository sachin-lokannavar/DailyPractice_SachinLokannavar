
# Task Management User Microservice (Spring Boot)

This is a minimal working Spring Boot application implementing the **User Microservice** for a Task Management System.

Features:
- Register & Login with JWT
- Role based endpoints:
  - TEAM_LEAD: create/update/delete/allocate tasks, list all tasks
  - SD: view assigned tasks, partial update of task status
- H2 in-memory database for easy testing
- Endpoints under `/api/user`

How to run in Eclipse:
1. Import the project as an **Existing Maven Project**.
2. Run `TaskManagementApplication` as a Java application.
3. Use Postman or curl to test endpoints. H2 console available at `/h2-console`.

Example Register:
POST /api/user/register
{
  "username":"lead1",
  "password":"pass",
  "role":"TEAM_LEAD"
}

Example Login:
POST /api/user/login
{
  "username":"lead1",
  "password":"pass"
}

The login response returns `{ token, role }`. For protected routes send header:
Authorization: Bearer <token>

