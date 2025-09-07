package com.thetestingacademy.ex02_Selenium_Basics;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestSelenium04 {
    public static void main(String[] args) {
        //Webdriver hierarchy
        //SearchContext(I) -> (2) -> webDriver(I) (10) -> RemoteWebDriver(C) (15)
        // //// -> ChromiumDriver(C) 25 -> EdgeDriver(C) - (45)

        //SearchContext - Interface - findElement, findElements - GGF
        //WebDriver -Interface - some incomplete functions - GF
        //RemoteDriver - Class - It also has some functions - F
        //ChromeDriver , Firefox driver, EdgeDriver, SafariDriver, InternetExpolrerDriver - Class - S

//        SearchContext driver = new FirefoxDriver();
//        SearchContext driver1 = new EdgeDriver();

//        WebDriver driver = new ChromeDriver();
//        RemoteWebDriver driver1 = new ChromeDriver();
//        ChromeDriver driver2 = new ChromeDriver();

        //Scenarios

        //1. Do you want to run on Chrome or Edge?
        //        ChromeDriver driver2 = new ChromeDriver();

        //2. Do you want to run on Chrome then change to Edge?
//                WebDriver driver = new ChromeDriver();
//                   driver = new EdgeDriver();  //97%
//                   driver = new FirefoxDriver(); //97%

        //3. Do you want to run on multiple browsers, aws machine? 2%
        //   RemoteWebDriver driver (with Grid) - Advance (Last 2 Sessions)




    }
}
