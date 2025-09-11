package com.facebook.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected int TIME_OUT = 10;
    @BeforeMethod
    public void setup(){

        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIME_OUT));
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");
    }
    @AfterMethod
    public void tearDown(){
        //driver.quit();
    }
}
