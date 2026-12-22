package com.smartliving.tests;

import com.smartliving.pages.SmartLivingLoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SmartLivingLoginLogoutTest {
    private WebDriver driver;
    private SmartLivingLoginPage loginPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new SmartLivingLoginPage(driver);
    }

    @DataProvider(name = "loginMatrix")
    public Object[][] loginMatrix() {
        // Replace these with your actual test mobile numbers
        return new Object[][] {
             //   { "New User - Non-Jio Number",      "9800000001" },
               // { "New User - Jio Number",          "7000000001" },
                { "Existing User - Non-Jio Number", "9876543210" }
                //{ "Existing User - Jio Number",     "7000000002" }
        };
    }

    @Test(dataProvider = "loginMatrix")
    public void testLoginAndLogout(String scenario, String mobileNumber) {
        System.out.println("Running scenario: " + scenario);

        // 1. Open https://smartliving.jio.com and request OTP
        loginPage.open();
        loginPage.enterMobileAndRequestOtp(mobileNumber);

        // 2. Wait up to 2 minutes for manual OTP entry; passes immediately once login succeeds
        System.out.println("Waiting up to 2 minutes for OTP entry in Chrome for: " + mobileNumber);
        boolean loggedIn = loginPage.waitForManualOtpAndLogin(2);
        Assert.assertTrue(loggedIn,
                "Login did not complete within 2 minutes for scenario: " + scenario);

        System.out.println("Login succeeded for: " + scenario);
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}