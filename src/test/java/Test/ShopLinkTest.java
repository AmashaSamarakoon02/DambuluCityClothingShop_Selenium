package Test;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopLinkTest {

    WebDriver driver;

    @BeforeMethod
    public void openShopPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void linkTests() throws InterruptedException {
        driver.get("https://dambulu-city-clothing-shop.vercel.app/home");

        //01.take me to Shop All page
        //"Shop All" link deka thiyenawa (desktop menu + mobile menu), eka nisa pennana eka witharak click karanawa
        List<WebElement> shopAllLinks = driver.findElements(By.linkText("Shop All"));
        for (WebElement shopAll : shopAllLinks) {
            if (shopAll.isDisplayed()) {
                shopAll.click();
                break;
            }
        }
        Thread.sleep(2000);
        System.out.println("Shop All page URL: " + driver.getCurrentUrl());
        driver.navigate().back();

        //02. Find my destination (Login page eke Forgot Password link eka)
        driver.get("https://dambulu-city-clothing-shop.vercel.app/login");
        WebElement wheretoGo = driver.findElement(By.partialLinkText("Forgot"));
        String path = wheretoGo.getDomProperty("href");
        System.out.println("this link is going to: " + path);

        //03.Am I broken link?
        //React site ekak nisa title eke 404 enne na, page eke text eka check karanawa
        driver.get("https://dambulu-city-clothing-shop.vercel.app/abc-not-exist");
        //CSS eken text eka UPPERCASE karala thiyena nisa toLowerCase() karala check karanawa
        String pageText = driver.findElement(By.tagName("body")).getText().toLowerCase();
        if (pageText.contains("page not found")) {
            System.out.println("The link is broken");
        } else {
            System.out.println("Not broken");
        }

        //04.Duplicate Link (404 page eke Back to Home link eka)
        //screen eke "BACK TO HOME" kiyala penna nisa linkText wada na, xpath text() eka use karanawa
        WebElement homeLink1 = driver.findElement(By.xpath("//a[text()='Back to Home']"));
        homeLink1.click();
        Thread.sleep(2000);
        System.out.println("Back to Home URL: " + driver.getCurrentUrl());

        //05.Count page links
        List<WebElement> countfullpagelinks = driver.findElements(By.tagName("a"));
        int pagelinkcount = countfullpagelinks.size();
        System.out.println("Count of full page links: " + pagelinkcount);

        //count footer links
        List<WebElement> footerList = driver.findElements(By.tagName("footer"));
        if (!footerList.isEmpty()) {
            List<WebElement> countoffooterlinks = footerList.get(0).findElements(By.tagName("a"));
            System.out.println("Count of footer links: " + countoffooterlinks.size());
        }
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
