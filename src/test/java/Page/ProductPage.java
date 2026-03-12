package Page;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utils.WaitUtils;

public class ProductPage {

    private WebDriver driver;
    private WaitUtils wait;

    // Locators
    private By productsLocator = By.xpath("//div[contains(@class,'_1AtVbE')]//a[contains(@href,'/p/')]");

    private By productName = By.xpath("//span[contains(@class,'VU-ZEz')]");
    
    private By productPrice = By.xpath("//div[contains(@class,'Nx9bqj')]");

    private By addToCartBtn = By.xpath("//button[contains(text(),'Add to cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    /*
     * Select product from search results using index
     */
    public void selectProduct(int productIndex) {

        wait.waitForPresenceOfElement(productsLocator);

        List<WebElement> products = driver.findElements(productsLocator);

        if(products.size() >= productIndex) {

            WebElement product = products.get(productIndex - 1);

            product.click();

        } else {

            throw new RuntimeException("Requested product index not available in search results.");
        }
    }

    /*
     * Switch control to product window
     */
    public void switchToProductWindow() {

        String parentWindow = driver.getWindowHandle();

        Set<String> windows = driver.getWindowHandles();

        for(String window : windows) {

            if(!window.equals(parentWindow)) {

                driver.switchTo().window(window);

                break;
            }
        }
    }

    /*
     * Capture product name
     */
    public String getProductName() {

        return wait.waitForElementVisible(productName).getText();
    }

    /*
     * Capture product price
     */
    public String getProductPrice() {

        return wait.waitForElementVisible(productPrice).getText();
    }

    /*
     * Click Add to Cart
     */
    public void clickAddToCart() {

        wait.waitForElementClickable(addToCartBtn).click();
    }
}