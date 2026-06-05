package com.katalon;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class UserProfileTest {
    private WebDriver driver;
    private String baseUrl;
    private boolean acceptNextAlert = true;
    private StringBuffer verificationErrors = new StringBuffer();
    JavascriptExecutor js;

    @BeforeEach
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        baseUrl = "https://www.google.com/";
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        js = (JavascriptExecutor) driver;
    }

    @Test
    public void testUserProfile() throws Exception {
        driver.get("https://nlilaramani.github.io/");
        driver.findElement(By.linkText("User Registration")).click();
        driver.findElement(By.id("fname")).click();
        driver.findElement(By.id("fname")).clear();
        driver.findElement(By.id("fname")).sendKeys("Hanna");
        driver.findElement(By.name("lname")).clear();
        driver.findElement(By.name("lname")).sendKeys("Devnina");
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("HD");
        driver.findElement(By.name("password")).clear();
        driver.findElement(By.name("password")).sendKeys("HD123456");
        driver.findElement(By.xpath("//input[6]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Educational Qualification:'])[1]/following::select[1]")).click();
        new Select(driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Educational Qualification:'])[1]/following::select[1]"))).selectByVisibleText("Bachelors");
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Educational Qualification:'])[1]/following::textarea[1]")).click();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Educational Qualification:'])[1]/following::textarea[1]")).clear();
        driver.findElement(By.xpath("(.//*[normalize-space(text()) and normalize-space(.)='Educational Qualification:'])[1]/following::textarea[1]")).sendKeys("My comments");
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        driver.get("https://nlilaramani.github.io/success.html?lname=Devnina&password=HD123456&g=on");
        try {
            assertEquals("User Profile successfully saved.", driver.findElement(By.xpath("//*/text()[normalize-space(.)='User Profile successfully saved.']/parent::*")).getText());
        } catch (Error e) {
            verificationErrors.append(e.toString());
        }
    }

    @AfterEach
    public void tearDown() throws Exception {
        driver.quit();
        String verificationErrorString = verificationErrors.toString();
        if (!"".equals(verificationErrorString)) {
            fail(verificationErrorString);
        }
    }

    private boolean isElementPresent(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    private String closeAlertAndGetItsText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            if (acceptNextAlert) {
                alert.accept();
            } else {
                alert.dismiss();
            }
            return alertText;
        } finally {
            acceptNextAlert = true;
        }
    }
}
