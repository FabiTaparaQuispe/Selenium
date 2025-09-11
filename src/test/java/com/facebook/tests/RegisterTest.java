package com.facebook.tests;

import com.facebook.utils.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

public class RegisterTest extends BaseTest {
    @Test
    public void registerWithPhoneNumber(){

    }

    @Test
    public void registerWithEmail(){
        //xpath absolut
        //driver.findElement(By.xpath("//*[@id=\"u_0_0_3b\"]")).click();
        driver.findElement(By.xpath("//div[@class='_6ltg']/a")).click();
        /* fillout form*/
        driver.findElement(By.name("firstname")).sendKeys("Fabiola");

        WebElement lastname = driver.findElement(By.name("lastname"));
        lastname.sendKeys("Tapara");
        //driver.findElement(By.name("lastname")).sendKeys("Tapara Quispe");
        //driver.findElement(By.name("reg_email__")).sendKeys("983825222");
        driver.findElement(By.name("reg_email__")).sendKeys("ftapara@unsa.edu.pe");
        driver.findElement(By.id("password_step_input")).sendKeys("P45sw0rd");

        //working with selected

        WebElement inputMonth = driver.findElement(By.id("month"));
        Select cbMonth =  new Select(inputMonth);
        cbMonth.selectByIndex(4); //Mayo

        WebElement inputDay = driver.findElement(By.id("day"));
        Select cbDay =  new Select(inputDay);
        cbDay.selectByValue("2");

        WebElement inputYear = driver.findElement(By.id("year"));
        Select cbYear =  new Select(inputYear);
        cbYear.selectByVisibleText("1997");

        //usando xpath relativo

        WebElement gender_Content = driver.findElement(By.xpath("//span[@class='_5k_2 _5dba']"));
        gender_Content.findElement(By.xpath("//span[@class='_5k_2 _5dba']//input[@value=1]")).click();

        //en una sola linea
        //driver.findElement(By.xpath("//span[@class='_5k_2 _5dba']//input[@value=-1]")).click();
        //driver.findElement(By.xpath("//label[contains(text(),'Personalizado')]")).click();

        List<WebElement> labels = gender_Content.findElements(By.tagName("label"));
        for (WebElement webElement : labels) {
            System.out.println("The gender is: " + webElement.getText());
        }
        driver.findElement(By.partialLinkText("Más información")).click();
        driver.findElement(By.xpath("//button[contains(text(),'Registrarte')]")).click();

    }
}
