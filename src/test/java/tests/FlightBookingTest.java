package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.FlightListPage;
import pages.PurchasePage;
import pages.ConfirmationPage;

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightTest() {

        HomePage home = new HomePage(driver);
        home.searchFlight("Boston", "London");

        FlightListPage list = new FlightListPage(driver);
        Assert.assertTrue(list.getFlightCount() > 0);

        list.chooseFirstFlight();

        PurchasePage purchase = new PurchasePage(driver);
        purchase.purchaseFlight(
                "Rithika",
                "Street 1",
                "Madurai",
                "Tamil Nadu",
                "625001",
                "1234567890"
        );

        ConfirmationPage confirm = new ConfirmationPage(driver);
        Assert.assertTrue(confirm.getMessage().contains("Thank you"));
    }
}
