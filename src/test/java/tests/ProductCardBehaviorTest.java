package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.ProductCardPage;
import pages.ProductsPage;
import utils.TestData;

import static org.junit.jupiter.api.Assertions.*;

public class ProductCardBehaviorTest extends AuthenticatedTest {
protected ProductCardPage productCardPage;

    @BeforeEach
    public void initFleecePage() {
       productCardPage = productsPage.clickProductName(TestData.FLEECE);
    }

    @Test
    public void shouldAddProductToCartWhenClickAddBtn() {
        productCardPage.clickAddToCart();
        CartPage cartPage = productCardPage.clickCartLink();
        assertTrue(cartPage.isProductInCart(TestData.FLEECE));
    }

    @Test
    public void shouldDisplayRemoveBtnWhenAddedToCart() {
        productCardPage.clickAddToCart();
        assertTrue(productCardPage.isRemoveBtnDisplayed());
    }

    @Test
    public void cartCountShouldBeOneWhenProductAddedToCart() {
        productCardPage.clickAddToCart();
        assertEquals(1, productCardPage.getBadgeValue());
    }

    @Test
    public void shouldRemoveProductFromCartWhenClickRemoveBtn() {
        productCardPage.clickAddToCart();
        assertEquals(1, productCardPage.getBadgeValue());
        productCardPage.clickRemove();
        CartPage cartPage = productCardPage.clickCartLink();
        assertFalse(cartPage.isProductInCart(TestData.FLEECE));
    }

    @Test
    public void cartCountShouldNotBeDisplayedWhenProductRemovedFromCart() {
        productCardPage.clickAddToCart();
        assertEquals(1, productCardPage.getBadgeValue());
        productCardPage.clickRemove();
        assertFalse(productCardPage.isCartBadgeDisplayed());
    }

    @Test
    public void shouldRedirectToProductsPageWhenClickBackToProductsLink() {
        ProductsPage productsPage1 = productCardPage.clickBackLink();
        assertEquals(TestData.PRODUCT_PAGE_TITLE, productsPage1.getPageTitle());
    }

    @Test
    public void cartCountShouldBeSameOnProductsPage() {
        productCardPage.clickAddToCart();
        ProductsPage productsPage1 = productCardPage.clickBackLink();
        assertEquals(1, productsPage1.getBadgeValue());
    }


}
