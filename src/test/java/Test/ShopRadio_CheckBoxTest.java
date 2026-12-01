package Test;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopRadio_CheckBoxTest {

    WebDriver driver;

    @BeforeMethod
    public void openShopPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();//maximize nokaloth filter sidebar eka pennanne na
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    //checkbox
    @Test
    public void checkboxTests() throws InterruptedException {
        driver.get("https://dambulu-city-clothing-shop.vercel.app/shop");

        //Availability checkboxes (In stock only, New arrivals, On sale)
        List<WebElement> checkboxList = driver.findElements(By.xpath("//h3[text()='Availability']/following-sibling::div//input[@type='checkbox']"));
        System.out.println("Number of checkboxes: " + checkboxList.size());

        //click karama page eka refresh wena nisa hama parama aluthen element eka hoyanawa
        String[] labels = {"In stock only", "New arrivals", "On sale"};
        for (String label : labels) {
            WebElement checkbox = driver.findElement(By.xpath("//label[contains(.,'" + label + "')]/input[@type='checkbox']"));
            if (!checkbox.isSelected()) {
                //checkbox eka screen eke yata thiyena nisa wena element ekak udin thiyenawa, eka nisa mada ta scroll karanawa
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
                Thread.sleep(500);
                checkbox.click();
                Thread.sleep(1500);
            }
        }

        for (String label : labels) {
            boolean checkboxValue = driver.findElement(By.xpath("//label[contains(.,'" + label + "')]/input[@type='checkbox']")).isSelected();
            System.out.println("Checkbox: " + label + " selected value is: " + checkboxValue);
        }
        System.out.println("URL after filters: " + driver.getCurrentUrl());

        //Clear all filters button eken okkoma ain karanawa
        driver.findElement(By.xpath("//button[text()='Clear all filters']")).click();
        Thread.sleep(1500);
        boolean afterClear = driver.findElement(By.xpath("//label[contains(.,'In stock only')]/input[@type='checkbox']")).isSelected();
        System.out.println("After clear, In stock only selected: " + afterClear);
    }

    //Radio
    //Mage site eke radio buttons (Payment Method) thiyenne /checkout page eke witharai.
    //ekata login wela cart ekata item ekak dala thiyenna ona. test account ekak thiyenawa nam meka use karanna puluwan.
//    @Test
//    public void radioTests() {
//        driver.get("https://dambulu-city-clothing-shop.vercel.app/checkout");
//        List<WebElement> radioList = driver.findElements(By.xpath("//input[@type='radio' and @name='paymentMethod']"));
//        for (WebElement radio : radioList) {
//            if (radio.isSelected()) {
//                System.out.println("default select radio button: " + radio.getAttribute("value"));
//            }
//        }
//        if (!radioList.get(0).isSelected()) {
//            radioList.get(0).click();
//        }
//    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
