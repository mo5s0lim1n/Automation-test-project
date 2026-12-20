package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Member 2: Mohamed Salman Mohamed - Page: Contact Us (TC04 - TC06)
 */
class ContactUsTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.webdriveruniversity.com/Contact-Us/contactus.html");
    }

    private void fillForm(String first, String last, String email, String message) {
        driver.findElement(By.name("first_name")).sendKeys(first);
        driver.findElement(By.name("last_name")).sendKeys(last);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("message")).sendKeys(message);
    }

    private void clickSubmit() {
        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }

    private String waitForBodyText(String expectedText) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("body"), expectedText));
        return driver.findElement(By.tagName("body")).getText();
    }

    // TC04: all fields valid (EP: valid class)
    @Test
    void tc04_submitValidForm() {
        fillForm("John", "Doe", "john.doe@example.com", "Test message for automation practice");
        clickSubmit();

        String body = waitForBodyText("Thank You for your Message!");
        assertTrue(body.contains("Thank You for your Message!"));
    }

    // TC05: all fields empty (EP: invalid class - empty)
    @Test
    void tc05_submitEmptyForm() {
        clickSubmit();

        String body = waitForBodyText("all fields are required");
        assertTrue(body.contains("all fields are required"));
    }

    // TC06: email without "@" (EP: invalid class - bad email format)
    @Test
    void tc06_invalidEmailFormat() {
        fillForm("John", "Doe", "john.doe.example.com", "Test message for automation practice");
        clickSubmit();

        String body = waitForBodyText("Invalid email address");
        assertTrue(body.contains("Invalid email address"));
        assertFalse(body.contains("Thank You for your Message!"));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
