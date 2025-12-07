package StepDefinitions;

import Pages.Product.ProductCatalog;
import io.cucumber.java.en.*;
import org.testng.Assert;

import static StepDefinitions.Hooks.driver;

public class ProductCatalog_StepDef {

    ProductCatalog catalog = new ProductCatalog(driver);

    @Given("User navigates to {string} category page")
    public void user_navigates_to_category_page(String categoryName) {
        if (categoryName.equalsIgnoreCase("Monitors")) {
            driver.get("http://localhost/opencart/index.php?route=product/category&path=25_28");
        } else {
            throw new IllegalArgumentException("Unknown category: " + categoryName);
        }
    }

    @Then("category header should be {string}")
    public void category_header_should_be(String expectedHeader) {
        Assert.assertTrue(catalog.isCategoryHeaderVisible(expectedHeader),
                "Category header mismatch. Expected: " + expectedHeader);
    }

    @Then("refine search section should be visible")
    public void refine_search_section_should_be_visible() {
        Assert.assertTrue(catalog.isRefineSearchVisible(),
                "Refine Search section not visible.");
    }

    @Then("sort options should include {string}")
    public void sort_options_should_include(String optionText) {
        Assert.assertTrue(catalog.isSortOptionPresent(optionText),
                "Sort option not found: " + optionText);
    }

    @Then("show options should include {string}")
    public void show_options_should_include(String optionText) {
        Assert.assertTrue(catalog.isShowOptionPresent(optionText),
                "Show option not found: " + optionText);
    }

    @Then("product {string} should be visible")
    public void product_should_be_visible(String productName) {
        Assert.assertTrue(catalog.isProductVisible(productName),
                "Product not visible: " + productName);
    }

    @When("user clicks on product {string}")
    public void user_clicks_on_product(String productName) {
        catalog.clickOnProduct(productName);
    }

    @Then("user stays on the same page \\(product details not opened yet)")
    public void user_stays_on_same_page() {

        Assert.assertTrue(driver.getCurrentUrl().contains("route=product/category"),
                "User navigated away from catalog page.");
    }
}