# webtest

UI test automation practice with Java, Selenium WebDriver and JUnit 5, run against Selenium’s public demo pages.

## Tech stack

- Java 17
- Maven
- Selenium WebDriver 4.49.0
- JUnit Jupiter 5.14.3
- Google Chrome

## Test coverage

| Test class | Page under test | Checks |
|---|---|---|
| `WebFormTest` | [Web form](https://www.selenium.dev/selenium/web/web-form.html) | Page title, form submission with text, form submission with empty input |
| `LoginTest` | [Login page](https://www.selenium.dev/selenium/web/login.html) | Invalid credentials, empty credentials, empty password, login button state, password masking |

`LoginTest` uses the Page Object Model through `LoginPage`.

## Project structure

```
src
├── main/java/org/example
│   ├── FirstWebTest.java   # standalone first script, run via main()
│   └── Main.java           # empty placeholder
└── test/java
    ├── WebFormTest.java
    ├── pages/LoginPage.java
    └── tests/LoginTest.java
```
