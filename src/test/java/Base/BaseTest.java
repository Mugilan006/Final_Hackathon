package Base;
import java.io.File;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import Utils.CookieUtils;
import Utils.ScreenshotUtils;
public class BaseTest {

    protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setup(@Optional("chrome") String browser) throws InterruptedException {

        driver = DriverFactory.initDriver(browser);

        driver.get("https://www.flipkart.com/");

        File cookieFile = new File("cookies.data");

        if(cookieFile.exists()) {

            System.out.println("Loading saved cookies...");

            CookieUtils.loadCookies(driver);

            driver.navigate().refresh();

        } else {

            System.out.println("First time login required.");
            System.out.println("Please enter phone number and OTP manually.");

            Thread.sleep(30000); // time to login manually

            CookieUtils.saveCookies(driver);
        }
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if(result.getStatus()==ITestResult.FAILURE) {

            ScreenshotUtils.captureScreenshot(driver,result.getName());
        }

        if(driver!=null) {

            driver.quit();
        }
    }
}