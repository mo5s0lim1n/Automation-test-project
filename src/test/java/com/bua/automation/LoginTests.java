package com.test.automation;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import org.openqa.selenium.Alert;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class LoginTests {
	 private final String URL ="https://webdriveruniversity.com/Login-Portal/index.html";
	 WebDriver driver;
	 WebDriverWait wait;
	    @BeforeEach
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        driver.get("https://webdriveruniversity.com/Login-Portal/index.html");
	    } 
	    //مدخلات سليمه
	    @Test
	    public void TC07_loginWithValidCredentials() {
	        driver.get(URL);
	        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("text")));
	        username.clear();
	        username.sendKeys("webdriver");
	        WebElement password = driver.findElement(By.id("password"));
	        password.clear();
	        password.sendKeys("webdriver123");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation succeeded", alertText);
	    }
	    // بيانات غلط
	    @Test
	    public void TC08_loginWithInvalidCredentials() {
	        driver.get(URL);
	        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("text")));
	        username.clear();
	        username.sendKeys("webdriver");
	        WebElement password = driver.findElement(By.id("password"));
	        password.clear();
	        password.sendKeys("wrongpassword");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    //اسم و باسورد فاضيين
	    @Test
	    public void TC09_loginWithEmptyFields() {
	        driver.get(URL);
	        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button"))).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    //الاسم فاضي 
	    @Test
	    public void TC10_loginWithEmptyUsername() {
	        driver.findElement(By.id("password")).sendKeys("webdriver123");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    //باسورد فاضي
	    @Test
	    public void TC11_loginWithEmptyPassword() {
	        driver.findElement(By.id("text")).sendKeys("webdriver");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    //اسم غلط و باسورد صح
	    @Test
	    public void TC12_loginWithInvalidUsername() {

	        driver.findElement(By.id("text")).sendKeys("wronguser");
	        driver.findElement(By.id("password")).sendKeys("webdriver123");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    //لو المدخلات مسافات مش كلام 
	    @Test
	    public void TC13_loginWithSpaces() {

	        driver.findElement(By.id("text")).sendKeys("   ");
	        driver.findElement(By.id("password")).sendKeys("   ");
	        driver.findElement(By.id("login-button")).click();
	        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	        String alertText = alert.getText();
	        alert.accept();
	        assertEquals("validation failed", alertText);
	    }
	    @AfterEach
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

