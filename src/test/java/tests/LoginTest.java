package tests;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import pages.LoginPage;
import pages.ProductsPage;
import utils.TestData;


public class LoginTest extends BaseTest {
private LoginPage loginPage;

@BeforeEach
public void initLoginPage() {
    loginPage = new LoginPage(driver);
}
    @Test
    public void shouldRedirectProductsPageWhenLogInWithValidCredentials() {
        ProductsPage productsPage = loginPage.login(TestData.STANDARD_USER, TestData.STANDARD_PASSWORD);
        assertEquals(TestData.PRODUCT_PAGE_TITLE, productsPage.getPageTitle());
    }

    @ParameterizedTest(name = "Username: {0}, Password: {1} -> Expected: {2}")
    @CsvFileSource(resources = "/test-data/login-data.csv", numLinesToSkip = 1, delimiter = '|')
    public void shouldShowErrorMessageWhenLoginWithWrongCredentials(String userName, String password, String expectedError) {
    if (userName != null) {
        loginPage.setUserNameField(userName);
    }
    if (password != null) {
        loginPage.setPasswordField(password);
    }
    loginPage.clickLoginButton();
    assertTrue(loginPage.isErrorMessageDisplayed());
    assertTrue(loginPage.isErrorUserNameIconDisplayed());
    assertTrue(loginPage.isErrorPasswordIconDisplayed());
    assertEquals(expectedError, loginPage.getErrorMessage());
    }
}
