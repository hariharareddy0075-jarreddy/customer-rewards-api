# Customer Rewards API

## Overview

Customer Rewards API is a Spring Boot application that calculates reward points for customers based on their purchase transactions.

The application calculates monthly reward points and total reward points for transactions made within the configured reward period (last 3 months by default).

The solution follows a layered architecture and exposes REST APIs to retrieve reward information for individual customers as well as all customers.

## Features

* Calculate reward points per customer
* Monthly reward aggregation
* Total reward points calculation
* RESTful API design
* Global exception handling
* Request validation using Jakarta Validation
* H2 in-memory database
* Unit and integration tests

## Reward Calculation Rules

* No points for amounts up to $50
* 1 point for every dollar spent between $51 and $100
* 2 points for every dollar spent above $100

Examples:

* $25 → 0 points
* $75 → 25 points
* $100 → 50 points
* $120 → 90 points
* $200 → 250 points

## Example

Transaction Amount = $120

Points Calculation:

* First $50 → 0 points
* Next $50 ($51-$100) → 50 points
* Remaining $20 ($101-$120) → 40 points

Total Reward Points = 90

## Architecture

The application follows a layered architecture.

### Controller Layer

Handles incoming REST requests and returns customer reward information.

### Service Layer

Contains business logic for reward calculation, monthly reward aggregation, and total reward computation.

### Repository Layer

Retrieves transaction data from the database using Spring Data JPA.

### Entity Layer

Represents transaction data stored in the database.

### Model Layer

Contains response models returned by the APIs.

### Exception Layer

Handles application-specific exceptions and validation errors globally.

## Package Structure

```text
com.reward.services
│
├── controller
│   └── RewardController.java
│
├── service
│   ├── RewardService.java
│   └── RewardServiceImpl.java
│
├── repository
│   └── TransactionRepository.java
│
├── entity
│   └── Transaction.java
│
├── model
│   ├── MonthlyReward.java
│   └── RewardResponse.java
│
├── exception
│   ├── CustomerNotFoundException.java
│   └── GlobalExceptionHandler.java
│
└── RewardsApplication.java
```

## Technology Stack

* Java 17
* Spring Boot 3.2.5
* Spring Data JPA
* H2 Database
* Maven
* JUnit 5
* Mockito

## Database

The application uses an H2 in-memory database.

Database initialization is done through:

* schema.sql
* data.sql

The sample dataset contains:

* Multiple customers
* Multiple transactions
* Transactions across three months
* Boundary value transactions
* Historical transactions for filtering validation

Customer `206 (LegacyCustomer)` contains a transaction older than the configured reward period and is used to validate filtering logic.

## Implementation Details

* Reward points are calculated for each transaction individually.
* Transactions are filtered based on the configured reward period.
* Monthly rewards are calculated dynamically using transaction dates.
* Months are derived from transaction dates and are not hardcoded.
* Total reward points are calculated by summing monthly reward points.
* Spring Data JPA is used for database access.
* Global exception handling is implemented using `@RestControllerAdvice`.
* Input validation is implemented using Jakarta Bean Validation annotations.
* Unit tests validate reward calculation logic and exception scenarios.
* Integration tests validate REST API endpoints.

## API Endpoints

### Get Rewards for a Specific Customer

```http
GET /api/customers/{customerId}
```

Example:

```text
http://localhost:8080/api/customers/201
```

### Get Rewards for All Customers

```http
GET /api/customers
```

Example:

```text
http://localhost:8080/api/customers
```

## Sample Responses

### Get Rewards for a Specific Customer

Request:

```http id="72sn3g"
GET /api/customers/201
```

Response:

```json id="4hbhp8"
{
  "customerId": 201,
  "customerName": "HariHara",
  "monthlyRewards": [
    {
      "month": "APRIL",
      "points": 140
    },
    {
      "month": "MAY",
      "points": 45
    },
    {
      "month": "JUNE",
      "points": 290
    }
  ],
  "totalPoints": 475
}
```

### Get Rewards for All Customers

Request:

```http id="zqccwq"
GET /api/customers
```

Response:

```json id="8i2qq0"
[
  {
    "customerId": 201,
    "customerName": "HariHara",
    "monthlyRewards": [
      {
        "month": "APRIL",
        "points": 140
      },
      {
        "month": "MAY",
        "points": 45
      },
      {
        "month": "JUNE",
        "points": 290
      }
    ],
    "totalPoints": 475
  },
  {
    "customerId": 202,
    "customerName": "Dileep",
    "monthlyRewards": [
      {
        "month": "APRIL",
        "points": 120
      },
      {
        "month": "MAY",
        "points": 35
      },
      {
        "month": "JUNE",
        "points": 230
      }
    ],
    "totalPoints": 385
  }
]
```

### Customer Not Found

Request:

```http id="x1w1df"
GET /api/customers/9999
```

Response:

```json id="7s9yiz"
{
  "message": "Customer not found with id: 9999"
}
```


## H2 Console

URL:

```text
http://localhost:8080/h2-console
```

Configuration:

* JDBC URL: jdbc:h2:mem:rewardsdb
* Username: sa
* Password: leave blank

## Testing

### Unit Tests

Unit tests cover:

* Reward calculation logic
* Monthly reward aggregation
* Total reward calculation
* Invalid customer scenarios
* Boundary value transactions

### Integration Tests

Integration tests validate:

* Customer reward API
* All customer rewards API
* Exception handling
* Validation scenarios

Run tests:

```bash
mvn test
```

## Build and Run

Build the application:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

## Assumptions

* Reward calculations are based on individual transactions.
* Reward period is configurable and defaults to the last three months.
* Transactions older than the configured reward period are excluded from reward calculations.
* The application uses an H2 in-memory database for demonstration purposes.

## Author

HariHara Reddy
