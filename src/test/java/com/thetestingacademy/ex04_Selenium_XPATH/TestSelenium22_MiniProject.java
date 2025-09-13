package com.thetestingacademy.ex04_Selenium_XPATH;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestSelenium22_MiniProject extends CommonToAll {

    @Test
    public void test_idrive() throws InterruptedException {
        WebDriver driver = new EdgeDriver();
        openBrowser(driver, "https://www.idrive360.com/enterprise/login");

//        <input _ngcontent -eur - c170 = "" type = "email" id = "username" name = "username" autofocus = "" class=
//        "id-form-ctrl ng-pristine ng-valid ng-touched" fdprocessedid = "jepkmp" >

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement username= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        username.sendKeys("augtest_040823@idrive.com");

        WebElement input_pswd = driver.findElement(By.xpath("//input[@id=\"password\"]"));
        input_pswd.sendKeys("123456");

        WebElement button = driver.findElement(By.id("frm-btn"));
        button.click();

        Thread.sleep(40000);

        WebElement btn= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(), 'Upgrade Now!')]")));
        Assert.assertEquals(btn.getText(),"Upgrade Now!");
        System.out.println(btn.getText());
        try {
            Thread.sleep(40000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
  closeBrowser(driver);
    }
}
