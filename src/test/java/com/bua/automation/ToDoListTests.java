package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Member 1: Mohamed Ashraf Ahmed - Page: To-Do List (TC01 - TC03)
 */
class ToDoListTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.webdriveruniversity.com/To-Do-List/index.html");
    }


    @Test
    void tc01_addValidTask() {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']")));
        input.sendKeys("Study Selenium");
        input.sendKeys(Keys.ENTER);

        WebElement task = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul/li[normalize-space(.)='Study Selenium']")));

        assertTrue(task.isDisplayed());
    }


    @Test
    void tc02_markTaskCompleted() {
        By task = By.xpath("//ul/li[normalize-space(.)='Go to potion class']");
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(task));


        assertFalse(item.getAttribute("class").contains("completed"));

        item.click();

        wait.until(ExpectedConditions.attributeContains(task, "class", "completed"));
        assertTrue(driver.findElement(task).getAttribute("class").contains("completed"));
    }


    @Test
    void tc03_deleteTask() {
        By task = By.xpath("//ul/li[normalize-space(.)='Buy new robes']");
        WebElement item = wait.until(ExpectedConditions.visibilityOfElementLocated(task));


        new Actions(driver).moveToElement(item).perform();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//ul/li[normalize-space(.)='Buy new robes']//i"))).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(task));
        assertEquals(0, driver.findElements(task).size());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
