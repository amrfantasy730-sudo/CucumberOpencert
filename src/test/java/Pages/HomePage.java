package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    By search = By.name("search");
    By button = By.cssSelector(".btn.btn-light.btn-lg");

    public void enterSearchTerm(String productName) {
        driver.findElement(search).clear();
        driver.findElement(search).sendKeys(productName);
    }

    public void clickSearchButton() {
        driver.findElement(button).click();

    }
}
