package com.thetestingacademy.Extra;

import com.thetestingacademy.CommonToAll;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SeleniumC407 extends CommonToAll {

    @Test
    public void test_webTable(){
        //Problem Statement
        //Who is in Google
        //Google belongs to which country
        //Find Helen bennett in which country

        WebDriver driver = new ChromeDriver();
        openBrowser(driver,"https://awesomeqa.com/webtable.html");

        //How to fetch table
        //xpath //table[@id="customers"]
        //If dynamic , then use //table[contains@id,"cust"]
        //Row, col - Number of rows and columns in the table
        int row = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr")).size();
        int col = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr[1]/th")).size();
        System.out.println(row);
        System.out.println(col);

     //   //table[@id="customers"]/tbody/tr[i]/td[j]  i - rows  j - columns
        String first_part = "//table[@id=\"customers\"]/tbody/tr[";
        String second_part = "]/td[";
        String third_part = "]";
        for(int i = 2; i <= row; i++){
             for(int j = 1; j <= col; j++){
                 String dynamic_path = first_part+i+second_part+j+third_part;
                // System.out.println(dynamic_path);
                 String data = driver.findElement(By.xpath(dynamic_path)).getText();
             //    System.out.println(data+" ");

//                 if(data.contains("Google")){
//                     String temp = dynamic_path+ "/following-sibling::td[2]";
//                     String country_google = driver.findElement(By.xpath(temp)).getText();
//                     System.out.println(country_google);

                 if(data.contains("Helen Bennett")){
                     String temp = dynamic_path+ "/following-sibling::td";
                     String country_text = driver.findElement(By.xpath(temp)).getText();
                     System.out.println(country_text);
                 }
             }
        }

    }

}
