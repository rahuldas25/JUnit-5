package com.java.JUnit._5.TestNG;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Listeners.class)
public class TestListeners {

    @Test
    void test1(){
        System.out.println("Passed....");
        Assert.assertEquals("a","a");
    }
    @Test
    void test2(){
        System.out.println("Failed....");
        Assert.assertEquals("A","B");
    }
    @Test
    void test3(){
        System.out.println("Skipped.....");
        throw new SkipException("skip exception");
    }
}
