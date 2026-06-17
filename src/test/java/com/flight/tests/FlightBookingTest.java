package com.flight.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.flight.base.BaseTest;
import com.flight.pages.HomePage;
import com.flight.pages.FlightSelectionPage;
import com.flight.pages.PurchasePage;
import com.flight.utilities.ExtentManager;
import com.flight.pages.ConfirmationPage;
import org.testng.annotations.Listeners;

@Listeners(com.flight.listeners.TestListener.class)
public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightSuccessfully() {

        HomePage home =
                new HomePage(driver);

        home.searchFlight(
                "Boston",
                "London");

        FlightSelectionPage flight =
                new FlightSelectionPage(driver);

        flight.chooseFlight();

        PurchasePage purchase =
                new PurchasePage(driver);

        purchase.purchaseFlight();

        ConfirmationPage confirm =
                new ConfirmationPage(driver);

        Assert.assertEquals(
                confirm.getSuccessMessage(),
                "Thank you for your purchase today!"
        );

        Assert.assertFalse(
                confirm.getTicketId().isEmpty()
        );

        System.out.println(
                "Ticket ID : "
                + confirm.getTicketId());


         ExtentReports extent =
                ExtentManager.getReport();

        ExtentTest test =
                extent.createTest("Flight Booking Test");

        test.info("Application launched");

        test.pass("Flight booked successfully");

        extent.flush();
    }        
    
}