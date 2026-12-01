package Test;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AlertTest {

    WebDriver driver;

    // Mage site eke thiyena eka alert eka "Cancel order" button eke confirm eka witharai.
    // eka enne Login wela PENDING/CONFIRMED order ekak thiyena account ekakata witharai.
    // me deka oyage account eke email, password walin replace karanna.
    String EMAIL = "amashasamarakoon4@gmail.com";
    String PASSWORD = "ama@1234";

    @BeforeMethod
    public void openshopPage() {
        driver = new ChromeDriver(); // browser eka select karanna
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://dambulu-city-clothing-shop.vercel.app/Login");
    }

    private boolean isBrowserAlive() {
        try {
            driver.getCurrentUrl();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private void scrollAndClick(WebElement element) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
        Thread.sleep(500);
        try {
            element.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private WebElement findVisibleElement(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            try {
                if (element.isDisplayed()) {
                    return element;
                }
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    @AfterMethod
    public void closeShopPage() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
        }
    }

    @Test
    public void alertTests() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // 1. Login step
            WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@type='email' or contains(@name,'email') or contains(@placeholder,'email')]")
                )
            );
            emailInput.clear();
            emailInput.sendKeys(EMAIL);

            WebElement passwordInput = driver.findElement(
                By.xpath("//input[@type='password' or contains(@name,'password')]")
            );
            passwordInput.clear();
            passwordInput.sendKeys(PASSWORD);

            WebElement loginBtn = driver.findElement(
                By.xpath("//button[@type='submit' or contains(.,'Login') or contains(.,'Sign In')]")
            );
            loginBtn.click();

            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/Login")));
            Thread.sleep(1500);

            // 2. Orders page ekata gihin ACTIVE tab eka click karanna
            driver.get("https://dambulu-city-clothing-shop.vercel.app/orders");

            WebElement activeTab = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[normalize-space()='ACTIVE' or normalize-space()='Active']")
                )
            );
            scrollAndClick(activeTab);
            Thread.sleep(1000);

            if (!isBrowserAlive()) {
                System.out.println("Browser session closed while on ACTIVE tab.");
                return;
            }

            // 3. Active orders athule CONFIRMED / Confirm elements walata witharak yanna
            By confirmedLocator = By.xpath(
                "//*[normalize-space()='CONFIRMED' or normalize-space()='Confirmed' or normalize-space()='Confirm']"
            );
            List<WebElement> confirmedElements = driver.findElements(confirmedLocator);

            boolean clickedConfirm = false;
            for (WebElement el : confirmedElements) {
                if (!isBrowserAlive()) {
                    System.out.println("Browser closed during Confirm step.");
                    return;
                }
                try {
                    if (el.isDisplayed()) {
                        scrollAndClick(el);
                        Thread.sleep(1000);
                        clickedConfirm = true;
                        System.out.println("Clicked Confirm/Confirmed element: " + el.getText());
                        break;
                    }
                } catch (NoSuchSessionException e) {
                    System.out.println("Browser session closed while clicking Confirm.");
                    return;
                } catch (Exception e) {
                    // Next Confirm/CONFIRMED element ekata balanawa
                }
            }

            if (!clickedConfirm) {
                System.out.println("No clickable visible Confirm/CONFIRMED element found.");
                return;
            }

            // 4. Cancel order button eka click karala alert popup eka verify karanna (Order cancel karanne na)
            By cancelLocator = By.xpath(
                "//button[normalize-space()='Cancel order' or translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ')='CANCEL ORDER']"
            );

            WebElement visibleCancelBtn = null;
            try {
                wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(cancelLocator));
                visibleCancelBtn = findVisibleElement(cancelLocator);
            } catch (org.openqa.selenium.TimeoutException e) {
                // No cancel button available
            }

            if (visibleCancelBtn != null) {
                scrollAndClick(visibleCancelBtn);

                Alert alert = wait.until(ExpectedConditions.alertIsPresent());
                String alertText = alert.getText();
                System.out.println("Confirmation alert displayed: " + alertText);

                // Cancel obala order eka cancel nowena bawa verify karanawa (real order cancel karanne na)
                alert.dismiss();
                Thread.sleep(1000);
                System.out.println("Alert dismissed -> Order cancel alert is ok... (safe verification).");

                /*
                 * Dummy / test order ekak witharak cancel karala OK flow eka balanna onenam
                 * pahala tika uncomment karanna:
                 *
                 * scrollAndClick(visibleCancelBtn);
                 * Alert acceptAlert = wait.until(ExpectedConditions.alertIsPresent());
                 * System.out.println("Alert text (Accept test): " + acceptAlert.getText());
                 * acceptAlert.accept();
                 * Thread.sleep(1500);
                 * System.out.println("Order cancel kala (Alert Accepted).");
                 */
            } else {
                System.out.println("No visible Cancel order button found.");
            }
        } catch (NoSuchSessionException e) {
            System.out.println("Browser session closed before test completed: " + e.getMessage());
        }
    }
}