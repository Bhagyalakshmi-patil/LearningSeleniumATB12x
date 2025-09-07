package com.thetestingacademy.ex02_Selenium_Basics;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class TestSelenium03 {

    @Test
    public void test_Selenium01(){
        //Start and stop itself
        //If it was a selenium 3, then we have to do this.
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("https://google.com");
        //You need to setup the Driver
        System.getProperty("webdriver.gecko.driver","/path/geckodriver");


    }
}
