package com.thetestingacademy.ex02_Selenium_Basics;

import com.thetestingacademy.CommonToAll;
import io.qameta.allure.Description;
import io.qameta.allure.Link;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium_ProjectNo1 extends CommonToAll {

    @Test
    @Description("TC# 1 - Verify that a particular text exists on the Katalon website")
    public void test_verify_text(){
         //Open the URL
        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://katalon-demo-cura.herokuapp.com");

        //Get the source code

        if(driver.getPageSource().contains("CURA Healthcare Service")) {
            System.out.println("Test case passed");
            Assert.assertTrue(true);
        }else{
            System.out.println("Test case failed");
            Assert.assertTrue(false);
        }
        //Verify the source code

       closeBrowser(driver);
    }
}
