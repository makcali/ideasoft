# 🛒 E-Commerce Test Automation Framework

Enterprise-level test automation framework for e-commerce applications using Selenium WebDriver, TestNG, and Page Object Model design pattern.

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.9.0-red.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.x-blue.svg)](https://maven.apache.org/)

---

## 📋 Table of Contents

- [Overview](#overview)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running Tests](#running-tests)
- [Test Scenarios](#test-scenarios)
- [Reporting](#reporting)
- [Configuration](#configuration)
- [Best Practices](#best-practices)

---

## 🎯 Overview

This framework automates end-to-end e-commerce workflows including product search, cart management, and checkout validation. Built with enterprise standards and best practices for maintainability and scalability.

### Key Features

✅ **Page Object Model (POM)** - Clean separation of page logic and test code  
✅ **Lombok Builder Pattern** - Fluent object creation for test data  
✅ **ThreadLocal WebDriver** - Thread-safe parallel execution  
✅ **Extent Reports** - Rich HTML test reports with screenshots  
✅ **Log4j2 Logging** - Comprehensive logging framework  
✅ **Cross-Browser Support** - Chrome, Firefox, Edge, Safari  
✅ **ConfigReader Pattern** - Externalized configuration management  
✅ **Custom Assertions** - Detailed error messaging

---

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 17 | Programming Language |
| **Selenium WebDriver** | 4.18.1 | Browser Automation |
| **TestNG** | 7.9.0 | Testing Framework |
| **Maven** | 3.x | Build & Dependency Management |
| **Lombok** | 1.18.32 | Boilerplate Code Reduction |
| **WebDriverManager** | 5.7.0 | Automatic Driver Management |
| **Extent Reports** | 5.1.1 | HTML Reporting |
| **Log4j2** | 2.23.0 | Logging Framework |
| **AssertJ** | 3.25.3 | Fluent Assertions |

---

## 📁 Project Structure

```
ideasoft/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── config/
│   │   │   │   └── ConfigReader.java          # Configuration management
│   │   │   ├── constants/
│   │   │   │   └── FrameworkConstants.java    # Framework constants
│   │   │   ├── driver/
│   │   │   │   └── DriverManager.java         # WebDriver lifecycle management
│   │   │   ├── exceptions/
│   │   │   │   └── FrameworkException.java    # Custom exceptions
│   │   │   ├── models/
│   │   │   │   └── ProductInfo.java           # Product data model (Lombok Builder)
│   │   │   ├── pages/
│   │   │   │   ├── base/
│   │   │   │   │   └── BasePage.java          # Base page with common methods
│   │   │   │   └── pages/
│   │   │   │       ├── CartPage.java          # Cart page object
│   │   │   │       ├── HomePage.java          # Home page object
│   │   │   │       ├── ProductDetailPage.java # Product detail page object
│   │   │   │       └── SearchResultsPage.java # Search results page object
│   │   │   └── utils/
│   │   │       ├── ExtentReportManager.java   # Extent Reports management
│   │   │       ├── ScreenshotUtil.java        # Screenshot utilities
│   │   │       └── WaitHelper.java            # Explicit wait utilities
│   │   └── resources/
│   │       ├── config.properties              # Configuration file
│   │       └── log4j2.xml                     # Logging configuration
│   │
│   └── test/
│       ├── java/
│       │   ├── base/
│       │   │   └── BaseTest.java              # Base test with setup/teardown
│       │   ├── listeners/
│       │   │   └── TestListener.java          # TestNG listeners
│       │   └── tests/
│       │       └── ProductPurchaseTest.java   # E-commerce test scenarios
│       └── resources/
│           └── testNG.xml                     # TestNG suite configuration
│
├── target/                                     # Maven build output
├── test-output/                                # Test execution results
│   ├── extent-reports/                         # HTML reports
│   ├── screenshots/                            # Failure screenshots
│   └── logs/                                   # Execution logs
├── .gitignore
├── pom.xml                                     # Maven configuration
└── README.md
```

---

## ✅ Prerequisites

Ensure the following are installed on your system:

- **Java JDK 17** or higher
- **Maven 3.6+**
- **Chrome/Firefox/Edge** browser
- **IntelliJ IDEA** (recommended) or Eclipse
- **Git** (for version control)

### Verify Installation

```bash
java -version    # Should show Java 17+
mvn -version     # Should show Maven 3.6+
```

---

## 📦 Installation

### 1. Clone Repository

```bash
git clone <repository-url>
cd ideasoft
```

### 2. Install Dependencies

```bash
mvn clean install -DskipTests
```

### 3. Configure IntelliJ IDEA

#### Enable Lombok Plugin
```
Settings → Plugins → Marketplace
→ Search "Lombok" → Install → Restart
```

#### Enable Annotation Processing
```
Settings → Build, Execution, Deployment 
→ Compiler → Annotation Processors
→ ✅ Enable annotation processing
```

---

## 🚀 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test

```bash
mvn clean test -Dtest=ProductPurchaseTest
```

### Run with Different Browser

```bash
mvn clean test -Dbrowser=firefox
```

### Run in Headless Mode

```bash
mvn clean test -Dheadless=true
```

### Run via TestNG XML

```bash
mvn clean test -DsuiteXmlFile=testNG.xml
```

---

## 🧪 Test Scenarios

### ProductPurchaseTest

**Test Case:** End-to-End Product Purchase Flow

**Steps:**
1. Navigate to application home page
2. Search for product using keyword "ürün"
3. Retrieve first product information (name, price) using Builder pattern
4. Navigate to product detail page
5. Verify product name and price match
6. Add 5 items to cart
7. Verify success message "SEPETİNİZE EKLENMİŞTİR"
8. Verify cart badge count
9. Navigate to cart page
10. Verify cart contains 5 items of selected product
11. Verify product name in cart
12. Calculate and verify total price (quantity × unit price)

**Assertions:**
- ✅ Home page loads successfully
- ✅ Search returns results
- ✅ Product details match search results
- ✅ Success message displayed
- ✅ Cart badge shows correct count
- ✅ Cart quantity is correct
- ✅ Total price calculated correctly

---

## 📊 Reporting

### Extent Reports

HTML reports are generated at:
```
test-output/extent-reports/AutomationReport_<timestamp>.html
```

**Report Contents:**
- Test execution summary (Pass/Fail/Skip)
- Detailed test steps
- Screenshots for failures
- System information
- Execution timeline

### Screenshots

Failure screenshots are saved at:
```
test-output/screenshots/
```

### Logs

Detailed logs available at:
```
test-output/logs/automation.log
```

**Log Levels:** DEBUG, INFO, WARN, ERROR

---

## ⚙️ Configuration

### config.properties

Located at `src/main/resources/config.properties`:

```properties
# Application Configuration
app.url=https://qatestcase.myideasoft.com/
app.name=QA Test Case E-Commerce

# Browser Configuration
browser=chrome
headless=false

# Wait Times (seconds)
implicit.wait=10
explicit.wait=20
page.load.timeout=30

# Test Data
search.keyword=ürün
product.quantity=5

# Reporting
take.screenshot.on.failure=true
take.screenshot.on.pass=false
```

### Modify Configuration

Edit `config.properties` to change:
- Target URL
- Browser type
- Wait times
- Test data
- Screenshot settings

---

## 🏗️ Architecture Highlights

### Page Object Model

Each page is represented as a class with:
- **Locators** - Element selectors
- **Methods** - Page-specific actions
- **Validations** - Page state checks

```java
public class HomePage extends BasePage {
    private final By searchBox = By.cssSelector("input[type='search']");
    
    public SearchResultsPage performSearch(String keyword) {
        sendKeys(searchBox, keyword);
        click(searchButton);
        return new SearchResultsPage();
    }
}
```

### Lombok Builder Pattern

Fluent object creation for test data:

```java
@Data
@Builder
public class ProductInfo {
    private String name;
    private String price;
    private int index;
    
    public String calculateTotalPrice(int quantity) {
        double total = quantity * getPriceAsDouble();
        return String.format("%.2f TL", total).replace(".", ",");
    }
}
```

### ThreadLocal WebDriver

Thread-safe driver management for parallel execution:

```java
private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

public static void initializeDriver() {
    driver.set(createDriver());
}

public static WebDriver getDriver() {
    return driver.get();
}
```

---

## 🎯 Best Practices

### 1. Self-Documenting Code
- Clear naming conventions
- Descriptive assertion messages
- Minimal but meaningful comments

### 2. DRY Principle
- Reusable methods in BasePage
- Common test setup in BaseTest
- Centralized configuration

### 3. Explicit Waits
- WaitHelper for all wait strategies
- Avoid Thread.sleep()
- Element visibility checks

### 4. Error Handling
- Custom exceptions with context
- Try-catch blocks in utilities
- Detailed error logging

### 5. Logging Strategy
- Log critical information only
- Use appropriate log levels
- Include context in messages

---

---


**Built with ❤️ by Mehmet AKÇALI**

**Version:** 1.0.0  
**Last Updated:** January 2026