package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductCardPage extends NavigationPage {
    private By backLink = By.id("back-to-products");
    private By img = By.className("inventory_details_img");
    private By title = By.xpath("//div[contains(@class, 'inventory_details_name')]");
    private By description = By.xpath("//div[@data-test='inventory-item-desc']");
    private By price = By.className("inventory_details_price");
    private By addBtn = By.id("add-to-cart");
    private By removeBtn = By.id("remove");

    public ProductCardPage(WebDriver driver) {
        super(driver);
    }

    public ProductsPage clickBackLink() {
        click(backLink);
        return new ProductsPage(driver);
    }

    public String getImageSource() {
        return find(img).getAttribute("src");
    }

    public String getProductName() {
        return find(title).getText();
    }

    public String getDescription() {
        return find(description).getText();
    }

    public double getPrice() {
        return Double.parseDouble(find(price).getText().replace("$", ""));
    }


    public boolean isAddBtnDisplayed() {
        List<WebElement> addBtnList = finds(addBtn);
        return addBtnList.size() > 0;

    }

    public boolean isRemoveBtnDisplayed() {
        List<WebElement> removeBtnList = finds(removeBtn);
        return removeBtnList.size() > 0;
        }


    public void clickAddToCart() {
        if (isAddBtnDisplayed()) {
            click(addBtn);
        } else {
            throw new RuntimeException("Add to cart isn't displayed");
        }
    }

    public void clickRemove() {
        if (isRemoveBtnDisplayed()) {
            click(removeBtn);
        } else {
            throw new RuntimeException("Remove button isn't displayed");
        }
    }

}
