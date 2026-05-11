package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.FlightListPage;

public class FlightSearchTest extends BaseTest {

    @DataProvider(name = "routes")
    public Object[][] routes() {
        return new Object[][]{
                {"Boston", "London"},
                {"Paris", "Rome"},
                {"Philadelphia", "Berlin"}
        };
    }

    @Test(dataProvider = "routes")
    public void searchFlights(String from, String to) {

        HomePage home = new HomePage(driver);
        home.searchFlight(from, to);

        FlightListPage list = new FlightListPage(driver);
        Assert.assertTrue(list.getFlightCount() > 0);
    }
}
