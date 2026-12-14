package com.practicesoftwaretesting.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    public static final String LOGIN_URL = "https://practicesoftwaretesting.com/auth/login";

    private static final By TESTING_GUIDE_BUTTON = By.xpath("//button[normalize-space()='Testing Guide']");
    private static final By CLOSE_SPLIT_SCREEN_BUTTON = By.xpath("//button[normalize-space()='✕ Close Split Screen']");
    private static final By EMAIL_INPUT = By.cssSelector("[data-test='email']");
    private static final By PASSWORD_INPUT = By.cssSelector("[data-test='password']");
    private static final By LOGIN_SUBMIT = By.cssSelector("[data-test='login-submit']");
    private static final By EMAIL_ERROR = By.cssSelector("[data-test='email-error']");
    private static final By PASSWORD_ERROR = By.cssSelector("[data-test='password-error']");
    private static final By LOGIN_ERROR = By.cssSelector("[data-test='login-error']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public LoginPage open() {
        driver.get(LOGIN_URL);
        dismissSplitScreenIfPresent();
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT));
        } catch (Exception firstAttempt) {
            dismissSplitScreenIfPresent();
            wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT));
        }
        return this;
    }

    private void dismissSplitScreenIfPresent() {
        if (!driver.findElements(EMAIL_INPUT).isEmpty()
                && driver.findElement(EMAIL_INPUT).isDisplayed()) {
            return;
        }

        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            shortWait.until(ExpectedConditions.elementToBeClickable(TESTING_GUIDE_BUTTON)).click();
            shortWait.until(ExpectedConditions.elementToBeClickable(CLOSE_SPLIT_SCREEN_BUTTON)).click();
        } catch (Exception ignored) {
            // Overlay may already be closed or absent for this session.
        }

        List<WebElement> closeButtons = driver.findElements(CLOSE_SPLIT_SCREEN_BUTTON);
        if (!closeButtons.isEmpty() && closeButtons.get(0).isDisplayed()) {
            closeButtons.get(0).click();
        }
    }

    public LoginPage enterEmail(String email) {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT));
        emailField.clear();
        emailField.sendKeys(email);
        return this;
    }

    public LoginPage enterPassword(String password) {
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_INPUT));
        passwordField.clear();
        passwordField.sendKeys(password);
        return this;
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_SUBMIT)).click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public String getEmailErrorText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_ERROR)).getText().trim();
    }

    public String getPasswordErrorText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_ERROR)).getText().trim();
    }

    public boolean isEmailErrorVisible() {
        return isVisible(EMAIL_ERROR);
    }

    public boolean isLoginErrorVisible() {
        return isVisible(LOGIN_ERROR);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public void waitUntilUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    private boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}
