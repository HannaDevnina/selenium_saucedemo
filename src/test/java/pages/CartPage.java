package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage extends NavigationPage{
    private By cartPageTitle = By.className("title");
    private By productName = By.className("inventory_item_name");
    private By continueShoppingBtn = By.id("continue-shopping");
    private By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
         super(driver);
    }

    public String getCartPageTitle() {
        return find(cartPageTitle).getText();
    }

    private WebElement findProductNameInCart(String name) {
        List<WebElement> listProductsInCart = finds(productName);
        for (WebElement element: listProductsInCart) {
            if (name.equals(element.getText())) {
                return element;
            }
        }
        throw new RuntimeException("Element is not found");
    }

    public void removeProductFromCart(String name) {
        WebElement elementInCart =  findProductNameInCart(name);
        WebElement removeBtn = elementInCart.findElement(By
                .xpath("ancestor::div[@class='cart_item']//button"));
        removeBtn.click();
    }

    public int getProductAmount(String name) {
        WebElement elementInCart =  findProductNameInCart(name);
        WebElement amount = elementInCart.findElement(By
                .xpath("ancestor::div[@class='cart_item']/div[@class = 'cart_quantity']"));
        return Integer.parseInt(amount.getText());
    }

    public double getProductPrice(String name) {
        WebElement elementInCart =  findProductNameInCart(name);
        WebElement productPrice = elementInCart.findElement(By
                .xpath("ancestor::div[@class='cart_item']//div[@class='inventory_item_price']"));
        return Double.parseDouble(productPrice.getText().replace("$", ""));
    }

    public ProductsPage clickContinueSoppingBtn() {
        click(continueShoppingBtn);
        return new ProductsPage(driver);
    }

    public CheckoutStepOnePage clickCheckoutBtn() {
        click(checkoutBtn);
        return new CheckoutStepOnePage(driver);
    }

    public boolean isProductInCart(String name) {
        for (WebElement element: driver.findElements(productName)) { // to get empty list, not exception
            if (name.equals(element.getText())) {
                return true;
            }
        }
        return false;
    }
}
