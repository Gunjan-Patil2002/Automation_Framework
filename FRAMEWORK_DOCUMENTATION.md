# E2E Automation Framework - Complete Setup

## Framework Overview
Industry-standard Selenium-TestNG hybrid framework with Page Object Model (POM) design pattern.

## Tech Stack
- **Java**: 11
- **Selenium WebDriver**: 4.38.0
- **TestNG**: 7.11.0
- **Maven**: Build & Dependency Management
- **Log4j2**: 2.24.3 (Logging)
- **ExtentReports**: 5.1.2 (Reporting)
- **Apache POI**: 5.4.1 (Excel Operations)
- **WebDriverManager**: 5.9.2 (Driver Management)

## Project Structure
```
27_Sep_Automation_Framework/
├── src/test/java/
│   ├── TestBase/              - Base test class with setup/teardown
│   ├── PageObjects/           - Page Object classes (POM)
│   ├── TestCases/             - Test classes
│   ├── Utilities/             - Utility classes
│   │   ├── ActionUtilities    - Selenium Actions
│   │   ├── WaitUtility        - Explicit waits
│   │   ├── AlertUtility       - Alert handling
│   │   ├── WindowUtility      - Window/Tab handling
│   │   ├── DropdownUtility    - Dropdown operations
│   │   ├── APIUtility         - REST API testing
│   │   ├── DatabaseUtility    - DB operations
│   │   ├── ExcelUtility       - Excel data handling
│   │   ├── JavaScriptUtils    - JS operations
│   │   ├── Listeners          - TestNG listeners
│   │   └── ExtentReportTestNG - Report configuration
│   ├── GenricUtilities/       - Generic helper methods
│   └── ReadConfiguration/     - Config file reader
├── src/test/resources/
│   ├── Configuration/         - Config & Log4j2 files
│   └── log4j2.xml            - Logging configuration
├── testData/                  - Test data Excel files
├── screenshots/               - Test failure screenshots
├── logs/                      - Execution logs
├── reports/                   - ExtentReports HTML
├── pom.xml                    - Maven dependencies
├── testng.xml                 - TestNG suite configuration
└── .gitignore                 - Git ignore rules

## Test Cases

### Functional Tests
1. **TC01_AccountRegistrationTest** - User registration flow
2. **TC02_LoginTest** - Valid login scenario
3. **TC03_SearchProductTest** - Product search with data provider
4. **TC04_LoginDDT** - Data-driven login tests
5. **TC05_AddToCartTest** - Add product to cart
6. **TC06_EndToEndCheckoutTest** - Complete E2E purchase flow
7. **TC07_NegativeLoginTest** - Negative login scenarios

## Utilities Available

### Wait Utilities
- waitForElementVisible()
- waitForElementClickable()
- waitForElementInvisible()
- waitForUrlContains()
- waitForTitleContains()

### Action Utilities
- hoverOverElement()
- rightClickOnElement()
- doubleClickOnElement()
- dragAndDrop()
- clickAndHold()

### Alert Utilities
- acceptAlert()
- dismissAlert()
- getAlertText()
- sendTextToAlert()

### Window Utilities
- switchToWindow()
- switchToNewWindow()
- closeCurrentWindow()
- switchToParentWindow()

### Dropdown Utilities
- selectByVisibleText()
- selectByValue()
- selectByIndex()
- getSelectedOption()
- getAllOptions()

### Generic Utilities
- randomString()
- randomNumber()
- randomAplaNumeric()
- generateRandomEmail()
- scrollToElement()
- clickUsingJS()
- getCurrentUrl()
- getPageTitle()
- refreshPage()
- navigateBack()
- navigateForward()

## Setup Instructions

### Prerequisites
1. Java 11 or higher
2. Maven 3.6+
3. IDE (Eclipse/IntelliJ)

### Installation
```bash
# Clone repository
git clone <repository-url>

# Navigate to project
cd 27_Sep_Automation_Framework

# Install dependencies
mvn clean install

# Update Maven project in IDE
Right-click project → Maven → Update Project
```

## Execution

### Run All Tests
```bash
mvn clean test
```

### Run Specific Suite
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### Run by Groups
```bash
mvn clean test -Dgroups=Regression
mvn clean test -Dgroups=Master
```

### Run Single Test
```bash
mvn clean test -Dtest=TC02_LoginTest
```

### Cross-Browser Testing
Update `testng.xml` parameter:
```xml
<parameter name="browser" value="chrome"/>  <!-- chrome/firefox/edge -->
```

## Configuration

### Config.properties
```properties
appURL=https://tutorialsninja.com/demo/
email=Python123@gmail.com
password=Java@123
browser=chrome
timeout=30
```

### Log4j2.xml
- Console logging enabled
- File logging: `logs/automation.log`
- Log level: INFO

## Reports

### ExtentReports
- Location: `src/test/resources/Reports/`
- Format: HTML
- Features:
  - Test execution summary
  - Pass/Fail status
  - Screenshots on failure
  - System information
  - Execution timeline

### TestNG Reports
- Location: `test-output/`
- emailable-report.html
- index.html

## Features

✅ Page Object Model (POM)
✅ Data-Driven Testing (Excel)
✅ Cross-Browser Testing
✅ Parallel Execution
✅ ExtentReports Integration
✅ Log4j2 Logging
✅ Screenshot on Failure
✅ Retry Failed Tests
✅ WebDriverManager (Auto driver setup)
✅ Explicit Wait Utilities
✅ Generic Reusable Methods
✅ TestNG Groups & Priorities
✅ Negative Testing
✅ E2E Test Scenarios

## Best Practices Implemented

1. **Separation of Concerns** - Page Objects, Tests, Utilities separated
2. **DRY Principle** - Reusable utility methods
3. **Explicit Waits** - No hardcoded Thread.sleep()
4. **Logging** - Comprehensive logging at each step
5. **Exception Handling** - Try-catch blocks in tests
6. **Screenshot on Failure** - Automatic capture
7. **ThreadLocal** - Thread-safe parallel execution
8. **WebDriverManager** - No manual driver downloads
9. **Configuration Management** - Externalized in properties file
10. **Version Control** - .gitignore configured

## Troubleshooting

### Common Issues

**Issue**: Tests fail with "Element not found"
**Solution**: Increase implicit wait or use explicit waits

**Issue**: Browser not launching
**Solution**: Check WebDriverManager logs, ensure internet connectivity

**Issue**: ExtentReport not generated
**Solution**: Ensure `extent.flush()` is called in listener

**Issue**: Maven dependencies not resolved
**Solution**: Run `mvn clean install -U`

## Contact
**Framework Owner**: Ranjeet Kendre
**Email**: <email>
**Environment**: QA

---
**Last Updated**: 2025
**Framework Version**: 1.0.0
