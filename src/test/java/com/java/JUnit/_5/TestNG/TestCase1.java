package com.java.JUnit._5.TestNG;


import org.testng.annotations.Test;

public class TestCase1 {

    @Test(priority=1)
    void openApp(){
        System.out.println("Application Open......");
    }

    @Test(priority = 2)
    void logIn(){
        System.out.println("login successfully...");
    }

    @Test(priority = -1)
    void logOut(){
        System.out.println("logout successfully...");
    }
}
