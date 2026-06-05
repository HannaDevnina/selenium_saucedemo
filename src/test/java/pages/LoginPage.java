package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.StringUtils;

import java.util.List;

public class LoginPage extends BasePage {
private By userNameField = By.id("user-name");
private By passwordField = By.id("password");
private By buttonLogIn = By.id("login-button");
private By errorMessage = By.xpath("//h3[@data-test='error']");
private By errorUserNameIcon = By.xpath("//input[@id = 'user-name']/following-sibling::*[local-name()='svg']");
private By errorPasswordIcon = By.xpath("//input[@id = 'password']/following-sibling::*[local-name()='svg']");

public LoginPage(WebDriver driver) {
    super(driver);
}

public void setUserNameField(String username) {
    set(userNameField, username);
}

public void setPasswordField(String password) {
    set(passwordField, password);
}

public ProductsPage login(String username, String  password) {
    setUserNameField(username);
    setPasswordField(password);
    click(buttonLogIn);
    return new ProductsPage(driver);
}

public ProductsPage clickLoginButton() {
    click(buttonLogIn);
    return null;
}

public boolean isErrorMessageDisplayed() {
    List<WebElement> listError = finds(errorMessage);
    return listError.size() > 0;
}

public String getErrorMessage() {
    return StringUtils.normalizeErrorString(find(errorMessage).getText());

}

public boolean isErrorUserNameIconDisplayed() {
    return find(errorUserNameIcon).isDisplayed();
}

public boolean isErrorPasswordIconDisplayed() {
    return find(errorPasswordIcon).isDisplayed();
}

}
