# SmartLiving Login Automation

Hybrid UI and API test automation framework for `smartliving.jio.com` built with **Java**, **Maven**, **TestNG**, **Selenium**, and **REST Assured**.

## Features
- **UI Automation (Selenium + POM):** Automates the login/logout flow via `SmartLivingLoginPage` and `SmartLivingLoginLogoutTest` using a data-driven `@DataProvider`.
- **API Automation (REST Assured):** Validates `POST /auth/login` with required headers (`logintype: EMAIL`, `origin`, `referer`) and payload (`identity`, `secret`, `externalLogin`), asserting `200 OK` and `sessionid` response header.
- **Security Hygiene:** Reads credentials at runtime via Maven system properties (`-Dtest.email`, `-Dtest.password`) instead of hardcoding secrets.

## Tech Stack
- Java 25
- Maven
- TestNG
- Selenium WebDriver
- REST Assured

## How to Run
Run the API test with runtime credentials:
```bash
mvn test -Dtest=SmartLivingEmailLoginApiTest -Dtest.email=your@email.com -Dtest.password=yourPassword