# WebDriverUniversity Selenium Automation (Final Project)

**Website:** https://www.webdriveruniversity.com/  (practice site)
**Stack:** Java 17, Maven, Selenium WebDriver 4.54.0, JUnit 5 (5.14.5), Chrome, Eclipse, Git/GitHub

## Team and assigned pages
| Member | Page | Test class | Test cases | Branch |
|---|---|---|---|---|
| محمد أشرف أحمد | To-Do List | `ToDoListTests` | TC01-TC03 | `feature/mohamed-ashraf-todo-list` |
| محمد سلمان محمد | Contact Us | `ContactUsTests` | TC04-TC06 | `feature/mohamed-salman-contact-us` |
| مهند عبد الرازق | Login Portal | `LoginPortalTests` | TC07-TC09 | `feature/mohannad-abdelrazek-login-portal` |
| محمد عبد الوهاب سعد | Button Clicks | `ButtonClicksTests` | TC10-TC12 | `feature/mohamed-abdelwahab-button-clicks` |

## Project structure
```
pom.xml
src/test/java/com/bua/automation/
    ToDoListTests.java   ContactUsTests.java
    LoginPortalTests.java   ButtonClicksTests.java
docs/  (test plan + EP/BVA, test cases, results template, git workflow)
```

## Setup
1. Install JDK 17, Eclipse (with m2e) and Google Chrome.
2. Eclipse: File > Import > Existing Maven Projects > select this folder.
3. Right-click project > Maven > Update Project (downloads Selenium and JUnit).

## Run the tests
- One class: right-click the class > Run As > JUnit Test.
- Whole suite: right-click `src/test/java` > Run As > JUnit Test.
- Command line: `mvn clean test`

## What is used (as taught in the sections)
`ChromeDriver`, `By.id/name/cssSelector/xpath/tagName`, `sendKeys`, `click`, `getText`,
`WebDriverWait` + `ExpectedConditions` (explicit waits, no `Thread.sleep`, no implicit wait),
`@Test`, `@BeforeEach`, `@AfterEach`, `assertTrue`, `assertFalse`, `assertEquals`, `driver.quit()`.
Beyond the sections (explained in code comments): `Alert` (Login Portal), `Actions` (hover / move & click),
`JavascriptExecutor` (TC11, JavaScript click).

## Execution status
No test result is recorded in this package. Run the suite, then fill `docs/Execution_Results_TEMPLATE.csv`
and attach JUnit screenshots. Report a failing test as Failed; do not edit an assertion just to make it pass.
