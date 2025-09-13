package com.thetestingacademy.ex03_Selenium_Locators;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestSelenium17_Project_Locators_Selenium__ID_CLASSNAME_NAME {

    @Description("TC#1 - verify that with invalid login, error message is displayed")
    @Owner("Bhagya")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void test_vwo_login_invalid_login() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://app.vwo.com");

        //Maximize
        driver.manage().window().maximize();
        //step1 : Find the email id and enter the admin@admin.com
        //step2 : Find the pwd , enter the 1234
        //step3 : Find the submit and click on the button
        //step4 : wait sometime
        //step5 : verify the message error message

//  step1      <input type = "email" class="text-input W(100%)" name = "username" id = "login-username"
//        data - qa = "hocewoqisi" fdprocessedid = "770ic" >

        WebElement email_input_box = driver.findElement(By.id("login-username"));
        email_input_box.sendKeys("admin@admin.com");

//  step2      <input type = "password" class="text-input W(100%)" name = "password" id = "login-password"
//        data - qa = "jobodapuxe" fdprocessedid = "d9kqku" >

        WebElement password_input_box = driver.findElement(By.name("password"));
        password_input_box.sendKeys("12345");


//  step3     <button type = "submit" id = "js-login-btn" class="btn btn--primary btn--inverted W(100%) H(48px) Fz(16px)"
//        onclick = "login.login(event)" data - qa = "sibequkica" fdprocessedid = "0tv20o" >
//                < span class="icon loader hidden" data - qa = "zuyezasugu" > < / span >
//                < span data - qa = "ezazsuguuy" > Sign in < / span >
//                < / button >
        WebElement button = driver.findElement(By.id("js-login-btn"));
        button.click();

// step4
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

//step5
//<div class="notification-box-description" id = "js-notification-box-msg" data - qa = "rixawilomi" > Your
//        email, password, IP address or location did not match</div >

        WebElement error_message = driver.findElement(By.id("js-notification-box-msg"));
        System.out.println(error_message.getText());
        Assert.assertEquals(error_message.getText(),"Your email, password, IP address or location did not match");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        driver.quit();
    }
}
