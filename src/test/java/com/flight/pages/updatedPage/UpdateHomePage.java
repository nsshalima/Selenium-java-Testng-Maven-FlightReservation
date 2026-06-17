package com.flight.pages.updatedPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class UpdateHomePage {

    WebDriver driver;

    public UpdateHomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "fromPort")
    WebElement fromPort;

    @FindBy(name = "toPort")
    WebElement toPort;

    @FindBy(css = "input[type='submit']")
    WebElement findFlightsBtn;

    public void searchFlight(
            String fromCity,
            String toCity) {

        new Select(fromPort)
                .selectByVisibleText(fromCity);

        new Select(toPort)
                .selectByVisibleText(toCity);

        findFlightsBtn.click();
    }
}
