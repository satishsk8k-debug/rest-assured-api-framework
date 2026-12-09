# REST Assured API Automation Framework

A portfolio-ready Java API testing example using REST Assured, TestNG, Maven and MockWebServer.

## Scenarios
- Signup: validates HTTP 201, generated user ID and success message.
- Login: validates HTTP 200, access token and user email.
- Product search: validates result count and matching product.
- Logout: validates successful session logout response.

## Framework notes
- TestNG is the test runner.
- REST Assured sends requests and validates responses.
- MockWebServer provides deterministic local mock API responses. No real company API or credentials are used.
- Each test enqueues its own response, so the suite can run without an external service.

## Prerequisites
- JDK 17+
- Maven 3.8+

## Run
```bash
mvn clean test
```

## Suggested GitHub repository
`rest-assured-api-framework`

## Important
This is a demonstration framework with mocked endpoints, not a connection to WIOM or any production system. Replace mock responses with an authorized test API only when you have permission.
