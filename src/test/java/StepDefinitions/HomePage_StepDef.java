package StepDefinitions;

import Pages.HomePage;
import Pages.Product.Productsearch;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage_StepDef {
    WebDriver driver;
    HomePage homePage;
    Productsearch productsearch;

    @Given("User in home page")
    public void user_in_home_page() {
        driver = Hooks.driver;
        driver.get("http://localhost/opencart/");
        homePage = new HomePage(driver);

        productsearch = new Productsearch(driver);

        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("localhost/opencart"),
                "Not on OpenCart homepage. Current URL: " + actualUrl);
    }

    @When("user search for {string} in the search bar")
    public void user_search_for_in_the_search_bar(String productName) {
        homePage.enterSearchTerm(productName);
    }

    @And("click on search icon \\(or presses Enter)")
    public void clickOnSearchIconOrPressesEnter() {
        homePage.clickSearchButton();

    }

    @Then("user redirected to product search page")
    public void user_redirected_to_product_search_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("route=product/search"),
                "User not redirected to product search page. Current URL: " + driver.getCurrentUrl());
    }

    @When("user search for {string}")
    public void user_search_for(String productName) {
        homePage.enterSearchTerm(productName);
    }

    @And("click on search icon")
    public void click_on_search_icon() {
        homePage.clickSearchButton();
    }


    @Then("verify that search result message is {string}")
    public void verify_search_result_message(String expectedMessage) {
        boolean resultFound = productsearch.isNoProductMessageVisible(expectedMessage)
                || productsearch.isProductVisible(expectedMessage);
        Assert.assertTrue(resultFound, "Expected message not found: " + expectedMessage);
    }

    @Then("verify that no product exists for {string}")
    public void verify_that_no_product_exists_for(String productName) {
        Assert.assertTrue(productsearch.isNoProductMessageVisible(
                        "There is no product that matches the search criteria."),
                "No product message not visible for: " + productName);
    }

    @Then("user redirected to product search page from home {string}")
    public void userRedirectedToProductSearchPage(String expectedMessage) {

        final String expected = expectedMessage == null ? "" : expectedMessage.trim();
        final String NO_PRODUCT_MSG = "There is no product that matches the search criteria.";


        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("route=product/search"),
                "User not redirected to product search page. Current URL: " + url);

        if (expected.equalsIgnoreCase(NO_PRODUCT_MSG)) {
            boolean noResultsShown = productsearch.isNoProductMessageVisible(NO_PRODUCT_MSG);
            Assert.assertTrue(noResultsShown,
                    "Expected 'no product' message not visible. Expected: " + NO_PRODUCT_MSG);

        } else {

            boolean productShown = productsearch.isProductVisible(expected);
            Assert.assertTrue(productShown,
                    "Expected product not found in results: " + expected);


        }
    }
}
