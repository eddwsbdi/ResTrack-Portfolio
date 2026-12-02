# ResTrack – Research Management REST API

A Spring Boot REST API for managing university research activities, including research projects, staff, funding, project milestones, publications and ethics approvals.

ResTrack uses PostgreSQL for data storage and Docker Compose for running the application and database together.

## Features

- **Research Project Management** – Manage research projects and their details.
- **Staff Management** – Manage staff information, departments and positions.
- **Research Classification** – Manage research areas, categories and project categories.
- **Project Members** – Manage staff members and their roles in research projects.
- **Funding Management** – Manage funding agencies and project funding records.
- **Milestone Management** – Manage project milestones and their statuses.
- **Deliverable Management** – Manage project deliverables and deliverable types.
- **Publication Management** – Manage publications, publication types and project publications.
- **Ethics Approval Management** – Manage ethics approval records.
- **RESTful API** – Provides CRUD operations through HTTP endpoints.
- **Docker Support** – Run the application and PostgreSQL database using Docker Compose.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 3.5.6 | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| PostgreSQL 18.6 | Relational database |
| Maven | Dependency management and build |
| Docker | Application containerisation |
| Docker Compose | Application and database orchestration |

## System Architecture

The application follows a layered architecture:

1. **Controller Layer** – Handles incoming HTTP requests and API responses.
2. **Service Layer** – Contains application business logic.
3. **Repository Layer** – Handles database operations using Spring Data JPA.
4. **Model Layer** – Represents database entities.

The Spring Boot application communicates with PostgreSQL through Hibernate and Spring Data JPA.

## Project Structure

```text
ResTrack/
├── sql/
│   ├── research_create.sql
│   └── research_data.sql
├── src/
│   └── main/
│       ├── java/com/group7/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── model/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           └── application.properties
├── .env.example
├── .gitignore
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

Before running the application, install:

- Docker Desktop
- Git

No separate PostgreSQL installation is required because Docker Compose starts the database container.

### 1. Clone the Repository

```bash
git clone https://github.com/eddwsbdi/ResTrack-Portfolio.git
cd ResTrack-Portfolio
```

Replace `YOUR_REPOSITORY_URL` with your GitHub repository URL.

### 2. Configure Environment Variables

Create your local environment file using the example:

```bash
cp .env.example .env
```

Open `.env` and configure the database credentials:

```env
POSTGRES_DB=researchdb
POSTGRES_USER=eddy
POSTGRES_PASSWORD=your-secure-password
```

Use your own password. Do not commit `.env` to GitHub.

### 3. Build and Start the Application

Run:

```bash
docker compose up --build -d
```

Docker Compose will:

- Build the Spring Boot application.
- Create the PostgreSQL database container.
- Initialise the database using the SQL scripts.
- Wait for PostgreSQL to become healthy.
- Start the Spring Boot application.

### 4. Check the Containers

```bash
docker compose ps
```

Both `restrack-app` and `restrack-db` should be running. The database should report a healthy status.

### 5. Access the REST API

The application runs at:

```text
http://localhost:8081
```

Example endpoint:

```text
http://localhost:8081/api/staff
```

You can access the endpoint using a web browser or an API testing tool such as Postman.

### 6. View Application Logs

```bash
docker compose logs -f app
```

### 7. Stop the Application

```bash
docker compose down
```

To stop the containers and remove the database volume, use:

```bash
docker compose down -v
```

**Warning:** Removing the volume deletes the database data. The SQL initialisation scripts will run again when a new database volume is created.

## REST API Endpoints

The API provides CRUD operations through GET, POST, PUT and DELETE requests.

#### 1. Research Projects — `/api/research-projects`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/research-projects` | Retrieve all research projects |
| GET | `/api/research-projects/{id}` | Retrieve a research project by ID |
| POST | `/api/research-projects` | Add a new research project |
| PUT | `/api/research-projects/{id}` | Update a research project |
| DELETE | `/api/research-projects/{id}` | Delete a research project |

#### 2. Staff — `/api/staff`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/staff` | Retrieve all staff |
| GET | `/api/staff/{staffNo}` | Retrieve staff by staff number |
| POST | `/api/staff` | Add a new staff member |
| PUT | `/api/staff/{staffNo}` | Update a staff member |
| DELETE | `/api/staff/{staffNo}` | Delete a staff member |

#### 3. Grant Types — `/api/grant-types`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/grant-types` | Retrieve all grant types |
| GET | `/api/grant-types/{id}` | Retrieve a grant type by ID |
| POST | `/api/grant-types` | Add a new grant type |
| PUT | `/api/grant-types/{id}` | Update a grant type |
| DELETE | `/api/grant-types/{id}` | Delete a grant type |

#### 4. Research Statuses — `/api/research-statuse`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/research-statuses` | Retrieve all research statuses |
| GET | `/api/research-statuses/{id}` | Retrieve a research status by ID |
| POST | `/api/research-statuses` | Add a new research status |
| PUT | `/api/research-statuses/{id}` | Update a research status |
| DELETE | `/api/research-statuses/{id}` | Delete a research status |

