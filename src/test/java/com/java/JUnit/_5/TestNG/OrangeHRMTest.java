package com.java.JUnit._5.TestNG;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;


public class OrangeHRMTest {

    WebDriver driver;

    @Test(priority=1)
    void OpenApp(){
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }

    @Test(priority = 2)
    void testLogo() throws InterruptedException{
        Thread.sleep(3000);
        WebElement status=driver.findElement(By.xpath("//div[@class='orangehrm-login-branding']/img"));
        Assert.assertTrue(status.isDisplayed(),"Not Displayed");
        System.out.println("logo displayed: "+status);

    }

    @Test(priority = 3)
    void login(){
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys("Admin");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
        String tilte=driver.getTitle();
        Assert.assertEquals("OrangeHRM123",tilte,"not matched");
    }



    @Test(priority = 4)
    void logout(){
        //driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys("admin123");
        driver.quit();
    }
}
