# QTrip Automation Framework
## Overview
QTrip is an end-to-end test automation framework developed for testing the QTrip travel application. The framework automates critical user journeys such as registration, login, city search, adventure booking, reservation management, and filter validation.

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Gradle
- Apache POI
- Page Object Model (POM)
- Git & GitHub

## Framework Design
The project follows the Page Object Model (POM) design pattern to improve code reusability, maintainability, and readability.

## Project Structure
src
 ├── test
 │   ├── java
 │   │   ├── qtriptest.pages
 │   │   ├── qtriptest.tests
 │   │   ├── qtriptest.DP
 │   │   └── qtriptest.DriverSingleton
 │   └── resources
 │       └── DatasetsforQTrip.xlsx

## Test Scenarios Covered
### TestCase01
- User Registration
- User Login
- User Logout
### TestCase02
- Search City
- Navigate to Adventures Page
- Apply Duration Filter
- Apply Category Filter
- Verify Filtered Results
- Clear Filters
### TestCase03
- User Login
- Search Adventure
- Book Adventure
- Verify Reservation
- Cancel Reservation
### TestCase04
- Multiple Adventure Reservations
- Reservation History Validation
- Reliability Testing

## Features
- Data-Driven Testing using Excel
- Reusable Page Objects
- Explicit Waits for Synchronization
- Cross-browser ready design
- Scalable and Maintainable Framework

## How to Run
- Clone Repository: git clone <repository-url>
- Navigate to Project: cd QTrip-Automation-Framework
- Execute Tests: gradle clean test
- Generate Reports: gradle test

## Learning Outcomes
- Selenium WebDriver Automation
- TestNG Framework
- Data Driven Testing
- Page Object Model Design Pattern
- Test Automation Best Practices
- Git Version Control
