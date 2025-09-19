package com.thetestingacademy.ex10_Action_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Lab33_ActionClass {

    @Test
    public void test_spiceJet_From(){
        WebDriver driver = new ChromeDriver();
        String URL = "https://www.spicejet.com/";
        driver.get(URL);
        driver.manage().window().maximize();

//        WebElement source = driver.findElement(By.xpath("//div[@data-testid=\"to-testID-origin\"]/div/div/input"));
//
//        //move to the Element
//        //click
//        //sendKeys
//        Actions actions = new Actions(driver);
//        actions.moveToElement(source).click().sendKeys("BLR").build().perform();
//
//        WebElement destination = driver.findElement(By.xpath("//div[@data-testid=\"to-testID-destination\"]/div/div/input"));
//        actions.moveToElement(destination).click().sendKeys("DEL").build().perform();
//
WebElement source = driver.findElement(By.xpath("//div[@data-testid=\"to-testID-origin\"]/div/div/input"));
WebElement destination = driver.findElement(By.xpath("//div[@data-testid=\"to-testID-destination\"]/div/div/input"));
Actions actions = new Actions(driver);
actions.moveToElement(source).click().sendKeys("BLR").moveToElement(destination).sendKeys("DEL").build().perform();
driver.quit();


    }
}
