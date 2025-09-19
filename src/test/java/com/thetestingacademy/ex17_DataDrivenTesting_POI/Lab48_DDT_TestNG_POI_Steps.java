package com.thetestingacademy.ex17_DataDrivenTesting_POI;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Lab48_DDT_TestNG_POI_Steps {


    @Test(dataProvider = "getData")
    public void test_vwo_login(String username, String password) {
        System.out.println(username + " - " + password);
    }

    @DataProvider
    public Object[][] getData(){
        //Read the excel file
        //Convert the data R, C into the data[][]
        //return new Object[][];
        return null;
    }
}