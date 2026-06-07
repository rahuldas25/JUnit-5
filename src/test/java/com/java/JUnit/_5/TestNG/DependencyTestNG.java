package com.java.JUnit._5.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyTestNG {

    @Test
    void startCar(){
        System.out.println("Start car....");
        Assert.fail();
    }

    @Test(dependsOnMethods = {"startCar"})
    void driveCar(){
        System.out.println("drive car....");
    }

    @Test(dependsOnMethods = {"driveCar"},alwaysRun = true)
    void stopCar(){
        System.out.println("stop car.....");
    }

    @Test(dependsOnMethods = {"driveCar","stopCar"},alwaysRun = true)
    void parkCar(){
        System.out.println("park car.....");
    }
}
