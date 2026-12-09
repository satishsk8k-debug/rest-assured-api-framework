# REST Assured API Automation Framework — Showcase v2

Java 17 + REST Assured 5 + TestNG + Maven framework for the official public practice APIs documented at [Automation Exercise API List](https://automationexercise.com/api_list).

> Portfolio/demo project only. The API is a public shared environment. Use synthetic data only, expect rate limits or service changes, and never use personal credentials.

## Framework capabilities
- Reusable `ApiClient` for GET, form POST, PUT and DELETE.
- Central endpoint constants and request/response specification factory.
- Config properties with JVM system-property overrides.
- Encapsulated account POJO + form mapper + unique test-data factory.
- Separate feature test classes with IDs `TC_API_001` onwards.
- TestNG inheritance (`BaseApiTest`), `@BeforeSuite`, `@AfterSuite`, `@BeforeClass`, `@Test`, `@DataProvider`, groups, priority, listeners and suite XML.
- Positive, negative, contract/method validation and account lifecycle scenarios.
- `.gitignore` excludes build output, IDE files, reports, logs and local secrets.

## Architecture
```text
src/test/java/com/satish/api/
  client/       ApiClient
  config/       ConfigReader
  constants/    Endpoints
  data/         SearchData
  listeners/    ApiTestListener
  models/       Account
  spec/         SpecificationFactory
  tests/        BaseApiTest, ProductApiTests, BrandApiTests,
                LoginApiTests, AccountLifecycleApiTests
  utils/        AccountDataFactory, AccountFormMapper
src/test/resources/config/config.properties
testng.xml
pom.xml
```

## Prerequisites and run
- JDK 17+
- Maven 3.9+
- Network access to `https://automationexercise.com`

```bash
mvn clean test
```

Override the base URL without editing source:
```bash
mvn clean test -DbaseUrl=https://automationexercise.com
```

## Test inventory
| Test ID | Scenario |
|---|---|
| TC_API_001 | GET all products (200) |
| TC_API_002 | POST products list rejected (405) |
| TC_API_003 | Search products with DataProvider |
| TC_API_004 | Search without required parameter (400) |
| TC_API_005 | GET all brands (200) |
| TC_API_006 | PUT brands list rejected (405) |
| TC_API_007 | Invalid login (404) |
| TC_API_008 | Login without email (400) |
| TC_API_009 | DELETE verifyLogin rejected (405) |
| TC_API_010 | Create → read → update → delete account lifecycle |

## OOP and TestNG mapping
- **Encapsulation:** `Account` fields are private; getters expose required data.
- **Abstraction:** tests call `ApiClient` methods rather than duplicating HTTP plumbing.
- **Inheritance:** feature test classes inherit shared `ApiClient` setup from `BaseApiTest`.
- **Composition:** `ApiClient` composes the request specification; account test composes model + mapper + data factory.
- **Polymorphism:** TestNG listeners implement listener interfaces and provide lifecycle callbacks.
- **TestNG:** `@BeforeClass`, `@Test`, `@DataProvider`, groups, priority, listeners, suite XML.

## API contract source
The API list publishes the expected endpoints and method/status combinations for product, brand, search, login, account create/update/delete and user detail. See the official API list link above.

## Important execution notes
- `TC_API_010` creates a random synthetic account, reads it, updates it and deletes it in one test. If a network interruption occurs between create and delete, a demo account may remain; rerun cleanup manually or extend the fixture with a recovery job.
- Public API behaviour may change. Assertions intentionally check the documented status codes and key response text; inspect live responses if the provider changes its contract.
- This package has not been run from your local Mac/browser/network. Run `mvn clean test` locally and verify the actual results before presenting a green test badge.
