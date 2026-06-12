# Customer Rewards API

## Overview

Customer Rewards API is a Spring Boot application that calculates reward points for customers based on their purchase transactions.

The application calculates monthly reward points and total reward points for transactions made within the last 3 months.

## Reward Calculation Rules

* No points for amounts up to $50
* 1 point for every dollar spent between $51 and $100
* 2 points for every dollar spent above $100

Amount | Points
------ | ------
$25    | 0
$75    | 25
$100   | 50
$120   | 90
$200   | 250

## Technology Stack

* Java 17
* Spring Boot 3.2.5
* Spring Data JPA
* H2 Database
* Maven
* JUnit 5
* Mockito

## API Endpoints

### Get rewards for a customer

GET /api/customers/{customerId}

Example:

http://localhost:8080/api/customers/201

### Get rewards for all customers

GET /api/customers

Example:

http://localhost:8080/api/customers

## Database

The application uses an H2 in-memory database.

Database initialization is done through:

* schema.sql
* data.sql

## Build and Run

Build:

mvn clean install

Run:

mvn spring-boot:run

## Run Tests

mvn test


