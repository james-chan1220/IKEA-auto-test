# IKEA E-Commerce Web Automation Testing Framework

A robust, scalable, and production-ready web automation testing framework built for the **IKEA Hong Kong** e-commerce platform. This project is engineered utilizing the **Java + Selenium WebDriver + TestNG + Maven** technology stack, focusing on enterprise-level framework design patterns to ensure high reliability and low maintenance costs.

---

## 🛠️ Key Architectural Highlights

* **Page Object Model (POM):** Achieved strict separation of concern by decoupling UI elements and page-specific interactions from the actual test validation logic.
* **Data-Driven & Environment Decoupling:** Implemented global configuration management via `ConfigReader` and `.properties` files. Supports dynamic base URL construction for seamless cross-environment (QA/Staging/Prod) test execution without any hard-coded strings in scripts.
* **Encapsulated Robust Interactors (`ElementActions`):** Extracted native Selenium APIs (such as `wait.until` and `ExpectedConditions`) into a generic utility layer. This abstraction pattern safeguards the framework from tight coupling with third-party dependencies and allows effortless migration to other tools (e.g., Playwright) in the future.
* **Defensive Synchronization (Page Guards):** Implemented explicit waiting mechanism within Page Object constructors to act as a "Page Guard". This pattern guarantees that asynchronous page transitions and critical DOM containers are fully synchronized before executing any verification, completely eliminating `StaleElementReferenceException` and flaky test results.
* **Automated Screenshot Capture on Failure:** Developed a robust post-test hook using TestNG's `ITestResult`. Upon any test failure, the framework dynamically creates directories under Maven's `target/` directory using modern Java NIO path styling and saves the screenshot with a standardized `TestName_Timestamp.png` format, drastically minimizing debugging overhead.
* **Suite-Level Test Orchestration:** Centralized test lifecycle management and execution scope through `testng.xml`, enabling one-click regression execution and ready-to-use CI/CD pipeline integration.

---

## 📁 Project Directory Structure

```text
IKEA-auto-test
├── .gitignore
├── pom.xml                 # Maven dependencies and plugin configurations
├── testng.xml              # Test execution suite mapping configuration
├── mvnw                    # Embedded Maven Wrapper for environment independence
└── src
    ├── main/java           # Core Automation Framework Engine
    │   └── com
    │       ├── base        # Foundation setups (BasePage)
    │       ├── pages       # Page Objects representing IKEA web components
    │       └── utils       # Infrastructure components (ConfigReader, ElementActions)
    └── test/java           # Test Specifications & Layered Verification
        └── com
            ├── base        # Test lifecycle configuration (BaseTest with snapshot hooks)
            └── tests       # Divided test scopes (ShoppingCartTest, SearchProductTest, E2EFlowTest)
```

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 17 or higher.
* Google Chrome browser installed.

> Note: Thanks to the built-in Maven Wrapper (mvnw), manual installation or environment configuration for Maven is not required.


### Execution Instructions
Open your terminal inside the project root directory and execute the following commands based on your OS environment:


#### On Windows (PowerShell):
```bash
.\mvnw clean test
```
#### On macOS / Linux:

```bash
chmod +x mvnw
./mvnw clean test
```
The command will automatically trigger the Maven lifecycle to wipe out stale artifacts, compile code, read ```testng.xml```, launch the isolated Chrome browser instances, and run the whole test suite.

## 📸 Test Artifacts & Diagnostics

When a test case fails during regression, the framework initiates defensive error handling:

1. It automatically evaluates whether the output directory exists, creating nested paths if necessary.

1. Saves a visual snapshot under target/screenshots/ to isolate whether the failure stems from a system under test (SUT) defect, locator drift, or layout distortion.

Example format generated:

```target/screenshots/testInputInvalidQuantityToCart_20260629_130522.png```

## 📊 Generate Test Report

You can execute the following command to generate a test report in HTML format：

```bash
# 產生報告網頁
./mvnw surefire-report:report
```
Test report directory: 
```target/site/surefire-report.html```
