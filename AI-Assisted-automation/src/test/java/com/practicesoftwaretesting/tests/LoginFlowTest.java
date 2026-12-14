package com.practicesoftwaretesting.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.practicesoftwaretesting.pages.LoginPage;

import io.github.bonigarcia.wdm.WebDriverManager;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
class LoginFlowTest {

    private static final String VALID_EMAIL = "customer@practicesoftwaretesting.com";
    private static final String VALID_PASSWORD = "welcome01";
    private static final String WRONG_PASSWORD = "wrongpassword";
    private static final String UNKNOWN_EMAIL = "unknown.user@example.com";
    private static final String MALFORMED_EMAIL = "notanemail";
    private static final String WHITESPACE_ONLY = "   ";

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        if (!"1".equals(System.getenv("HEADED"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1280,900");
        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver).open();
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Positive: valid customer reaches account page")
    void validCustomerCanLogin() {
        loginPage.login(VALID_EMAIL, VALID_PASSWORD);

        loginPage.waitUntilUrlContains("/account");
        assertTrue(loginPage.getCurrentUrl().contains("/account"));
    }

    @Test
    @DisplayName("Negative: wrong password shows login error and stays on login")
    void wrongPasswordShowsAuthError() {
        loginPage.login(VALID_EMAIL, WRONG_PASSWORD);

        assertTrue(loginPage.isLoginErrorVisible());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Negative: unknown email shows login error and stays on login")
    void unknownEmailShowsAuthError() {
        loginPage.login(UNKNOWN_EMAIL, VALID_PASSWORD);

        assertTrue(loginPage.isLoginErrorVisible());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Negative: blank email and password show required-field errors")
    void blankEmailAndPasswordShowValidationErrors() {
        loginPage.clickLogin();

        assertEquals("Email is required", loginPage.getEmailErrorText());
        assertEquals("Password is required", loginPage.getPasswordErrorText());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Negative: blank password shows password required error")
    void blankPasswordShowsValidationError() {
        loginPage.enterEmail(VALID_EMAIL);
        loginPage.clickLogin();

        assertEquals("Password is required", loginPage.getPasswordErrorText());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Negative: blank email shows email required error")
    void blankEmailShowsValidationError() {
        loginPage.enterPassword(VALID_PASSWORD);
        loginPage.clickLogin();

        assertEquals("Email is required", loginPage.getEmailErrorText());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Boundary: email without @ shows email validation error")
    void malformedEmailShowsValidationError() {
        loginPage.login(MALFORMED_EMAIL, VALID_PASSWORD);

        assertTrue(loginPage.isEmailErrorVisible());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Boundary: 256-character password shows length validation and stays on login")
    void extremelyLongPasswordIsHandled() {
        String longPassword = "a".repeat(256);
        loginPage.login(VALID_EMAIL, longPassword);

        assertEquals("Password length is invalid", loginPage.getPasswordErrorText());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }

    @Test
    @DisplayName("Boundary: whitespace-only credentials show email validation error")
    void whitespaceOnlyCredentialsFail() {
        loginPage.login(WHITESPACE_ONLY, WHITESPACE_ONLY);

        assertTrue(loginPage.isEmailErrorVisible());
        assertTrue(loginPage.getCurrentUrl().contains("/auth/login"));
    }
}
