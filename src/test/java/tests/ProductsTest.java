package tests;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.ProductCardPage;
import utils.TestData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductsTest extends AuthenticatedTest{
    @Test
    public void shouldExistsProductInCartWhenAddProduct() {
        productsPage.addToCart(TestData.BACKPACK);
        CartPage cartPage = productsPage.clickCartLink();
        assertTrue(cartPage.isProductInCart(TestData.BACKPACK));
    }

    @Test
    public void shouldRemoveBtnDisplayedWhenAddProductToCart() {
        productsPage.addToCart(TestData.BACKPACK);
        assertTrue(productsPage.isRemoveButtonDisplayed(TestData.BACKPACK));
    }

    @Test
    public void shouldRemoveProductFromCart() {
        productsPage.addToCart(TestData.BACKPACK);
        productsPage.removeFromCart(TestData.BACKPACK);
        CartPage cartPage = productsPage.clickCartLink();
        assertFalse(cartPage.isProductInCart(TestData.BACKPACK));
    }

    @Test
    public void shouldSortProductsInAscendingOrder() {
        productsPage.selectFilterOption("az");
        List<String> actualNameList = productsPage.getProductNamesList();
        List<String> sortedNameList = new ArrayList<>(actualNameList);
        Collections.sort(sortedNameList);
        assertEquals(sortedNameList, actualNameList);
        assertEquals(TestData.PRODUCT_AMOUNT, actualNameList.size());
    }

    @Test
    public void shouldSortProductsInDescendingOrder() {
        productsPage.selectFilterOption("za");
        List<String> actualNameList = productsPage.getProductNamesList();
        List<String> sortedNameList = new ArrayList<>(actualNameList);
        Collections.sort(sortedNameList, Collections.reverseOrder());
        assertEquals(sortedNameList, actualNameList);
        assertEquals(TestData.PRODUCT_AMOUNT, actualNameList.size());
    }

    @Test
    public void shouldSortProductByAscendingPrice() {
        productsPage.selectFilterOption("lohi");
        List<Double> actualPriceList = productsPage.getPriceList();
        List<Double> sortedPriceList = new ArrayList<>(actualPriceList);
        Collections.sort(sortedPriceList);
        assertEquals(sortedPriceList, actualPriceList);
        assertEquals(TestData.PRODUCT_AMOUNT, actualPriceList.size());
    }

    @Test
    public void shouldSortProductsByDescendingPrice() {
        productsPage.selectFilterOption("hilo");
        List<Double> actualPriceList = productsPage.getPriceList();
        List<Double> sortedPriceList = new ArrayList<>(actualPriceList);
        Collections.sort(sortedPriceList, Collections.reverseOrder());
        assertEquals(sortedPriceList, actualPriceList);
        assertEquals(TestData.PRODUCT_AMOUNT, actualPriceList.size());
    }

    @Test
    public void cartCounterShouldBeOneWhenOneProductAddedToCart() {
        productsPage.addToCart(TestData.BACKPACK);
        assertEquals(1, productsPage.getBadgeValue());
    }

    @Test
    public void cartCounterShouldBeSixWhenSixProductsAddedToCart() {
        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.BIKE);
        productsPage.addToCart(TestData.FLEECE);
        productsPage.addToCart(TestData.ONESIE);
        productsPage.addToCart(TestData.T_SHIRT);
        productsPage.addToCart(TestData.T_SHIRT_RED);
        assertEquals(TestData.PRODUCT_AMOUNT, productsPage.getBadgeValue());
    }

    @Test
    public void shouldNavigateToCorrectProductCardWhenClickingTitle() {
        ProductCardPage productCardPage = productsPage.clickProductName(TestData.ONESIE);
        assertEquals(TestData.ONESIE, productCardPage.getProductName());
        assertEquals(TestData.ONESIE_PRICE, productCardPage.getPrice());
    }

    @Test
    public void shouldNavigateToCorrectProductCardWhenClickingImage() {
        ProductCardPage productCardPage = productsPage.clickProductImage(TestData.T_SHIRT_RED);
        assertEquals(TestData.T_SHIRT_RED, productCardPage.getProductName());
        assertEquals(TestData.T_SHIRT_RED_PRICE, productCardPage.getPrice());
    }

    @Test
    public void cartCountNotDisplayedWhenAllProductsRemovedFromCart() {
        productsPage.addToCart(TestData.BACKPACK);
        productsPage.addToCart(TestData.ONESIE);
        assertEquals(2, productsPage.getBadgeValue());
        productsPage.removeFromCart(TestData.BACKPACK);
        productsPage.removeFromCart(TestData.ONESIE);
        assertFalse(productsPage.isCartBadgeDisplayed());
    }

}
