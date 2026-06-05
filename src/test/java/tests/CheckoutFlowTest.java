package tests;


import org.junit.jupiter.api.Test;
import pages.*;
import utils.TestData;

import static org.junit.jupiter.api.Assertions.*;

    public class CheckoutFlowTest extends AuthenticatedTest{

    @Test
        public void shouldReturnCheckoutCompletePageWhenPositiveScenario() {
        productsPage.addToCart(TestData.BACKPACK);
        CartPage cartPage = productsPage.clickCartLink();
        assertTrue(cartPage.isProductInCart(TestData.BACKPACK));
        CheckoutStepOnePage checkoutStepOnePage = cartPage.clickCheckoutBtn();
        CheckoutStepTwoPage checkoutStepTwoPage = checkoutStepOnePage
                .checkoutPositive(TestData.FIRST_NAME, TestData.LAST_NAME, TestData.ZIPCODE);
        assertTrue(checkoutStepTwoPage.getTotal() != 0);
        CheckoutCompletePage checkoutCompletePage = checkoutStepTwoPage.clickFinishBtn();
        assertEquals(TestData.CHECKOUT_COMPLETE_PAGE_TITLE, checkoutCompletePage.getPageTitle());
    }
}
