package Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Page.CartPage;
import Page.HomePage;
import Page.ProductPage;

public class AddToCartTest extends BaseTest{

    @Test
    public void addProductToCartTest(){

        HomePage home = new HomePage(driver);
        ProductPage product = new ProductPage(driver);
        CartPage cart = new CartPage(driver);

        home.closeLoginPopup();

        home.searchProduct("Samsung Galaxy S24");

        Assert.assertTrue(home.verifySearchResults());

        product.selectProduct(3);

        product.switchToProductWindow();

        String productName = product.getProductName();
        String productPrice = product.getProductPrice();

        product.clickAddToCart();

        String cartName = cart.getCartProductName();
        String cartPrice = cart.getCartProductPrice();

        Assert.assertTrue(cartName.contains(productName));

        Assert.assertTrue(cart.verifyPriceConsistency(productPrice,cartPrice));

        cart.refreshCart();

        Assert.assertTrue(cart.verifyCartPersistence());

        cart.proceedToCheckout();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"));
    }
}