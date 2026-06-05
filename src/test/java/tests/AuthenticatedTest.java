package tests;

import org.junit.jupiter.api.BeforeEach;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestData;

public class AuthenticatedTest extends BaseTest{
    private LoginPage loginPage;
    protected ProductsPage productsPage;

    @BeforeEach
    public void initLoginPageStandardUser() {
        loginPage = new LoginPage(driver);
        productsPage = loginPage.login(TestData.STANDARD_USER, TestData.STANDARD_PASSWORD);
    }
}
