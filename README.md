# Portfolio_Web_Automation

Experimental web automation project where I make automated checks for Conduit through Docker, and work with GitHub Actions for CI/CD.

## Web UI Automation Framework: Katalon Studio + Groovy

An end-to-end test framework for **Conduit**, the [RealWorld](https://github.com/realworld-apps/realworld) demo blogging app, built with Katalon Studio, the Page Object Model and data-driven tests.

The app runs locally in Docker, so every run starts from an empty database. Each test creates the data it needs, mostly through the API, and tests can run in any order.

## What's covered

| Suite | Test | Type |
|---|---|---|
| Auth | TC01 Register a new user | Positive |
| Auth | TC02 Register with an email already in use | Negative |
| Auth | TC03 Sign in with valid credentials | Positive |
| Auth | TC04 Invalid sign-ins (wrong password, unknown email, empty fields) | Negative, data-driven |
| Auth | TC05 Log out | Positive |
| Articles | Create, read, update and delete articles; comments | *Next* |

## Design

```
Test Cases/Auth/...       what is tested: short Given/When/Then scripts
Keywords/pages/           Page Objects: locators and actions for each page
   BasePage                 shared helpers (CSS/XPath -> TestObject, fill, timeouts)
   HeaderNav, AuthPage, SettingsPage
Keywords/data/TestUsers   test data: unique users, created through the API when a test needs an existing one
Data Files/               CSV rows for data-driven tests
Profiles/default          environment settings (app URL, API URL, timeouts)
Test Listeners/           fresh browser per test; screenshot on failure
Test Suites/Auth          the suite that CI runs
docker-compose.yml        the app under test
.github/workflows/        CI
```

**Decisions:**
- **Locators are in the page classes as CSS selectors**, not in Katalon's Object Repository. A page and its locators are in one file, so changes are easy to review in a diff. XPath is used only where an element has to be matched by its text.
- **Fluent page objects:** `AuthPage.openSignIn().login(email, pw).verifyErrorShown('invalid')`
- **Tests create their data through the API.** The login tests don't click through sign-up first, which makes them faster and keeps each test focused on one behaviour.
- **Unique data per run** (timestamped usernames and emails), so there are no clashes and no cleanup between tests.
- **The data-driven test runs every row**, even when one fails, and then reports all failures together.
- **Each test gets a fresh browser**, so no session leaks from one test into the next.

## Run it locally

Requires Docker Desktop and Katalon Studio.

```powershell
docker compose up -d
```

Then open this folder as a project in Katalon Studio and run **Test Suites/Auth**. Reports and failure screenshots appear in `Reports/`.

To stop the app and wipe its data:

```powershell
docker compose down -v
```

## CI

`.github/workflows/tests.yml` runs on every push:

1. **app-smoke** (always runs): starts Conduit in Docker and checks that registering and logging in through the API work.
2. **katalon-ui**: runs the Auth suite headless with Katalon Runtime Engine and uploads the reports as an artifact.

Running Katalon outside the Studio editor (CI, the command line) needs a **Katalon Runtime Engine (KRE) license**, and KRE has no free tier. The `katalon-ui` job is fully set up but **is skipped unless a `KATALON_API_KEY` repository secret exists**. The results shown below are from local runs.

## Results

*(Add a screenshot of the latest Katalon report here.)*
