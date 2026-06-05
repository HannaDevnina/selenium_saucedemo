package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class NavigationPage extends BasePage {
    private By menu = By.id("react-burger-menu-btn");
    private By menuProductsLink = By.id("inventory_sidebar_link");
    private By menuAboutLink = By.id("about_sidebar_link");
    private By menuLogoutLink = By.id("logout_sidebar_link");
    private By menuResetLink = By.id("reset_sidebar_link");
    private By menuCrossBtn = By.id("react-burger-cross-btn");
    private By cartLink = By.xpath("//div[@id='shopping_cart_container']/a");
    private By twitter = By.xpath("//li[@class = 'social_twitter']");
    private By faceBookLink = By.xpath("//li[@class = 'social_facebook']");
    private By linkedInLink = By.xpath("//li[@class = 'social_linkedin']");
    private By cartBadge = By.xpath("//span[@class = 'shopping_cart_badge']");

    public NavigationPage(WebDriver driver){
        super(driver);
    }

    public boolean isMenuDisplayed() {
        return find(menu).isDisplayed();
    }

    public boolean isCartDisplayed() {
        return find(cartLink).isDisplayed();
    }

    public boolean isCartBadgeDisplayed() {
        return driver.findElements(cartBadge).size() > 0;
    }

    public void clickMenuButton() {
        click(menu);
    }

    public boolean isMenuProductLinkDisplayed() {
        return find(menuProductsLink).isDisplayed();
    }

    public boolean isMenuAboutLinkDisplayed() {
        return find(menuAboutLink).isDisplayed();
    }

    public boolean isMenuLogoutLinkDisplayed() {
        return find(menuLogoutLink).isDisplayed();
    }

    public boolean isMenuResetLinkDisplayed() {
        return find(menuResetLink).isDisplayed();
    }

    public boolean isMenuCrossBtnDisplayed() {
        return find(menuCrossBtn).isDisplayed();
    }

    public ProductsPage clickMenuProductsLink() {
        clickMenuButton();
        click(menuProductsLink);
        return new ProductsPage(driver);
    }

    public void clickMenuAboutLink() {
        clickMenuButton();
        click(menuAboutLink);
    }

    public LoginPage clickMenuLogoutLink() {
        clickMenuButton();
        click(menuLogoutLink);
        return new LoginPage(driver);
    }

    public void clickMenuResetLink() {
        clickMenuButton();
        click(menuResetLink);
        click(menuCrossBtn);
    }

    public CartPage clickCartLink() {
        click(cartLink);
        return new CartPage(driver);
    }

    public boolean isTwitterDisplayed() {
        return find(twitter).isDisplayed();
    }

    public boolean isFaceBookDisplayed() {
        return find(faceBookLink).isDisplayed();
    }

    public boolean isLinkedInDisplayed() {
        return find(linkedInLink).isDisplayed();
    }

    public void clickTwitter() {
        click(twitter);
    }

    public void clickFaceBook() {
        click(faceBookLink);
    }

    public void clickLinkedIn() {
        click(linkedInLink);
    }

    public int cartBadgeSize() {
       return driver.findElements(cartBadge).size();
    }

    public int getBadgeValue() {
        if (cartBadgeSize() == 0) {
            return 0;
        }
        String value = find(cartBadge).getText();
        return Integer.parseInt(value);
    }
}
