package StepDefinitions;


import Pages.Product.Productsearch;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.testng.Assert;

import static StepDefinitions.Hooks.driver;

public class ProductSearch_StepDef {

    Productsearch productsearch = new Productsearch(driver);

    @Then("user redirected to product search page from search")
    public void userRedirectedToProductSearchPageFromSearch() {
        Assert.assertTrue(productsearch.isSearchPageVisible(),
                "User not redirected to product search page.");
    }

    @Then("verify that search result message is {string}")
    public void verify_that_search_result_message_is(String expectedMessage) {
        Assert.assertTrue(productsearch.isSearchHeaderVisible(expectedMessage),
                "Search header does not contain: " + expectedMessage);
    }

    @Then("verify that product {string} is visible in results")
    public void verify_that_product_is_visible_in_results(String productName) {
        Assert.assertTrue(productsearch.isProductVisible(productName),
                "Product not visible in search results: " + productName);
    }

    @Then("verify that no product message is {string}")
    public void verify_that_no_product_message_is(String expectedMessage) {
        Assert.assertTrue(productsearch.isNoProductMessageVisible(expectedMessage),
                "No product message not visible or incorrect. Expected: " + expectedMessage);
    }

    @Then("verify that {string} section is visible")
    public void verify_that_section_is_visible(String sectionText) {
        Assert.assertTrue(driver.findElement(
                        By.xpath("//h2[contains(text(),'" + sectionText + "')]")).isDisplayed(),
                "Section not visible: " + sectionText);
    }

    @Then("verify that display control options are visible")
    public void verify_that_display_control_options_are_visible() {
        Assert.assertTrue(driver.findElement(By.id("display-control")).isDisplayed(),
                "Display control options are not visible.");
    }

}
