package com.java.JUnit._5.TestNG;

import org.testng.annotations.Test;

import java.security.SecureRandom;

public class DataProviderTestNG {

    @Test(dataProvider ="LoginDataProvider",dataProviderClass = CustomDataProvider.class)
    public void login(String mail,String pwd){
        System.out.println(mail+" "+pwd);
    }

}
