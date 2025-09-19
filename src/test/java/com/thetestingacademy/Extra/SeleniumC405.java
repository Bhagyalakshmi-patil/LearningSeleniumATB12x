package com.thetestingacademy.Extra;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumC405 extends CommonToAll {


    @Test
    public void testBrowser(){
        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://the-internet.herokuapp.com/javascript_alerts");

//        WebElement element = driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']"));
//        WebElement element = driver.findElement(By.xpath("//button[@onclick=\"jsConfirm()\"]"));
          WebElement element = driver.findElement(By.xpath("//button[@onclick=\"jsPrompt()\"]"));
          element.click();


        Alert alert = driver.switchTo().alert();
//        String alertText = alert.getText();
//        System.out.println(alertText);

        alert.sendKeys("Bhagya");
        alert.accept();

        String result = driver.findElement(By.id("result")).getText();
        System.out.println(result);

        closeBrowser(driver);
    }
}
