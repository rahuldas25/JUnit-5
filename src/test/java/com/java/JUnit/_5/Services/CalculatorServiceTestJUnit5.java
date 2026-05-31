package com.java.JUnit._5.Services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorServiceTestJUnit5 {

    @Test
    public void AddTwoNumbers(){
        int actualResult = CalculatorService.AddTwoNumbers(12,45);
        int expected= 57;
        Assertions.assertEquals(actualResult,expected,"Test Failed!!");
    }
}