#### 5. Departments — `/api/departments`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/departments` | Retrieve all departments |
| GET | `/api/departments/{id}` | Retrieve a department by ID |
| POST | `/api/departments` | Add a new department |
| PUT | `/api/departments/{id}` | Update a department |
| DELETE | `/api/departments/{id}` | Delete a department |

#### 6. Faculties — `/api/faculties`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/faculties` | Retrieve all faculties |
| GET | `/api/faculties/{id}` | Retrieve a faculty by ID |
| POST | `/api/faculties` | Add a new faculty |
| PUT | `/api/faculties/{id}` | Update a faculty |
| DELETE | `/api/faculties/{id}` | Delete a faculty |

#### 7. Positions — `/api/positions`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/positions` | Retrieve all positions |
| GET | `/api/positions/{id}` | Retrieve a position by ID |
| POST | `/api/positions` | Add a new position |
| PUT | `/api/positions/{id}` | Update a position |
| DELETE | `/api/positions/{id}` | Delete a position |

#### 8. Funding Agencies — `/api/funding-agencies`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/funding-agencies` | Retrieve all funding agencies |
| GET | `/api/funding-agencies/{id}` | Retrieve a funding agency by ID |
| POST | `/api/funding-agencies` | Add a new funding agency |
| PUT | `/api/funding-agencies/{id}` | Update a funding agency |
| DELETE | `/api/funding-agencies/{id}` | Delete a funding agency |


#### 9. Research Areas — `/api/research-areas`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/research-areas` | Retrieve all research areas |
| GET | `/api/research-areas/{id}` | Retrieve a research area by ID |
| POST | `/api/research-areas` | Add a new research area |
| PUT | `/api/research-areas/{id}` | Update a research area |
| DELETE | `/api/research-areas/{id}` | Delete a research area |

#### 10. Research Categories — `/api/research-categories`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/research-categories` | Retrieve all research categories |
| GET | `/api/research-categories/{id}` | Retrieve a research category by ID |
| POST | `/api/research-categories` | Add a new research category |
| PUT | `/api/research-categories/{id}` | Update a research category |
| DELETE | `/api/research-categories/{id}` | Delete a research category |

#### 11. Project Categories — `/api/project-categories`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-categories` | Retrieve all project categories |
| GET | `/api/project-categories/{id}` | Retrieve a project category by ID |
| POST | `/api/project-categories` | Add a new project category |
| PUT | `/api/project-categories/{id}` | Update a project category |
| DELETE | `/api/project-categories/{id}` | Delete a project category |

#### 12. Project Members — `/api/project-members`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-members` | Retrieve all project members |
| GET | `/api/project-members/{id}` | Retrieve a project member by ID |
| POST | `/api/project-members` | Add a new project member |
| PUT | `/api/project-members/{id}` | Update a project member |
| DELETE | `/api/project-members/{id}` | Delete a project member |

#### 13. Project Roles — `/api/project-roles`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-roles` | Retrieve all project roles |
| GET | `/api/project-roles/{id}` | Retrieve a project role by ID |
| POST | `/api/project-roles` | Add a new project role |
| PUT | `/api/project-roles/{id}` | Update a project role |
| DELETE | `/api/project-roles/{id}` | Delete a project role |

#### 14. Project Funding — `/api/project-funding`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-funding` | Retrieve all project funding records |
| GET | `/api/project-funding/{id}` | Retrieve project funding by ID |
| POST | `/api/project-funding` | Add a new project funding record |
| PUT | `/api/project-funding/{id}` | Update a project funding record |
| DELETE | `/api/project-funding/{id}` | Delete a project funding record |

#### 15. Project Milestones — `/api/project-milestones`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-milestones` | Retrieve all project milestones |
| GET | `/api/project-milestones/{id}` | Retrieve a project milestone by ID |
| POST | `/api/project-milestones` | Add a new project milestone |
| PUT | `/api/project-milestones/{id}` | Update a project milestone |
| DELETE | `/api/project-milestones/{id}` | Delete a project milestone |

#### 16. Milestone Statuses — `/api/milestone-statuses`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/milestone-statuses` | Retrieve all milestone statuses |
| GET | `/api/milestone-statuses/{id}` | Retrieve a milestone status by ID |
| POST | `/api/milestone-statuses` | Add a new milestone status |
| PUT | `/api/milestone-statuses/{id}` | Update a milestone status |
| DELETE | `/api/milestone-statuses/{id}` | Delete a milestone status |

#### 17. Deliverable Types — `/api/deliverable-types`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/deliverable-types` | Retrieve all deliverable types |
| GET | `/api/deliverable-types/{id}` | Retrieve a deliverable type by ID |
| POST | `/api/deliverable-types` | Add a new deliverable type |
| PUT | `/api/deliverable-types/{id}` | Update a deliverable type |
| DELETE | `/api/deliverable-types/{id}` | Delete a deliverable type |

