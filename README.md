# API + UI Test Automation Practice (Java)

Hands-on practice project covering API and UI test automation in Java, built to strengthen my automation skills alongside my work in cards and payments QA.

## Tech stack
- **Java** + **Maven**
- **JUnit 5** – test runner
- **REST Assured** – API testing
- **Playwright for Java** – UI testing (Chromium)

## What's covered

### API tests (REST Assured)
| Test class | What it shows |
|---|---|
| `FirstApiTest` | GET requests, JSON path checks, list size |
| `BookingApiTest` | Full CRUD on Restful Booker: create (POST), read (GET), update (PUT), delete (DELETE); token auth sent as a cookie; negative tests – update without token (403), wrong password, missing record (404) |
| `handsOnTest` | Login to get a Bearer token, then partial update with PATCH and a check that the change applied |

### UI tests (Playwright)
| Test | What it shows |
|---|---|
| Login / logout | Fill a form, click, check success and logout messages |
| Wrong password | Negative UI test – error message shown |
| Dropdown | Navigate via links, select options, check the selected value |
| Checkboxes | Reset all boxes with a loop (works however many exist), then tick and assert state |

Setup and teardown use `@BeforeEach` / `@AfterEach`, so every test gets a fresh browser and runs independently.

### Combined API + UI test (`CombinedTest`)
An end-to-end check across both layers:
1. **API:** send a contact message with a unique subject (timestamp added, so every run is different)
2. **UI:** log in to the admin area and open Messages
3. **Assert:** the exact subject created by the API is visible in the UI

This is the pattern used in real projects: create test data quickly through the API, then verify what the user sees.

## How to run
Requires Java 17+ and Maven.

```
mvn test                          # run everything
mvn test "-Dtest=BookingApiTest"  # run one class
```

First time only, install the Playwright browser:
```
mvn exec:java -e "-Dexec.mainClass=com.microsoft.playwright.CLI" "-Dexec.args=install chromium"
```

## Practice sites used
All public demo sites built for testing practice: JSONPlaceholder, Restful Booker, DummyJSON, The Internet (Heroku), and Restful Booker Platform. Logins in the code are their published demo credentials.