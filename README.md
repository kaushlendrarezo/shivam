# ShivamTest

Standalone Java 17, Selenium WebDriver, and TestNG project. It includes
Page Object Model regression tests for the public SauceDemo practice site,
covering login, inventory, cart, and checkout flows.

## Requirements

- Java 17 or newer
- Maven
- Chrome (default) or Firefox

Selenium Manager will locate or download the browser driver when the tests run.

## Run tests

From this directory:

```bash
mvn clean test
```

TestNG and Surefire reports are written to `test-results/`. Open the generated
HTML or XML report files from that folder.

Allure reports are also written under `test-results/`:

- `test-results/allure-results/` contains raw Allure results
- `test-results/allure-report/` contains the generated HTML report

To generate the Allure HTML report after running tests:

```bash
mvn allure:report
```

## Jenkins

The repository includes a declarative `Jenkinsfile`. Configure a Jenkins Maven
installation named `Maven`, create a Pipeline job pointing to this repository,
and Jenkins will run `mvn clean test`. TestNG XML files and generated reports
are archived after every build.

Chrome runs headless by default. To show the browser or use Firefox:

```bash
mvn clean test -Dheadless=false
mvn clean test -Dbrowser=firefox
```

The TestNG suite is configured in `testng.xml`. It contains 100 new
data-driven scenarios across login, inventory, cart, and checkout, in addition
to the local Excel workbook check. Browser setup and cleanup are handled by
`BaseTest`; page interactions are in the page objects under
`src/test/java/com/shivamtest/pages/`.

The SauceDemo flows use its public demo accounts (`standard_user`,
`secret_sauce`, and the other documented demo users). The credentials in
`LoginData.xlsx` are only read locally and are not submitted to SauceDemo.
