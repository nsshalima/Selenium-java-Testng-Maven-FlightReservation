package com.flight.utilities;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name="flightData")
    public Object[][] flightData()
    throws Exception {

        return ExcelUtils.getTestData();
    }
}