package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Member 4: Mohamed Abdelwahab Saad - Page: Button Clicks (TC10 - TC12)
 * Each button must open a modal whose title is "Congratulations!".
 */
class ButtonClicksTests {

    WebDriver driver;
    WebDriverWait wait;

    // the visible Bootstrap modal has the class "in"
    By modalTitle = By.xpath(
            "//div[contains(@class,'modal') and contains(@class,'in')]//h4[contains(@class,'modal-title')]");

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.webdriveruniversity.com/Click-Buttons/index.html");
    }

    private String waitForModalTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle)).getText();
    }

    // TC10: normal WebElement click()
    @Test
    void tc10_webElementClick() {
        driver.findElement(By.id("button1")).click();
        assertEquals("Congratulations!", waitForModalTitle());
    }

    // TC11: real JavaScript click using JavascriptExecutor
    @Test
    void tc11_javaScriptClick() {
        WebElement button = driver.findElement(By.id("button2"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        assertEquals("Congratulations!", waitForModalTitle());
    }

    // TC12: Action Move & Click using the Actions class
    @Test
    void tc12_actionMoveAndClick() {
        WebElement button = driver.findElement(By.id("button3"));
        new Actions(driver).moveToElement(button).click().perform();
        assertEquals("Congratulations!", waitForModalTitle());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
