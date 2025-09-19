package com.thetestingacademy.ex08_SVG_Element;

import com.thetestingacademy.CommonToAll;
import com.thetestingacademy.ex07_WaitHelper.WaitHelpers;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.util.List;

public class Lab30_SVG extends CommonToAll {

    EdgeDriver driver;

    @Description("Verify that the on search with svg icon results are visible")
    @Test
    public void test_Flipkart_Search_SVG_Icon(){

        driver = new EdgeDriver();
        String URL = "https://www.flipkart.com/search";
        driver.get(URL);
        driver.manage().window().maximize();

        WebElement search_input = driver.findElement(By.name("q"));
        search_input.sendKeys("macmini");

        List<WebElement> svgElements = driver.findElements(By.xpath("//*[name()='svg']"));
        svgElements.get(0).click();

        WaitHelpers waitHelpers = new WaitHelpers();
        waitHelpers.checkVisibility(driver,By.xpath("//div[contains(@data-id,'CPU') or contains(@data-id,'MP')]/div/a[2]"));

        List<WebElement> titleResults = driver.findElements(By.xpath("//div[contains(@data-id,'CPU') or contains(@data-id,'MP')]/div/a[2]"));
        for(WebElement title : titleResults){
            System.out.println(title.getText());
        }



        //To click on next page
        WebElement next_button_page2 = driver.findElement(By.xpath("//a[normalize-space()='2']"));
        next_button_page2.click();

         try {
             List<WebElement> titlesResults2 = driver.findElements(By.xpath("//div[contains(@data-id,'CPU') or contains(@data-id,'MP')]/div/a[2]"));
             for (WebElement title : titlesResults2) {
                 if (title.getText() != null) {
                     System.out.println(title.getText());
                 }
             }
         }catch(StaleElementReferenceException e){
        List<WebElement> titlesResults2 = driver.findElements(By.xpath("//div[contains(@data-id,'CPU') or contains(@data-id,'MP')]/div/a[2]"));
        for (WebElement title :  titlesResults2){
            if(title.getText()!= null){
                System.out.println(title.getText());
            }
            }

        }

        closeBrowser(driver);
    }
}
