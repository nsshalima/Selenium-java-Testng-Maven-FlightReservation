package com.flight.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.flight.utilities.DriverFactory;

public class BaseTest {

     public static WebDriver driver;

    @BeforeMethod
    public void setup() {

        driver = DriverFactory.initDriver();

        driver.get("https://blazedemo.com");
    }

    @AfterMethod
    public void tearDown() {

        driver.quit();
    }
}