package com.java.JUnit._5.TestNG;

import org.testng.annotations.DataProvider;

public class CustomDataProvider {

    @DataProvider(name = "LoginDataProvider")
    public Object[][] getData(){
        Object[][] data={{"abc@gmail.com","abc"},{"123@gmail.com","123"}};
        return data;
    }
}
