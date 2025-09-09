package com.linkedin;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest {
    WebDriver driver;
    protected int timeout = 10;


    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        driver.get("https://www.linkedin.com/login");
    }
    @Test
    public void doLogin(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

        // Wait for fields to be visible before interacting
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .sendKeys("ftapara@unsa.edu.pe");
        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.clear();
        password.sendKeys("Cristo_3795");

        // Wait for the submit button and click
        WebElement submitButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
                
        );
        submitButton.click();
    }
    @AfterMethod
    public void tearDown(){
        driver.quit();
    }


}
