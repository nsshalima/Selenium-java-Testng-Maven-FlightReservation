package com.flight.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmationPage {

    WebDriver driver;

    public ConfirmationPage(WebDriver driver) {

        this.driver = driver;
    }

    public String getSuccessMessage() {

        return driver.findElement(By.tagName("h1"))
                     .getText();
    }

    public String getTicketId() {

        return driver.findElement(
                By.xpath(
                "//td[text()='Id']/following-sibling::td"))
                .getText();
    }
}