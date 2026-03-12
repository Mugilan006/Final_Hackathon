package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utils.WaitUtils;

public class HomePage {

    private WebDriver driver;
    private WaitUtils wait;

    private By loginCloseBtn = By.xpath("//button[contains(text(),'✕')]");
    private By searchBox = By.name("q");

    public HomePage(WebDriver driver){

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void closeLoginPopup() {

        try {

            wait.waitForElementClickable(loginCloseBtn).click();

        } catch(Exception e) {

            System.out.println("Login popup not present");
        }
    }

    public void searchProduct(String productName){

        WebElement search = wait.waitForElementVisible(searchBox);

        search.sendKeys(productName);
        search.sendKeys(Keys.ENTER);
    }

    public boolean verifySearchResults(){

        return driver.getTitle().contains("Samsung");
    }
}