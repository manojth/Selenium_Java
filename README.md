# Java Selenium Automation Framework - SauceDemo

A robust Selenium automation framework built with Java, Maven, and TestNG, targeting the [SauceDemo](https://www.saucedemo.com/) e-commerce application.

## 🚀 Features
- **Page Object Model (POM)**: Complete encapsulation of page elements and actions.
- **Explicit Waits**: Robust handling of dynamic elements and network latency.
- **Cross-Browser Support**: Configurable via `config.properties`.
- **End-to-End Coverage**: Full purchase flow from login to checkout completion and logout.
- **Negative Testing**: Validation of error messages for locked-out accounts.
- **Performance Testing**: Verification of wait strategies against slow-loading accounts.

## 🛠 Tech Stack
- **Java**: 21
- **Selenium**: 4.x
- **Testing Framework**: TestNG
- **Build Tool**: Maven
- **Driver Management**: WebDriverManager

## 📁 Project Structure
```text
src/
├── main/
│   ├── java/
│   │   ├── pages/          # Page Object classes
│   │   └── utils/          # Config and helper utilities
│   └── resources/          # config.properties
└── test/
    ├── java/
    │   ├── base/           # BaseTest and setup/teardown
    │   └── tests/          # TestNG test classes
```

## 🏃 Getting Started

### Prerequisites
- JDK 21
- Maven installed

### Running Tests
To execute the full test suite, run:
```bash
mvn test
```

### Configuration
Update `src/main/resources/config.properties` to change browser (chrome/firefox) or base URL.

## 🧪 Special Scenarios Covered
The framework includes specific tests for SauceDemo's defect-simulating accounts:
- `standard_user`: Happy path checkout.
- `locked_out_user`: Negative testing for blocked sessions.
- `performance_glitch_user`: Verification of explicit wait strategies.
