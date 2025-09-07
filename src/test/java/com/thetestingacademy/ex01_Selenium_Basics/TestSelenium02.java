package com.thetestingacademy.ex01_Selenium_Basics;

import io.qameta.allure.Description;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium02 {

    @Test
    @Description("Open the app.vwo.com and verify the title!")
    public void test_Selenium02(){
         //Open the URL
        FirefoxDriver driver = new FirefoxDriver();

        //new EdgeDriver(); -> POST Request(Browser Driver) (localhost: XXXXX),
        //Create New session Endpoint - 16 digit Unique ID is also created.

        //Get the title
        driver.get("https://app.vwo.com");
        //Verify the title
        Assert.assertEquals(driver.getTitle(),"Login - VWO");

        //POST request to close all the tabs in the browser
        driver.quit();
    }
}
