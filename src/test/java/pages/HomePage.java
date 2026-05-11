package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }
    public void searchFlight(String from, String to) {
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        Select departure = new Select(driver.findElement(By.name("fromPort")));
        departure.selectByVisibleText(from);

        Select destination = new Select(driver.findElement(By.name("toPort")));
        destination.selectByVisibleText(to);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }
}