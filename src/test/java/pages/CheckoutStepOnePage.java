package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutStepOnePage extends NavigationPage {
    private By pageTitle = By.className("title");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By zipCodeField = By.id("postal-code");
    private By cancelBtn = By.id("cancel");
    private By continueBtn = By.id("continue");
    private By errorFieldIcon = By.xpath("//*[local-name()='svg']");
    private By errorMessage = By.xpath("//h3[@data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return find(pageTitle).getText();
    }

    public void enterFirstName(String firstName) {
       set(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
       set(lastNameField, lastName);
    }

    public void enterZipCode (String zipCode) {
      set(zipCodeField, zipCode);
    }

    public void clickContinueBtn() {
        click(continueBtn);
    }


    public CheckoutStepTwoPage checkoutPositive(String firstName, String lastName, String zipCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        clickContinueBtn();
        return new CheckoutStepTwoPage(driver);
    }



    public void clickCancel() {
        click(cancelBtn);
    }

    public boolean isErrorMessageDisplayed() {
        return finds(errorMessage).size() > 0;
    }

    public String getMessage() {
        if (isErrorMessageDisplayed()) {
            return find(errorMessage).getText();
        }
        throw  new RuntimeException("Element is not found");
    }

    public boolean isErrorIconsDisplayed() {
        List<WebElement> iconsList =  finds(errorFieldIcon);
        return iconsList.size() > 0;
    }
}
