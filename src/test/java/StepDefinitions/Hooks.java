package StepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import Pages.HomePage;
import Pages.Product.ProductInfo;
import Pages.Product.Productsearch;

public class Hooks {

    public static WebDriver driver;
    public static WebDriverWait wait;

    public static HomePage homePage;
    public static Productsearch productsearch;
    public static ProductInfo productInfo;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        homePage = new HomePage(driver);
        productsearch = new Productsearch(driver);
        productInfo = new ProductInfo(driver);
    }

    @After
    public void CloseBroswer(){
        driver.quit();
        }
    }
