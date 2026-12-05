
# First Java CRUD – REST API Extension

## Student Information

- Name: Eyup Yahya Suzen
- Student ID: 73841
- Course: Team Project – IT

## Project Description

This project extends the original Java CRUD application with a REST API using Spring Boot. The application provides customer management functionality, including creating, reading, updating, deleting and filtering customers.

The Vaadin graphical user interface and the REST API use the same H2 in-memory database.

## Technologies

- Java 21 (tested with JDK 25)
- Spring Boot
- Spring Data JPA
- Vaadin
- H2 Database
- Maven
- Git and GitHub

## How to Run

Clone the repository:

```bash
git clone https://github.com/vistula-team-project-73841/First-Java-CRUD-REST.git
cd First-Java-CRUD-REST/crudweb
```

Run the application:

```bash
bash mvnw spring-boot:run
```

Open the graphical interface:

http://localhost:8080

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/customers | Get all customers |
| GET | /api/customers/{id} | Get customer by ID |
| POST | /api/customers | Create a customer |
| PUT | /api/customers/{id} | Update a customer |
| DELETE | /api/customers/{id} | Delete a customer |
| GET | /api/customers?name=John | Filter customers |
| GET | /api/info | Application information |
| GET | /api/customers/statistics | Customer statistics |

## HTTP Status Codes

- 200 OK
- 201 Created
- 204 No Content
- 400 Bad Request
- 404 Not Found

## Example API Requests

Get all customers:

```bash
curl -i http://localhost:8080/api/customers
```

Create a customer:

```bash
curl -i -X POST http://localhost:8080/api/customers \
-H "Content-Type: application/json" \
-d '{"firstName":"John","lastName":"Smith"}'
```

Get customer by ID:

```bash
curl -i http://localhost:8080/api/customers/1
```

Update a customer:

```bash
curl -i -X PUT http://localhost:8080/api/customers/1 \
-H "Content-Type: application/json" \
-d '{"firstName":"John","lastName":"Brown"}'
```

Filter customers:

```bash
curl -i "http://localhost:8080/api/customers?name=John"
```

Delete a customer:

```bash
curl -i -X DELETE http://localhost:8080/api/customers/1
```

Application information:

```bash
curl -i http://localhost:8080/api/info
```

Customer statistics:

```bash
curl -i http://localhost:8080/api/customers/statistics
```

Example statistics response:

```json
{
    "totalCustomers": 1,
    "contributorStudentId": "74149"
}
```

The total number of customers is calculated dynamically from the database.

## Team Collaboration

Partner: Saliha Zeynep Cire (74149)

Both students implemented a statistics endpoint in their partner's repository through GitHub Pull Requests.

Merged Pull Requests:

- https://github.com/vistula-team-project-73841/First-Java-CRUD-REST/pull/1
- https://github.com/vistula-team-project-74149/First-Java-CRUD-REST/pull/1

## Testing and Documentation

The `doc` directory contains screenshots of application startup, REST API operations, error responses and customer statistics.

## Database

The application uses an H2 in-memory database. Customer data is reset when the application restarts.
