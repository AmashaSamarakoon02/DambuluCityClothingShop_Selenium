package Test;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopTextBoxTest {

    WebDriver driver;

    @BeforeMethod
    public void openShopPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void textBoxTests() throws InterruptedException {
        driver.get("https://dambulu-city-clothing-shop.vercel.app/register");

        //01.type your first name
        WebElement firstName = driver.findElement(By.id("firstName"));
        firstName.sendKeys("Amasha");

        //02.Append last name
        WebElement lastName = driver.findElement(By.id("lastName"));
        lastName.sendKeys("Samara");
        lastName.sendKeys("koon"); //meka gana ahai append kedi overwrite nokara ekath ekkama thama liyanne.

        //03.Verify if text box is enabled
        boolean enabled = driver.findElement(By.id("email")).isEnabled();
        System.out.println("Is email textbox enabled: " + enabled);//method chaining

        //04.clear the typed text
        WebElement clearText = driver.findElement(By.xpath("//*[@id='password']"));
        clearText.sendKeys("Test1234");
        Thread.sleep(1000);
        clearText.clear();

        //05.Retrieve the typed text
        WebElement textElement = driver.findElement(By.id("lastName"));
        String value = textElement.getDomProperty("value");
        System.out.println("Last name value is: " + value);

        //06.Type email and Tab
        driver.findElement(By.id("email")).sendKeys("amashasamarakoon4@gmail.com" + Keys.TAB);
        Thread.sleep(1000);
        //Tab ebuwama focus eka next box ekata yanawa
        String focusedId = driver.switchTo().activeElement().getDomAttribute("id");
        System.out.println("After TAB focus is on: " + focusedId);
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
