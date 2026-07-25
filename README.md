# Selenium-Based E-Commerce Automation Framework

## 📌 Project Overview

This project is a Selenium-based automation testing framework developed using Java to automate the testing of an e-commerce website. The framework follows the Page Object Model (POM) design pattern, making the code organized, reusable, and easy to maintain.

The project automates the complete user journey, including user registration, login, product selection, cart management, checkout, payment, and logout. It also supports Data-Driven Testing using Excel files and generates detailed execution reports with screenshots.

---

## 🌐 Website Used

**Automation Exercise**

https://automationexercise.com/

### Why this website?

- Free and open for automation practice.
- No CAPTCHA or OTP verification.
- Stable website for Selenium testing.
- Covers real-world e-commerce functionalities.
- Suitable for practicing end-to-end automation.

---

## 🎯 Project Objectives

- Automate important e-commerce functionalities.
- Reduce manual testing effort.
- Improve testing accuracy.
- Learn industry-standard automation framework development.
- Generate reusable and maintainable test scripts.

---

## 🛠 Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- Apache POI
- Extent Reports
- Git
- GitHub
- IntelliJ IDEA

---

## 📂 Framework Design Pattern

This project follows the **Page Object Model (POM)** design pattern.

Project Structure:

```
src
 ├── base
 ├── pages
 ├── tests
 ├── utils
 └── listeners

resources
 └── config.properties

TestData
 ├── LoginData.xlsx
 └── SignupData.xlsx

reports
screenshots

pom.xml
testng.xml
README.md
```

---

## 🚀 Features

- User Signup Automation
- User Login Automation
- Logout Automation
- Product Selection
- Add to Cart
- Cart Validation
- Checkout Process
- Payment Process
- End-to-End Order Placement
- Data-Driven Testing
- Screenshot Capture
- Extent Report Generation

---

## 🧪 Test Scenarios Covered

- Register New User
- Register Existing User
- Login with Valid Credentials
- Login with Invalid Credentials
- Logout
- Add Product to Cart
- Verify Cart
- Proceed to Checkout
- Complete Payment
- Complete End-to-End Purchase Flow

---

## 📊 Reporting

The framework automatically generates:

- HTML Extent Report
- Pass/Fail Status
- Test Execution Details
- Timestamp
- Screenshots for Passed Test Cases
- Screenshots for Failed Test Cases

---

## 📸 Screenshots

You can add screenshots of:

- Home Page
- Login Page
- Cart Page
- Checkout Page
- Extent Report

Example:

```
screenshots/
ExtentReport.png
Login.png
Checkout.png
```

---

## ▶️ How to Run the Project

1. Clone the repository.

```
git clone https://github.com/your-username/SeleniumBasicTest.git
```

2. Open the project in IntelliJ IDEA.

3. Install Maven dependencies.

4. Run the project using:

- testng.xml

or

```
mvn test
```

5. View the generated Extent Report inside the **reports** folder.

---

## 💡 Challenges Faced

- Advertisement pop-ups blocked some web elements.
- Dynamic elements caused synchronization issues.
- Reading multiple test data from Excel.
- Integrating screenshots with Extent Reports.

These issues were resolved using JavaScript Executor, Explicit Waits, Apache POI, and proper screenshot handling.

---

## 📈 Future Enhancements

- Cross Browser Testing
- Parallel Test Execution
- Retry Failed Test Cases
- Jenkins Integration
- GitHub Actions (CI)
- Docker Support
- Allure Reporting
- Playwright Migration

---

## 👩‍💻 Author

**Madhumitha R.**

B.E. Computer Science and Engineering

Automation Testing Enthusiast

Skills:
Java | Selenium | TestNG | SQL | Maven | Git | GitHub | Manual Testing

---

⭐ If you found this project useful, feel free to star the repository.