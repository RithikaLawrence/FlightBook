package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class FlightListPage extends BasePage {

    public FlightListPage(WebDriver driver) {
        super(driver);
    }

    public int getFlightCount() {
        List flights = driver.findElements(By.xpath("//table/tbody/tr"));
        return flights.size();
    }

    public void chooseFirstFlight() {
        driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
    }
}