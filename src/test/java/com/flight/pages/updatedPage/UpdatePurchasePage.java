package com.flight.pages.updatedPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdatePurchasePage {

    WebDriver driver;

    public UpdatePurchasePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "inputName")
    WebElement name;

    @FindBy(id = "address")
    WebElement address;

    @FindBy(id = "city")
    WebElement city;

    @FindBy(id = "state")
    WebElement state;

    @FindBy(id = "zipCode")
    WebElement zipCode;

    @FindBy(id = "creditCardNumber")
    WebElement cardNumber;

    @FindBy(id = "creditCardMonth")
    WebElement month;

    @FindBy(id = "creditCardYear")
    WebElement year;

    @FindBy(id = "nameOnCard")
    WebElement nameOnCard;

    @FindBy(css = "input[type='submit']")
    WebElement purchaseBtn;

    public void purchaseFlight(
            String nameValue,
            String addressValue,
            String cityValue,
            String stateValue,
            String zipCodeValue,
            String cardNumberValue,
            String monthValue,
            String yearValue,
            String cardHolder) {

        name.sendKeys(nameValue);
        address.sendKeys(addressValue);
        city.sendKeys(cityValue);
        state.sendKeys(stateValue);
        zipCode.sendKeys(zipCodeValue);

        cardNumber.sendKeys(cardNumberValue);

        month.clear();
        month.sendKeys(monthValue);

        year.clear();
        year.sendKeys(yearValue);

        nameOnCard.sendKeys(cardHolder);

        purchaseBtn.click();
    }
}
