# Automation Framework

## Overview
Selenium-TestNG hybrid framework with Page Object Model (POM) design pattern.

## Tech Stack
- Java 11
- Selenium WebDriver 4.38.0
- TestNG 7.11.0
- Maven
- Log4j2
- ExtentReports 5.1.2
- Apache POI 5.4.1

## Project Structure
```
src/
├── test/java/
│   ├── TestBase/        - Base test class
│   ├── PageObjects/     - Page Object classes
│   ├── TestCases/       - Test classes
│   ├── Utilities/       - Helper utilities
│   ├── GenricUtilities/ - Generic utilities
│   └── ReadConfiguration/ - Config reader
└── test/resources/
    └── Configuration/   - Config files

testData/                - Test data files
screenshots/             - Test screenshots
logs/                    - Execution logs
reports/                 - Test reports
```

## Setup
1. Install Java 11+
2. Install Maven
3. Clone repository
4. Run: `mvn clean install`

## Execution
```bash
mvn clean test
```

## Configuration
Update `src/test/resources/Configuration/Config.properties` with:
- Application URL
- Credentials
- Browser settings
