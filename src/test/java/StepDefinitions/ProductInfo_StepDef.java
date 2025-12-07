package StepDefinitions;

import Pages.Product.ProductInfo;
import io.cucumber.java.en.*;
import org.testng.Assert;

import static StepDefinitions.Hooks.driver;

public class ProductInfo_StepDef {

    ProductInfo productInfo = new ProductInfo(driver);

    @Given("user is on the Monitors category page")
    public void userIsOnTheMonitorsCategoryPage() {

        driver.get("http://localhost/opencart/index.php?route=product/category&path=25_28");

        ProductInfo productInfo = new ProductInfo(driver);
        Assert.assertTrue(productInfo.isProductTitleVisible("Monitors"),
                "Monitors category page not loaded correctly.");
    }

    @Then("product details page for {string} is displayed")
    public void product_details_page_is_displayed(String productName) {
        Assert.assertTrue(productInfo.isProductTitleVisible(productName),
                "Product title not visible or incorrect.");
    }

    @Then("product code should be {string}")
    public void product_code_should_be(String expectedCode) {
        Assert.assertTrue(productInfo.isProductCodeCorrect(expectedCode),
                "Product code mismatch.");
    }

    @Then("availability should be {string}")
    public void availability_should_be(String expectedStatus) {
        Assert.assertTrue(productInfo.isAvailabilityCorrect(expectedStatus),
                "Availability status mismatch.");
    }

    @Then("price should be {string}")
    public void price_should_be(String expectedPrice) {
        Assert.assertTrue(productInfo.isPriceCorrect(expectedPrice),
                "Price mismatch.");
    }

    @Then("ex tax price should be {string}")
    public void ex_tax_price_should_be(String expectedTax) {
        Assert.assertTrue(productInfo.isExTaxCorrect(expectedTax),
                "Ex Tax price mismatch.");
    }
}
