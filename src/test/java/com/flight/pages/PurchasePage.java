
package com.flight.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

        WebDriverWait wait =
            new WebDriverWait(driver,
            Duration.ofSeconds(10));

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.id("inputName")));
    }

    @FindBy(id="inputName")
    WebElement name;

    @FindBy(id="address")
    WebElement address;

    @FindBy(id="city")
    WebElement city;

    @FindBy(id="state")
    WebElement state;

    @FindBy(id="zipCode")
    WebElement zipCode;

    @FindBy(id="creditCardNumber")
    WebElement cardNumber;

    @FindBy(id="creditCardMonth")
    WebElement month;

    @FindBy(id="creditCardYear")
    WebElement year;

    @FindBy(id="nameOnCard")
    WebElement nameOnCard;

    @FindBy(css="input[type='submit']")
    WebElement purchaseBtn;

    public void purchaseFlight() {

        name.sendKeys("John Doe");
        address.sendKeys("New York Street");
        city.sendKeys("New York");
        state.sendKeys("NY");
        zipCode.sendKeys("10001");

        cardNumber.sendKeys("4111111111111111");

        month.clear();
        month.sendKeys("12");

        year.clear();
        year.sendKeys("2028");

        nameOnCard.sendKeys("John Doe");

        purchaseBtn.click();
    }
}