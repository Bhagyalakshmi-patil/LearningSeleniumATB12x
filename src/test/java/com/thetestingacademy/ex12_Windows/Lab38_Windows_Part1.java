package com.thetestingacademy.ex12_Windows;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.Set;

public class Lab38_Windows_Part1 {

    @Test
    public void test_windows(){
        WebDriver driver = new ChromeDriver();
        String URL = "https://the-internet.herokuapp.com/windows";
        driver.get(URL);
        driver.manage().window().maximize();

        String parent_id = driver.getWindowHandle();
        System.out.println(parent_id);
        //04D829ABBE2F149507136D2AEEEEFFDE
        WebElement link_parent = driver.findElement(By.xpath("//a[text()='Click Here']"));
        link_parent.click();

        //2 windows
        Set<String> window_handle_ids = driver.getWindowHandles();
        System.out.println(window_handle_ids);

        //How do I switch to the child window and
        //verify that there is a text with the name of new window

        for(String window:window_handle_ids) {
            driver.switchTo().window(window);
            if (driver.getPageSource().contains("New Window")) {
                System.out.println("Test Passed");
            }
        }
        driver.switchTo().window(parent_id);
    }

}
