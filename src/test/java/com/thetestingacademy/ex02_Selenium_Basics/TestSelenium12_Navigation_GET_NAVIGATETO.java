package com.thetestingacademy.ex02_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium12_Navigation_GET_NAVIGATETO {

    @Description("Open the URL")
    @Test
    public void test_Selenium01() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com/"); //95%

        //use Navigation commands
        //driver.get("url") -> Navigate to a URL
        driver.navigate().to("https://binge.com");
        driver.navigate().back();
        driver.navigate().refresh();
        driver.navigate().forward();
        driver.quit();
    }
}
