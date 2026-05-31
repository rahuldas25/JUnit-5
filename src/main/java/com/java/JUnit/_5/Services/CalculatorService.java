package com.java.JUnit._5.Services;

public class CalculatorService {
    public static int AddTwoNumbers(int a, int b){
        return a+b;
    }

    public static int ProductTwoNumbers(int a,int b){
        return a*b;
    }

    public static double DivideTwoNumbers(int a, int b){
        return a/b;
    }

    public static int AddManyNumbers(int numbers){
        int sum=0;
        for(int i=0;i<=numbers;i++){
            sum=sum+numbers;
        }
        return sum;
    }
}
