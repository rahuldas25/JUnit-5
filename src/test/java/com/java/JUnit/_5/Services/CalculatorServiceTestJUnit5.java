package com.java.JUnit._5.Services;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.validation.annotation.Validated;

public class CalculatorServiceTestJUnit5 {

    @Test
    @Validated
    public void AddTwoNumbers(){
        int actualResult = CalculatorService.AddTwoNumbers(12,45);
        int expected= 57;
        Assertions.assertEquals(expected, actualResult,"Test Failed!!");
    }
    @Test
    @Disabled
    public void AddManyNumbers(){
        int result=CalculatorService.AddManyNumbers(5);
        int expected=15;
        Assertions.assertEquals(expected, result);
    }


    @AfterAll
    public static void Cleanup(){
        System.out.println("After");
    }


}
