# E-Commerce Automation Framework
A robust and scalable UI automation framework built using Selenium, Java, Cucumber, and TestNG.  
This framework follows industry best practices including Page Object Model (POM), reusable utilities, and explicit wait strategies.
## Tech Stack
- Java
- Selenium
- Cucumber
- TestNG
- Maven

## Framework Design
- Page Object Model
- Reusable Utilities
- Explicit Waits
- Git Integrated

- ## Framework Architecture

src
│
├── main
│ ├── java
│ │ ├── pages (Page Object classes)
│ │ ├── utils (Reusable utilities - waits, elements)
│ │ └── driver (Driver management)
│
├── test
│ ├── java
│ │ ├── stepdefinitions (Cucumber step definitions)
│ │ └── runners (Test runners)
│ └── resources
│ └── features (Feature files)
│
└── pom.xml

## Key Features

- Dynamic WebDriver initialization
- Explicit wait utility methods
- Reusable element handling methods
- Clean locator strategy
- Cucumber BDD implementation
- TestNG integration
- Maven build management


## How to Run
mvn clean test
