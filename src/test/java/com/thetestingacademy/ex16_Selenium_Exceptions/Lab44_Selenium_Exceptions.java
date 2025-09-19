package com.thetestingacademy.ex16_Selenium_Exceptions;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Lab44_Selenium_Exceptions  extends CommonToAll {

    @Test
    public void test_selenium_Exceptions(){

        WebDriver driver1 = new ChromeDriver();
        driver1.get("https://app.vwo.com/");
        try {
            driver1.findElement(By.id("pramod"));
        } catch (NoSuchElementException e) {
            e.getMessage();
        }

    }
}
