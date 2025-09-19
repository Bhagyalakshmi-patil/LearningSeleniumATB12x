package com.thetestingacademy.ex17_DataDrivenTesting_POI;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Lab49_DDT_TestNG_POI_Real {
    @Test(dataProvider = "getData")
    public void test_vwo_login(String username, String password) {
        System.out.println(username + " - " + password);
    }
    @DataProvider
    public Object[][] getData(){
        //Read the data from the excel file
       //Give them in the 2D Array
        return UtilExcel.getTestDataFromExcel("sheet1");
    }
}
