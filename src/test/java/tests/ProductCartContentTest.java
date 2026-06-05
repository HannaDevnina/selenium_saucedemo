package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import pages.ProductCardPage;

import static org.junit.jupiter.api.Assertions.*;

public class ProductCartContentTest extends AuthenticatedTest{

    @ParameterizedTest
    @CsvFileSource(resources = "/test-data/product-content-data.csv", numLinesToSkip = 1, delimiter = '|')
    public void contentOfProductCartPageShouldBeCorrect(String productName, String productDescription, Double productPrice) {
       ProductCardPage productCardPage = productsPage.clickProductName(productName);
       assertEquals(productName, productCardPage.getProductName());
       assertEquals(productDescription, productCardPage.getDescription());
       assertEquals(Double.parseDouble(String.valueOf(productPrice)), productCardPage.getPrice());
    }
}
