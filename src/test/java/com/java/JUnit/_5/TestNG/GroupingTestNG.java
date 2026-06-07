package com.java.JUnit._5.TestNG;

import org.testng.annotations.Test;

public class GroupingTestNG {

    @Test(groups = {"Farvision"})
    void test1()
    {
        System.out.println("test1....");
    }

    @Test(groups = {"regression"})
    void test2(){
        System.out.println("test2....");
    }

    @Test(groups = {"regression"})
    void test3(){
        System.out.println("test3....");
    }

    @Test(groups = {"regression","Farvision"})
    void test4(){
        System.out.println("test4....");

    }
}
