package com.java.JUnit._5.TestNG;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.internal.annotations.IListeners;

public class ListenersImpl implements IListeners {

    public void onStart(ITestContext arg){
        System.out.println("start test exe."+arg.getName());
    }

    public void onFinish(ITestContext arg){
        System.out.println("finish test exe...."+arg.getName());
    }

    public void onTestStart(ITestResult arg0){
        System.out.println("finish test exe...."+arg0.getName());
    }

    public void onTestSkipped(ITestResult arg0){
        System.out.println("finish test exe...."+arg0.getName());
    }

    public void onTestSuccess(ITestResult arg0){
        System.out.println("finish test exe...."+arg0.getName());
    }

    public void onFinish(ITestResult arg0){
        System.out.println("finish test exe...."+arg0.getName());
    }
}
