package com.thetestingacademy.ex02_Selenium_Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestSelenium14_Close_VS_quit {
    public static void main(String[] args) {
// Close does not close the full browser tabs which we opened extra other than the mentioned in the code
        // session id != null
        WebDriver driver = new ChromeDriver();
        driver.get("https://google.com");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        driver.close();

        driver.quit(); // This will close all the tabs and session id == null
    }
}
