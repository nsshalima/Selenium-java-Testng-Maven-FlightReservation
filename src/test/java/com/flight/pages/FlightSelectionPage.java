package com.flight.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FlightSelectionPage {

    WebDriver driver;

    public FlightSelectionPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//input[@value='Choose This Flight'])[1]")
    WebElement chooseFlightBtn;

    public void chooseFlight() {

    System.out.println("Before Click URL : "
            + driver.getCurrentUrl());

    chooseFlightBtn.click();

    System.out.println("After Click URL : "
            + driver.getCurrentUrl());
}
}