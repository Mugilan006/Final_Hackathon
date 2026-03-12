package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utils.WaitUtils;

public class CartPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By cartProductName = By.xpath("//a[contains(@class,'_2Kn22P')]");
    private By cartPrice = By.xpath("//span[contains(@class,'LAlF6k')]");
    private By placeOrderBtn = By.xpath("//span[text()='Place Order']");

    public CartPage(WebDriver driver){

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public String getCartProductName(){

        return wait.waitForElementVisible(cartProductName).getText();
    }

    public String getCartProductPrice(){

        return wait.waitForElementVisible(cartPrice).getText();
    }

    public boolean verifyPriceConsistency(String productPrice,String cartPrice){

        return cartPrice.contains(productPrice.replace("₹",""));
    }

    public void refreshCart(){

        driver.navigate().refresh();
    }

    public boolean verifyCartPersistence(){

        return wait.waitForElementVisible(cartProductName).isDisplayed();
    }

    public void proceedToCheckout(){

        wait.waitForElementClickable(placeOrderBtn).click();
    }
}