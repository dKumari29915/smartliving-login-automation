package com.smartliving.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SmartLivingLoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://smartliving.jio.com";

    // Sample locators - inspect https://smartliving.jio.com in Chrome DevTools (F12) and update if needed
    //private final By mobileInput    = By.cssSelector("input[type='tel'], input[name*='mobile' i], input[placeholder*='mobile' i]");
   // private final By sendOtpButton  = By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'otp') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'continue') or @type='submit']");
    private final By otpInput       = By.cssSelector("input[type='number'], input[name*='otp' i], input[placeholder*='otp' i]");
    private final By verifyLoginBtn = By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'verify') or contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'login') or @type='submit']");
   // private final By profileMenuBtn = By.cssSelector("[aria-label*='profile' i], .profile-icon, .user-menu");
    //private final By logoutButton   = By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logout')] | //a[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logout')]");

    // Exact locators from https://smartliving.jio.com
    private final By mobileInput    = By.id("phoneNumber");
    private final By sendOtpButton  = By.cssSelector("button.custom-otp[type='submit']");

    // Placeholder locators for after login (inspect the logged-in page and update if needed)
   // private final By profileMenuBtn = By.cssSelector("[aria-label*='profile' i], .profile-icon, .user-menu");
    //private final By logoutButton   = By.xpath("//button[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logout')] | //a[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'logout')]");

    // Exact locators from https://smartliving.jio.com
    private final By profileMenuBtn = By.id("headerDropdown");
    private final By logoutButton   = By.id("logoutButton");


    public SmartLivingLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void enterMobileAndRequestOtp(String mobileNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput)).clear();
        driver.findElement(mobileInput).sendKeys(mobileNumber);
        wait.until(ExpectedConditions.elementToBeClickable(sendOtpButton)).click();
    }

    public void enterOtpAndLogin(String otp) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(otpInput)).sendKeys(otp);
        wait.until(ExpectedConditions.elementToBeClickable(verifyLoginBtn)).click();
    }

    public boolean isUserLoggedIn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(profileMenuBtn)).isDisplayed();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(profileMenuBtn)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    public boolean isReturnedToLoginPage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(mobileInput)).isDisplayed();
    }
    public boolean waitForManualOtpAndLogin(int timeoutMinutes) {
        String loginUrl = driver.getCurrentUrl();
        WebDriverWait otpWait = new WebDriverWait(driver, Duration.ofMinutes(timeoutMinutes));

        // Returns true the instant login completes (either URL changes or the #phoneNumber box disappears)
        return otpWait.until(d ->
                !d.getCurrentUrl().equals(loginUrl) ||
                        d.findElements(mobileInput).isEmpty()
        );
    }
}