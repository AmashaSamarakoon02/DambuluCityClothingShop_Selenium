package Test;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopButtonTest {

    WebDriver driver;

    @BeforeMethod
    public void openShopPage() {
        driver = new ChromeDriver();//one browser eka select karanna
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void buttonTests() throws InterruptedException {
        driver.get("https://dambulu-city-clothing-shop.vercel.app/login");

        //01.Click Sign In button and Confirm title.
        //footer eke Subscribe button ekath type=submit nisa text eken select karanawa
        WebElement signInButton = driver.findElement(By.xpath("//div[@id='root']//button[contains(.,'Sign In')]"));
        signInButton.click();//email,password nathuwa click kalama page eka maru wenne na
        Thread.sleep(2000);
        String expectedTitle = "Login | Dambulla City Clothing Shop";
        String actualTitle = driver.getTitle();
        if (expectedTitle.equals(actualTitle)) {
            System.out.println("Actual title same as expected.");
        } else {
            System.out.println("Actual title not same as expected. Actual: " + actualTitle);
        }
//        Assert.assertEquals(actualTitle, expectedTitle);-mekenuth puluwan testng ekak

        //02.Find the position of the Sign In button
        WebElement getPosition = driver.findElement(By.xpath("//div[@id='root']//button[contains(.,'Sign In')]"));
        Point xyPoint = getPosition.getLocation();
        int x = xyPoint.getX();
        int y = xyPoint.getY();
        System.out.println("x position is: " + x + " y position is: " + y);

        //03.Find the Sign In button color
        WebElement getButtonColor = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Sign In')]"));
        String colour = getButtonColor.getCssValue("background-color");
        System.out.println("colour is: " + colour);

        //04.Find the height and width of this button
        WebElement getSize = driver.findElement(By.xpath("//button[@type='submit' and contains(.,'Sign In')]"));
        int height = getSize.getSize().getHeight(); //method chaining
        int width = getSize.getSize().getWidth();
        System.out.println("height is: " + height + " width is: " + width);
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
