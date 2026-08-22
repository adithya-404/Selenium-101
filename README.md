# Selenium 101 Certification — Complete Automation Project

This repository contains the complete, production-ready automation testing solution for the **Selenium 101 Certification Assignment**.

Target Application: [https://www.testmuai.com/selenium-playground/](https://www.testmuai.com/selenium-playground/)

---

## 1. Project Overview

This project automates three key end-to-end web testing scenarios on TestMu AI's Selenium Playground platform using modern test automation practices, including:
* **Page Object Model (POM)** architecture for maintainability and separation of concerns.
* **RemoteWebDriver & W3C Capabilities** targeting the **TestMu AI Selenium Grid**.
* **Parallel Execution** using TestNG across multiple browser and operating system combinations.
* **Automated Failure Screenshots** with timestamps.
* **Logging Capabilities** for Video, Network, Console, and Screenshots on TestMu AI.

---

## 2. Technologies & Frameworks

* **Language**: Java 17
* **Automation Tool**: Selenium WebDriver 4.28.1
* **Test Runner**: TestNG 7.10.2
* **Build Tool**: Apache Maven
* **Grid Provider**: TestMu AI Selenium Grid
* **Design Pattern**: Page Object Model (POM)

---

## 3. Test Scenarios

### Scenario 1: Simple Form Demo (`SimpleFormTest.java`)
1. Navigates to **Simple Form Demo**.
2. Validates that the URL contains `simple-form-demo`.
3. Enters the text message: `Welcome to TestMu AI`.
4. Clicks **Get Checked Value**.
5. Asserts that the text displayed under "Your Message:" matches `Welcome to TestMu AI`.

### Scenario 2: Drag & Drop Sliders (`DragDropSlidersTest.java`)
1. Navigates to **Drag & Drop Sliders**.
2. Locates the slider with default value `15`.
3. Interacts directly with the UI slider to drag/adjust position until the range value reaches `95`.
4. Asserts that the displayed range output equals `95`.

### Scenario 3: Input Form Submit (`InputFormSubmitTest.java`)
1. Navigates to **Input Form Submit**.
2. Clicks **Submit** without entering information and asserts HTML5 browser validation (`Please fill in this field.`).
3. Fills all required fields (Name, Email, Password, Company, Website, City, Address 1, Address 2, State, Zip).
4. Selects **United States** from the Country dropdown using visible text selection.
5. Clicks **Submit**.
6. Asserts the success message: `Thanks for contacting us, we will get back to you shortly.`.

---

## 4. Project Structure

```
selenium101-assignment/
├── pom.xml                               # Maven project dependencies & build configuration
├── testng.xml                            # TestNG suite runner for parallel execution & browser options
├── README.md                             # Comprehensive project documentation
│
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── base/
    │   │   │   └── BaseTest.java        # RemoteWebDriver initialization, TestMu AI grid options, teardown
    │   │   ├── pages/
    │   │   │   ├── SeleniumPlaygroundPage.java # POM class for landing navigation
    │   │   │   ├── SimpleFormPage.java         # POM class for Scenario 1
    │   │   │   ├── DragDropSlidersPage.java    # POM class for Scenario 2
    │   │   │   └── InputFormSubmitPage.java    # POM class for Scenario 3
    │   │   └── utils/
    │   │       ├── ConfigReader.java    # Helper to load properties & environment variables
    │   │       ├── ScreenshotUtils.java # Utility to capture PNG screenshots on test steps/failures
    │   │       └── TestListener.java    # Custom TestNG listener for failure screenshot hooks & logging
    │   └── resources/
    │       └── config.properties        # Grid credentials, URLs, and capability configurations
    │
    └── test/
        └── java/
            └── tests/
                ├── SimpleFormTest.java      # Scenario 1 Test execution & assertions
                ├── DragDropSlidersTest.java # Scenario 2 Test execution & assertions
                └── InputFormSubmitTest.java # Scenario 3 Test execution & assertions
```

---

## 5. TestMu AI Setup & Credentials

### Step 1: Obtain TestMu AI Credentials
1. Sign in to your [TestMu AI Account](https://www.testmuai.com/).
2. Navigate to your Account Settings / Profile section to find your **Username** and **Access Key**.

### Step 2: Configure Credentials

#### Option A: Editing `src/main/resources/config.properties` (Local Development)
Open `src/main/resources/config.properties` and enter your credentials:
```properties
username=YOUR_TESTMU_USERNAME
accessKey=YOUR_TESTMU_ACCESS_KEY
hubUrl=hub.testmuai.com/wd/hub
```

#### Option B: Environment Variables (Recommended for CI/CD & Security)
You can set environment variables without changing source files:

* **Windows (PowerShell)**:
  ```powershell
  $env:TESTMU_USERNAME="your_actual_username"
  $env:TESTMU_ACCESS_KEY="your_actual_access_key"
  ```

* **Linux / macOS**:
  ```bash
  export TESTMU_USERNAME="your_actual_username"
  export TESTMU_ACCESS_KEY="your_actual_access_key"
  ```

---

## 6. Running Tests Locally

To compile and execute the test suite, run the standard Maven command:

```bash
mvn clean test
```

* If TestMu AI credentials are supplied, tests connect to the TestMu AI Cloud Grid automatically.
* If credentials are not set, `BaseTest` gracefully falls back to local execution.

---

## 7. Parallel Execution Details

The suite is configured in `testng.xml` to execute tests in parallel across two distinct environments:

1. **Environment 1**: `Windows 11` + `Chrome`
2. **Environment 2**: `macOS Sonoma` + `Safari`

In `testng.xml`, `parallel="tests"` and `thread-count="2"` ensure that both test groups launch concurrently on the TestMu AI Selenium Grid.

---

## 8. Test Reports & Screenshots

* **Failure Screenshots**: Screenshots taken upon failure are automatically saved with timestamped filenames under:
  ```
  test-output/screenshots/
  ```
  Example filename: `testSimpleFormDemo_20260816_213000_123.png`
* **TestNG HTML Reports**: Execution results and logs are generated after every test run at:
  ```
  test-output/index.html
  test-output/emailable-report.html
  ```

---

## 9. GitHub Submission Instructions

To submit your assignment for certification:

1. Create a **Private Repository** on GitHub.
2. Initialize and push your project code:
   ```bash
   git init
   git add .
   git commit -m "Initial commit for Selenium 101 Assignment"
   git branch -M main
   git remote add origin https://github.com/YOUR_GITHUB_USERNAME/selenium101-assignment.git
   git push -u origin main
   ```
3. Invite the certification reviewer as a collaborator:
   * Go to **Repository Settings** > **Collaborators**.
   * Add: `admin@testmuaicertifications.com`
   * Grant access so your certification submission can be evaluated.

---

## 10. Requirement Checklist

| Requirement | Implementation Status | Notes |
| :--- | :---: | :--- |
| **Java 17 & Maven** | Completed | Configured in `pom.xml` with source/target 17 |
| **Selenium 4.x & TestNG** | Completed | Selenium Java 4.28.1 & TestNG 7.10.2 |
| **RemoteWebDriver & Grid** | Completed | Integrated W3C capabilities with TestMu AI Selenium Grid |
| **Page Object Model** | Completed | Clean separation between page elements & test logic |
| **At least 3 Locator Types** | Completed | Uses ID, Link Text, Name, CSS Selector, and XPath |
| **Scenario 1** | Completed | Validates URL & message string match |
| **Scenario 2** | Completed | Moves slider to 95 via UI interactions without DOM hack |
| **Scenario 3** | Completed | Validates HTML5 empty error, populates form, selects country, asserts success message |
| **Parallel Execution** | Completed | Configured 2 environment threads in `testng.xml` |
| **Failure Screenshots** | Completed | Managed by `TestListener` & `ScreenshotUtils` |
| **TestMu AI Capabilities** | Completed | Video, Network logs, Visual, and Console logs enabled |
| **No Hardcoded Credentials**| Completed | Isolated in `config.properties` / Environment variables |
