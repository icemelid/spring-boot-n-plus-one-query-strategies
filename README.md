# Spring Boot N+1 Query Strategies

A practical Spring Boot project demonstrating different strategies to solve the **N+1 query problem** in Hibernate and Spring Data JPA.

## Technologies

- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- Hibernate
- H2 Database
- Maven

## Implemented Strategies

1. **N+1 Baseline** – Demonstrates the N+1 query problem with lazy-loaded associations.
2. **JOIN FETCH** – Fetches associated entities using JPQL.
3. **EntityGraph** – Defines fetch plans using JPA EntityGraphs.
4. **@BatchSize** – Reduces additional queries by loading collections in batches.
5. **DTO Projections** – Retrieves only the required data using JPQL constructor expressions.

## Query Comparison

| Strategy | SQL Statements |
|---|---:|
| N+1 Baseline | 6 |
| JOIN FETCH | 1 |
| EntityGraph | 1 |
| @BatchSize | 2 |
| DTO Projection | 1 |

*Measurements based on a test dataset of 5 customers and 15 orders.*

## Running the Application

```bash
./mvnw spring-boot:run
```

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

## API Endpoints

- `GET /api/n-plus-one/baseline`
- `GET /api/n-plus-one/join-fetch`
- `GET /api/n-plus-one/entity-graph`
- `GET /api/n-plus-one/batch-size`
- `GET /api/n-plus-one/dto-projection`

Each endpoint executes one strategy and returns the number of prepared SQL statements.

## Purpose

This project explores practical Hibernate fetching strategies, SQL query optimization, and performance considerations in Spring Boot applications.

More detailed documentation and SQL analysis will be added.