# Celtic FC Digital Account - Automation Testing Project ⚽ 🛡️

This repository contains an automated test suite for the **Celtic FC** digital account registration platform. The project is built using **Java** and **Selenium WebDriver**, strictly adhering to the **Page Object Model (POM)** design pattern to ensure high maintainability, readability, and test stability.

## 🚀 Key Test Scenarios

The suite covers critical user flows and input validation logic through the following automated tests:
* **Positive Registration Flow (`signSite`)**: Automates the complete end-to-end user registration process. It incorporates dynamically generated data to prevent database conflicts and ensure repeatable test execution.
* **Negative Input Validation Flow (`signSiteError`)**: Simulates real user behavior by focusing on and shifting away from input fields (triggering *blur/focus-out* events). This safely forces, catches, and asserts the red UI validation messages (e.g., *"First name is required"*).
* **Basic Navigation & Smoke Test (`openSite`)**: Handles cookie consent banners, interacts with the navigation drawer, clicks through team categories, and verifies page transitions using TestNG assertions.

## 🛠️ Tech Stack & Tools

* **Language**: Java (JDK 21)
* **Automation Framework**: Selenium WebDriver (v4.13.0)
* **Test Runner**: TestNG
* **Build & Dependency Management**: Maven
* **Design Pattern**: Page Object Model (POM)
* **IDE**: Eclipse IDE

## 📐 Project Structure (POM)

The code is strictly decoupled into distinct layers to separate UI interactions from the actual test assertions:

* `src/main/java/pages/CelticHomePage.java` – Houses all advanced UI locators (clean text-based XPath and CSS selectors) and encapsulated action methods (clicks, text inputs, explicit waits).
* `src/test/java/tests/FirstTest.java` – Contains the TestNG `@Test` methods and validation logic (`Assert.assertEquals`) comparing actual application behavior against QA requirements.
* `src/test/java/base/BaseTest.java` – Manages the browser lifecycle (ChromeDriver initialization, window maximizing, and teardown routines).

## 💡 Engineering Highlights & Stability Solutions

Several core automation hurdles were resolved during development to maintain a robust framework:
1.  **Eliminating Brittle Selectors**: Volatile, long-nested `nth-child` CSS selectors were replaced with highly resilient text-based XPaths. Element interaction is handled smoothly via the Selenium `Actions` class for auto-scrolling.
2.  **Handling Dynamic Vuetify Forms**: Modern asynchronous forms (built with Vue/Vuetify) defer error rendering until the field state changes. The framework handles this elegantly by shifting element focus natively, completely avoiding flaky `Thread.sleep()` pauses or artificial JavaScript injection.
3.  **Test Data Uniqueness**: To circumvent "Email already exists" restrictions on repeated runs, email targets are appended with a live timestamp string (`System.currentTimeMillis()`), making the suite fully idempotent and infinitely repeatable.

---
*Automated and stabilized by: **Nikola Medan*** 🚀
