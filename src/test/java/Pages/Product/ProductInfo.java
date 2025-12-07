package Pages.Product;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import static StepDefinitions.Hooks.wait;

public class ProductInfo {

     WebDriver driver;

     By productTitle = By.cssSelector("#content h1");
     By productCode = By.xpath("//li[contains(text(),'Product Code')]");
     By availability = By.xpath("//li[contains(text(),'Availability')]");
     By price = By.cssSelector(".list-unstyled h2");
     By exTax = By.xpath("//li[contains(text(),'Ex Tax')]");

    public ProductInfo(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductTitleVisible(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return driver.findElement(productTitle).getText().contains(name);
    }

    public boolean isProductCodeCorrect(String code) {
        return driver.findElement(productCode).getText().contains(code);
    }

    public boolean isAvailabilityCorrect(String status) {
        return driver.findElement(availability).getText().contains(status);
    }

    public boolean isPriceCorrect(String expectedPrice) {
        return driver.findElement(price).getText().contains(expectedPrice);
    }

    public boolean isExTaxCorrect(String expectedTax) {
        return driver.findElement(exTax).getText().contains(expectedTax);
    }
}