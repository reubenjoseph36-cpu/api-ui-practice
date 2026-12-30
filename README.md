# API & UI Test Automation – Java

![Java](https://img.shields.io/badge/Java-17+-orange)
![Maven](https://img.shields.io/badge/Build-Maven-blue)
![JUnit 5](https://img.shields.io/badge/Tests-JUnit%205-green)
![REST Assured](https://img.shields.io/badge/API-REST%20Assured-teal)
![Playwright](https://img.shields.io/badge/UI-Playwright-purple)

A hands-on test automation project covering **API testing**, **UI testing** and **end-to-end tests that combine both layers**. Built to extend my background in cards and payments QA into code-based automation.

---

## Key skills demonstrated

- **API testing:** full CRUD (GET, POST, PUT, PATCH, DELETE), response validation, JSON path assertions
- **Authentication:** token extraction and reuse, cookie-based and Bearer token auth
- **Negative testing:** unauthorised access (403), missing records (404), invalid credentials
- **UI automation:** forms, links, dropdowns, checkboxes, success and error messages
- **End-to-end testing:** create test data via API, verify it in the UI
- **Test design:** independent tests, unique test data per run, setup and teardown hooks
- **API discovery:** identifying endpoints and payloads through browser DevTools

---

## Tech stack

| Area | Tool |
|---|---|
| Language | Java 17+ |
| Build | Maven |
| Test runner | JUnit 5 |
| API testing | REST Assured |
| UI testing | Playwright for Java (Chromium) |
| Version control | Git / GitHub |

---

## Test coverage

### API tests

| Class | Coverage |
|---|---|
| `FirstApiTest` | GET requests, field checks, list size validation |
| `BookingApiTest` | Create, read, update and delete a booking; token auth via cookie; 403, 404 and invalid-login scenarios |
| `handsOnTest` | Bearer token login; partial update with PATCH, confirming the change applied |

### UI tests

| Test | Coverage |
|---|---|
| Valid login / logout | Form input, navigation, success message validation |
| Invalid login | Error message validation |
| Dropdown | Link navigation, option selection, selected value check |
| Checkboxes | Reset all to a known state (scales to any number), then select and verify |

### End-to-end tests (API + UI)

| Test | Flow |
|---|---|
| `showsInAdmin` | Send a contact message via API with a unique subject → log in to admin UI → verify the message is listed |
| `roomShowsInAdmin` | Authenticate via API and extract the token → create a room with a unique number → log in to admin UI → verify the room is listed |

---

## Project structure

```
api-ui-practice/
├── pom.xml
└── src/test/java/com/reuben/practice/
    ├── FirstApiTest.java      # API basics
    ├── BookingApiTest.java    # API CRUD, auth, negative tests
    ├── handsOnTest.java       # Bearer token + PATCH
    ├── FirstUiTest.java       # UI tests
    └── CombinedTest.java      # End-to-end API + UI
```

---

## Running the tests

**Prerequisites:** Java 17+ and Maven

Install the Playwright browser (first time only):
```
mvn exec:java -e "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium"
```

Run all tests:
```
mvn test
```

Run a single class or test:
```
mvn test "-Dtest=CombinedTest"
mvn test "-Dtest=CombinedTest#roomShowsInAdmin"
```

---

## Applications under test

Public demo applications built for testing practice: JSONPlaceholder, Restful Booker, DummyJSON, The Internet (Heroku) and Restful Booker Platform. All credentials in the code are their published demo logins.