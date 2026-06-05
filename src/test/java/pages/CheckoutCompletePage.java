package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutCompletePage extends NavigationPage{
private By pageTitle = By.className("title");
private By backHomeBtn = By.id("back-to-products");
private By tick = By.xpath("//div[@id='checkout_complete_container']//img[@class='pony_express']");
private By thanksMessage = By.xpath("//div[@id='checkout_complete_container']//h2[@class='complete-header']");
private By shippingStatement = By
        .xpath("//div[@id='checkout_complete_container']/div[@class='complete-text']");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return find(pageTitle).getText();
    }

    public boolean isTickDisplayed() {
        List<WebElement> list = finds(tick);
        return list.size() > 0;
    }

    public String getThanksMessage() {
        return find(thanksMessage).getText();
    }

    public String getShippingStatement(){
        return find(shippingStatement).getText();
    }

    public ProductsPage clickBackHomeBtn() {
        click(backHomeBtn);
        return new ProductsPage(driver);
    }
    public CheckoutCompletePage waitForPageLoad() {
        find(tick);
        return this;
    }
}
