package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends NavigationPage{
    private By title = By.xpath("//span[@class='title']");
    private By filter = By.xpath("//select[@class='product_sort_container']");
    private By productName = By.xpath("//div[@class='inventory_item_name ']");
    private By price = By.xpath("//div[@class='inventory_item_price']");


    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return find(title).getText();
    }

    private List<WebElement> getNameList() {
        return finds(productName);
    }

    public WebElement findProductByName(String name) {
        for (WebElement element: getNameList()) {
            if(name.equals(element.getText())) {
                return element;
            }
        }
        throw new RuntimeException("Product not found: " + name);
    }

    public void addToCart(String name) {
        WebElement element = findProductByName(name);
        WebElement button = element.findElement(By.xpath("ancestor::div[@class='inventory_item']//button"));
        button.click();
    }

    public ProductCardPage clickProductName(String name) {
        findProductByName(name).click();
        return new ProductCardPage(driver);
    }

    public ProductCardPage clickProductImage(String name) {
       WebElement element =  findProductByName(name);
       WebElement image = element.findElement(By
               .xpath("ancestor::div[@class='inventory_item']//img/parent::a"));
       image.click();
       return new ProductCardPage(driver);
    }

    public void selectFilterOption(String value) {
        WebElement filterElement = find(filter);
        Select select = new Select(filterElement);
        select.selectByValue(value);
    }

    public List<String> getProductNamesList() {
      List<WebElement> elementList =  getNameList();
      List<String> nameList = new ArrayList<>();
      for (WebElement element: elementList) {
          nameList.add(element.getText());
      }
      return nameList;
    }

    public List<Double> getPriceList() {
        List<WebElement> elementList = finds(price);
        List<Double> priceList = new ArrayList<>();
        for (WebElement element:elementList) {
            priceList.add(Double.valueOf((element.getText()).replace("$", "")));
        }
        return priceList;
    }

    private WebElement findRemoveBtn(String name) {
        WebElement element = findProductByName(name);
        WebElement parentElement = element.findElement(By.xpath("ancestor::div[@class='inventory_item']"));
       return parentElement.findElement(By
                .xpath(".//button[contains(@class, 'btn_secondary')]"));
    }

    public boolean isRemoveButtonDisplayed(String name) {
       WebElement btn = findRemoveBtn(name);
        return btn.isDisplayed();
    }

    public void removeFromCart(String productName) {
        WebElement btn =  findRemoveBtn(productName);
        btn.click();
    }
}
