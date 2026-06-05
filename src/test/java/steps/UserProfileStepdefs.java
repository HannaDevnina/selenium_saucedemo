package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.ProductsPage;

import java.time.Duration;

public class UserProfileStepdefs {
    LoginPage loginPage;
    ProductsPage productsPage;
    
    @io.cucumber.java.en.Given("^User is on the landing page$")
    public void userIsOnTheLandingPage() {
        loginPage = new LoginPage(driver);
    }
    
    WebDriver driver;
    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @When("User clicks on User Registration link")
    public void userClicksOnUserRegistrationLink() {
       productsPage = loginPage.login("standard_user", "secret_sauce");
    }


    @Then("User profile page is displayed")
    public void userProfilePageIsDisplayed() {
        Assert.assertTrue(productsPage.getPageTitle().equals("Products"));
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
