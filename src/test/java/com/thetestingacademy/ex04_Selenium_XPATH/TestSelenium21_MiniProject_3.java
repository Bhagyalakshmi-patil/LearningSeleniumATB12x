package com.thetestingacademy.ex04_Selenium_XPATH;

import com.thetestingacademy.CommonToAll;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TestSelenium21_MiniProject_3 extends CommonToAll {

    @Owner("Bhagya")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that with valid email, pass, appointment page is loaded")
    @Test
    public void test_katalon_login() throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://katalon-demo-cura.herokuapp.com");

        WebElement appointment_btn_xpath = driver.findElement(By.xpath("//a[@id=\"btn-make-appointment\"]\n"));
        appointment_btn_xpath.click();

        List<WebElement> username_input_box_xpath = driver.findElements(By.xpath("//input[@placeholder=\"Username\"]\n"));
        username_input_box_xpath.get(1).sendKeys("John Doe");

        List<WebElement> password_input_xpath = driver.findElements(By.xpath("//input[@placeholder=\"Password\"]\n"));
        password_input_xpath.get(1).sendKeys("ThisIsNotAPassword");

        WebElement btn = driver.findElement(By.xpath("//button[@id=\"btn-login\"]\n"));
        btn.click();

        Thread.sleep(3000);
        Assert.assertEquals(driver.getCurrentUrl(),"https://katalon-demo-cura.herokuapp.com/#appointment");

        WebElement make_appointment = driver.findElement(By.xpath("//h2[text()=\"Make Appointment\"]\n"));
        Assert.assertEquals(make_appointment.getText(),"Make Appointment");
        Assert.assertTrue(make_appointment.isDisplayed());


        closeBrowser(driver);

    }
}
