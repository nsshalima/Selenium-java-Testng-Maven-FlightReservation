package com.flight.tests.updatedTest;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.flight.base.BaseTest;
import com.flight.pages.FlightSelectionPage;
import com.flight.pages.updatedPage.UpdateHomePage;
import com.flight.pages.updatedPage.UpdatePurchasePage;
import com.flight.utilities.DataProviderClass;
import com.flight.pages.ConfirmationPage;

public class UpdatedFlightBookingTest extends BaseTest { 
    @Test(dataProvider="flightData",
          dataProviderClass=
          DataProviderClass.class)

    public void bookFlightSuccessfully(

            String fromCity,
            String toCity,
            String name,
            String address,
            String city,
            String state,
            String zipCode,
            String cardNumber,
            String month,
            String year,
            String cardHolder) {

        UpdateHomePage home =
                new UpdateHomePage(driver);

        home.searchFlight(
                fromCity,
                toCity);

        FlightSelectionPage flight =
                new FlightSelectionPage(driver);

        flight.chooseFlight();

        UpdatePurchasePage purchase =
                new UpdatePurchasePage(driver);

        purchase.purchaseFlight(
                name,
                address,
                city,
                state,
                zipCode,
                cardNumber,
                month,
                year,
                cardHolder);

        ConfirmationPage confirm =
                new ConfirmationPage(driver);

        Assert.assertEquals(
                confirm.getSuccessMessage(),
                "Thank you for your purchase today!"
        );
    }
}

