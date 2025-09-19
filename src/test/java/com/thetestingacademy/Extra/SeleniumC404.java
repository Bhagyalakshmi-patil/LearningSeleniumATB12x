package com.thetestingacademy.Extra;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class SeleniumC404 extends CommonToAll {

    @Test
    public void testBrowser(){
        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://the-internet.herokuapp.com/dropdown");

        WebElement webElement = driver.findElement(By.id("dropdown"));
        Select select = new Select(webElement);
        select.selectByVisibleText("Option 2");

        closeBrowser(driver);
    }
}
