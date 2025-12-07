package Pages.Product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.NoSuchElementException;

public class Productsearch {

     WebDriver driver;

     By searchPageContainer = By.id("product-search");
     By searchHeader = By.cssSelector("#content h1");
     // By productList = By.id("product-list");
     By noProductMessage = By.xpath("//h2[contains(text(),'There is no product')]");

    public Productsearch(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isSearchPageVisible() {
        try {
            return driver.findElement(searchPageContainer).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isSearchHeaderVisible(String keyword) {
        try {
            return driver.findElement(searchHeader).getText().contains(keyword);
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isProductVisible(String productName) {
        try {
            WebElement product = driver.findElement(By.xpath("//div[@id='product-list']//a[contains(text(),'" + productName + "')]"));
            return product.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isNoProductMessageVisible(String message) {
        try {
            WebElement msg = driver.findElement(noProductMessage);
            return msg.getText().contains(message);
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}


