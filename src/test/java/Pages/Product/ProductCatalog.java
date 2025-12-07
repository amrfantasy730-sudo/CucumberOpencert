package Pages.Product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductCatalog {

     WebDriver driver;

     By categoryHeader = By.cssSelector("#content h1");
     By refineSearch = By.xpath("//h3[contains(text(),'Refine Search')]");
     By sortDropdown = By.name("input_sort");
     By showDropdown = By.name("limit");
     By productLink(String name) {
        return By.xpath("//div[@id='product-list']//a[contains(text(),'" + name + "')]");
    }

    public ProductCatalog(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCategoryHeaderVisible(String expectedHeader) {
        return driver.findElement(categoryHeader).getText().equalsIgnoreCase(expectedHeader);
    }

    public boolean isRefineSearchVisible() {
        return driver.findElement(refineSearch).isDisplayed();
    }

    public boolean isSortOptionPresent(String optionText) {
        return driver.findElement(sortDropdown).getText().contains(optionText);
    }

    public boolean isShowOptionPresent(String optionText) {
        return driver.findElement(showDropdown).getText().contains(optionText);
    }

    public boolean isProductVisible(String productName) {
        return driver.findElement(productLink(productName)).isDisplayed();
    }

    public void clickOnProduct(String productName) {
        driver.findElement(productLink(productName)).click();
    }
}