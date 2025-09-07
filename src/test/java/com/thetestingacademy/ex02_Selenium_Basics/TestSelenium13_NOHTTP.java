package com.thetestingacademy.ex02_Selenium_Basics;

import org.openqa.selenium.firefox.FirefoxDriver;

public class TestSelenium13_NOHTTP {
    public static void main(String[] args) {
        FirefoxDriver driver = new FirefoxDriver();
        driver.get("binge.com");   // https is important
        driver.get("https://binge.com");

        driver.quit();
    }
}