#### 18. Project Deliverables — `/api/project-deliverables`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-deliverables` | Retrieve all project deliverables |
| GET | `/api/project-deliverables/{id}` | Retrieve a project deliverable by ID |
| POST | `/api/project-deliverables` | Add a new project deliverable |
| PUT | `/api/project-deliverables/{id}` | Update a project deliverable |
| DELETE | `/api/project-deliverables/{id}` | Delete a project deliverable |

#### 19. Publication Types — `/api/publication-types`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/publication-types` | Retrieve all publication types |
| GET | `/api/publication-types/{id}` | Retrieve a publication type by ID |
| POST | `/api/publication-types` | Add a new publication type |
| PUT | `/api/publication-types/{id}` | Update a publication type |
| DELETE | `/api/publication-types/{id}` | Delete a publication type |

#### 20. Publications — `/api/publications`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/publications` | Retrieve all publications |
| GET | `/api/publications/{id}` | Retrieve a publication by ID |
| POST | `/api/publications` | Add a new publication |
| PUT | `/api/publications/{id}` | Update a publication |
| DELETE | `/api/publications/{id}` | Delete a publication |

#### 21. Project Publications — `/api/project-publications`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-publications` | Retrieve all project publication records |
| GET | `/api/project-publications/{id}` | Retrieve a project publication by ID |
| POST | `/api/project-publications` | Add a new project publication record |
| PUT | `/api/project-publications/{id}` | Update a project publication record |
| DELETE | `/api/project-publications/{id}` | Delete a project publication record |

#### 22. Project Research Areas — `/api/project-research-areas`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/project-research-areas` | Retrieve all project research areas |
| GET | `/api/project-research-areas/{id}` | Retrieve a project research area by ID |
| POST | `/api/project-research-areas` | Add a new project research area |
| PUT | `/api/project-research-areas/{id}` | Update a project research area |
| DELETE | `/api/project-research-areas/{id}` | Delete a project research area |

#### 23. Ethics Approvals — `/api/ethics-approvals`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/ethics-approvals` | Retrieve all ethics approvals |
| GET | `/api/ethics-approvals/{id}` | Retrieve an ethics approval by ID |
| POST | `/api/ethics-approvals` | Add a new ethics approval |
| PUT | `/api/ethics-approvals/{id}` | Update an ethics approval |
| DELETE | `/api/ethics-approvals/{id}` | Delete an ethics approval |


```text
/api/project-members/{researchId}/{staffId}/{roleId}
```

Refer to the individual controller classes for the exact request and response structures.

## Example Result/Output

### 1. Research Projects
Base URL: `http://localhost:8080/api/research-projects`
#### i. GET 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 41 02 PM" src="https://github.com/user-attachments/assets/dd9de69e-3dd3-4f9f-aed7-31ffb4909239" />

#### ii. GET {id}	
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 45 25 PM" src="https://github.com/user-attachments/assets/f643f2e7-d678-42fb-9de6-48d34f09d8b4" />

#### iii. POST 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 41 38 PM" src="https://github.com/user-attachments/assets/c9f09db9-f8e7-45a7-8080-9403289c7dee" />

#### iv. PUT 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 42 36 PM" src="https://github.com/user-attachments/assets/47fdf1a4-89ec-4c12-83bb-b4ec00a790c7" />

#### v. DELETE 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 43 00 PM" src="https://github.com/user-attachments/assets/1a3e068d-577b-4111-bd93-be5808153bc9" />

### 2. Staff
Base URL: `http://localhost:8080/api/staff`

#### i. GET 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 49 35 PM" src="https://github.com/user-attachments/assets/c97d7cb5-eb26-4cd6-ac72-2af2e08ef56a" />

#### ii. GET {id}	
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 49 48 PM" src="https://github.com/user-attachments/assets/fe30f003-55e1-47ab-9fab-b8bf93c3a55d" />

#### iii. POST 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 50 00 PM" src="https://github.com/user-attachments/assets/968d34f3-fa2f-43d7-8da8-c531ad5cccac" />

#### iv. PUT 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 52 15 PM" src="https://github.com/user-attachments/assets/621f274c-41d9-49b4-bb13-90ffe4bb6c81" />

#### v. DELETE 
<img width="1470" height="956" alt="Screenshot 2026-11-13 at 10 52 22 PM" src="https://github.com/user-attachments/assets/6ed77879-466c-4960-a0ef-5784e4abf0b8" />

## Database

The project uses PostgreSQL with two SQL scripts:

- `research_create.sql` – Creates the database tables.
- `research_data.sql` – Inserts the initial sample data.

Hibernate is configured with `ddl-auto=validate` to check that the database schema matches the application's entity mappings.

## Future Improvements

- Develop a frontend interface using Angular.
- Add authentication and role-based access control.
- Improve API documentation using OpenAPI/Swagger.
- Add automated integration tests.
- Deploy the application to a cloud hosting platform.

## Author

**Eddy**

Software Engineering Student

