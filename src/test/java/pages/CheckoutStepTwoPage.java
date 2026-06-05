package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckoutStepTwoPage extends NavigationPage{
    private By pageTitle = By.className("title");
    private By productName = By.xpath("//div[@class='inventory_item_name']");
    private By cardNumber = By.xpath("//div[@data-test='payment-info-value']");
    private By shipping = By.xpath("//div[@data-test='shipping-info-value']");
    private By subTotal = By.xpath("//div[@data-test='subtotal-label']");
    private By tax = By.xpath("//div[@data-test='tax-label']");
    private By total = By.xpath("//div[@data-test='total-label']");
    private By cancelBtn = By.id("cancel");
    private By finishBtn = By.id("finish");


    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return find(pageTitle).getText();
    }

    private List<WebElement> listProductNamesInCart() {
        return finds(productName);
    }

    private WebElement findProductName(String name) {
        List<WebElement> listOfProductsNames= listProductNamesInCart();
        for (WebElement element: listOfProductsNames) {
            if (name.equals(element.getText())) {
                return element;
            }
        }
        throw new RuntimeException("Element is not found");
    }

    public double getProductPrice(String name) {
       WebElement element = findProductName(name);
       WebElement price = element.findElement(By
               .xpath("ancestor::div[@class='cart_item']//div[@class='inventory_item_price']"));
       return Double.parseDouble(price.getText().replace("$","").strip());
    }

    public int getProductQuantity(String name) {
        WebElement element = findProductName(name);
        WebElement quantity = element.findElement(By
                .xpath("ancestor::div[@class = 'cart_item']//div[@class='cart_quantity']"));
        return Integer.parseInt(quantity.getText());
    }

    public String getCardNumber() {
        return find(cardNumber).getText().strip();
    }

    public String getShipping() {
        return find(shipping).getText();
    }

    private double convertStringToDouble(String string) {
        return Double.parseDouble(string.substring(string.indexOf("$") + 1));
    }

    public double getSubTotal() {
       String string =  find(subTotal).getText();
       return convertStringToDouble(string);
    }

    public double getTax() {
        String string = find(tax).getText();
        return convertStringToDouble(string);
    }

    public double getTotal() {
        String string = find(total).getText();
        return convertStringToDouble(string);
    }

    public ProductsPage clickCancelBtn() {
        click(cancelBtn);
        return new ProductsPage(driver);
    }

    public CheckoutCompletePage clickFinishBtn() {
        click(finishBtn);
        return new CheckoutCompletePage(driver);
    }
}
