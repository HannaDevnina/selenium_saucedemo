package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
private By userNameField = By.id("user-name");
private By passwordField = By.id("password");
private By buttonLogIn = By.id("login-button");
private By errorMessage = By.xpath("//h3[@data-test='error']");
private By errorUserNameIcon = By.xpath("//input[@id = 'user-name']/following-sibling::svg");
private By errorPasswordIcon = By.xpath("//input[@id = 'password']/following-sibling::svg");

public LoginPage(WebDriver driver) {
    super(driver);
}

public void setUserNameField(String username) {
    set(userNameField, username);
}

public void setPasswordField(String password) {
    set(passwordField, password);
}

public ProductPage login(String username, String  password) {
    setUserNameField(username);
    setPasswordField(password);
    click(buttonLogIn);
    return new ProductPage(driver);
}

public void clickLoginButton() {
    click(buttonLogIn);
}

public String getErrorMessage() {
    return find(errorMessage).getText();
}

public boolean isErrorUserNameIconDisplayed() {
    return find(errorUserNameIcon).isDisplayed();
}

public boolean isErrorPasswordIconDisplayed() {
    return find(errorPasswordIcon).isDisplayed();
}

}
