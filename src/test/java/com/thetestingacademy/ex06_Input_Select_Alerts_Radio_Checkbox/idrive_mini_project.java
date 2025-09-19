package com.thetestingacademy.ex06_Input_Select_Alerts_Radio_Checkbox;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class idrive_mini_project extends CommonToAll {
    @Test
    public void  test_idrive(){

        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://www.idrive360.com/enterprise/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));

        WebElement user_login = driver.findElement(By.id("username"));
        user_login.sendKeys("augtest_040823@idrive.com");
        WebElement user_pwd = driver.findElement(By.id("password"));
        user_pwd.sendKeys("123456");
        WebElement btn = driver.findElement(By.id("frm-btn"));
        btn.click();

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(500));
       WebElement card_frame =  wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='CardNumberField-input-wrapper']")));
        driver.switchTo().frame(card_frame);

        WebElement card = driver.findElement(By.xpath("//div[@class='CardNumberField-input-wrapper']"));
        card.sendKeys("3863 4985 4555 5543");




    }
}
