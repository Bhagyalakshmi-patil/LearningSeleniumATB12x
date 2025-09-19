package com.thetestingacademy.Extra;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class SeleniumC406 extends CommonToAll {
  @Test
    public void test_checkbox() {
        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> allcheck = driver.findElements(By.cssSelector("input[type=\"checkbox\"]"));
        for (WebElement checkBox : allcheck){
            if(!checkBox.isSelected()){
                checkBox.click();
            }
        }
    }

}
