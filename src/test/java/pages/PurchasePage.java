package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePage extends BasePage {

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    public void purchaseFlight(String name, String address, String city,
                               String state, String zip, String cardNo) {

        driver.findElement(By.id("inputName")).sendKeys(name);
        driver.findElement(By.id("address")).sendKeys(address);
        driver.findElement(By.id("city")).sendKeys(city);
        driver.findElement(By.id("state")).sendKeys(state);
        driver.findElement(By.id("zipCode")).sendKeys(zip);
        driver.findElement(By.id("creditCardNumber")).sendKeys(cardNo);

        driver.findElement(By.cssSelector("input[type='submit']")).click();
    }
}