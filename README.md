# API Testing – Telecom Capstone Project

## Project Title

**API Testing for Contact List Application**

## Domain

Telecom

## Application Under Test

Contact List API
Base URL: [https://thinking-tester-contact-list.herokuapp.com](https://thinking-tester-contact-list.herokuapp.com)

---

## Project Overview

This capstone project focuses on comprehensive API testing of a Contact List application. The project covers **manual API testing using Postman with Chai assertions** and **automation using Rest Assured (Java)** with **Maven**, **TestNG**, and **Extent Reports** for professional reporting.

The APIs are tested end-to-end, including authentication, user management, contact management, and session handling.

---

## Objectives

* Verify correctness and consistency of API responses
* Validate authentication using Bearer tokens
* Implement Chai assertions in Postman
* Automate all APIs using Rest Assured
* Generate execution reports using Extent Reports

---

## Tools & Technologies

* Postman
* Chai Assertion Library
* Java
* Rest Assured
* Maven
* TestNG
* Extent Reports
* Git & GitHub

---

## API Testing Flow

1. Add New User
2. Get User Profile
3. Update User
4. Login User
5. Add Contact
6. Get Contact List
7. Get Single Contact
8. Update Contact (PUT)
9. Update Contact (PATCH)
10. Logout User

---

## Project Structure

```
API-Telecom-Capstone
│── pom.xml
│── testng.xml
│── README.md
└── src
    └── test
        └── java
            ├── base
            │   └── BaseTest.java
            ├── tests
            │   └── TelecomAPITest.java
            └── utils
                ├── ExtentManager.java
                └── ExtentTestListener.java
```

---

## Postman Testing

* All APIs are tested manually using Postman
* Chai assertions are used for response validation
* Environment variables are used for:

  * Token management
  * Dynamic email creation
  * Contact ID storage

Example Assertion:

```javascript
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});
```

---

## Automation Framework

### Dependencies

* Rest Assured
* TestNG
* Extent Reports

### Automation Highlights

* Token-based authentication handled dynamically
* Assertions for status codes and response fields
* Sequential execution using TestNG priorities
* Detailed HTML report generation

---

## How to Execute the Project

### Prerequisites

* Java (JDK 8 or above)
* Maven
* IDE (IntelliJ / Eclipse)

### Steps to Run

1. Clone the repository
2. Open project in IDE
3. Run the following command:

```
mvn test
```

4. After execution, open the report:

```
target/ExtentReport.html
```

---

## Reporting

* Extent Reports generate a detailed HTML execution report
* Includes:

  * Test steps
  * Pass/Fail status
  * Failure details (if any)

---

## Conclusion

This project demonstrates industry-standard API testing practices using Postman and Rest Assured. Authentication handling, validations, and reporting are implemented effectively, making the project suitable for academic evaluation and real-world API testing scenarios.

---

## Author

Ashish Maurya
