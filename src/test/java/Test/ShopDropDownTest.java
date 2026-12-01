package Test;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopDropDownTest {

    WebDriver driver;

    @BeforeMethod
    public void openShopPage() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void shopDropDownTest() throws InterruptedException {
        //1.1.ways of select values in basic dropdown (Home page eke Budget dropdown eka)
        driver.get("https://dambulu-city-clothing-shop.vercel.app/home");
        WebElement select = driver.findElement(By.id("hs-price"));
        Select selectValue = new Select(select);
        selectValue.selectByIndex(1);//index eken select karanawa -> Under LKR 3,000
        Thread.sleep(2000);
        selectValue.selectByVisibleText("Under LKR 5,000");
        Thread.sleep(2000);
        selectValue.selectByValue("10000");//option eke value="10000" thiyena eka

        //1.2.get the number of dropdown options
        //generics
        List<WebElement> listOfOptions = selectValue.getOptions();
        int size = listOfOptions.size();
        System.out.println("Number of elements in dropDown: " + size);

        for (WebElement element : listOfOptions) {
            System.out.println(element.getText());
        }

        //1.3 using sendKeys select dropdown value (Category dropdown eka)
        //categories server eken load wenna tikak welawa yanawa, eka nisa wait karanawa
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.xpath("//select[@id='hs-category']/option"), 1));
        WebElement category = driver.findElement(By.id("hs-category"));
        Select categoryValue = new Select(category);
        System.out.println("Number of categories: " + categoryValue.getOptions().size());
        for (WebElement element : categoryValue.getOptions()) {
            System.out.println(element.getText());
        }
        categoryValue.selectByIndex(1);//palaweni category eka
        Thread.sleep(2000);
        category.sendKeys("All categories");//sendKeys walinuth select karanna puluwan
        System.out.println("Selected category: " + categoryValue.getFirstSelectedOption().getText());

        //1.4 Shop page eke Sort by dropdown eka
        driver.get("https://dambulu-city-clothing-shop.vercel.app/shop");
        Select sortValue = new Select(driver.findElement(By.id("sort")));
        sortValue.selectByVisibleText("Price: Low to High");
        Thread.sleep(2000);
        System.out.println("Sort selected: " + sortValue.getFirstSelectedOption().getText());
        System.out.println("URL after sort: " + driver.getCurrentUrl());//?sort=price_asc kiyala enna ona
    }

    //2.Search products from Home page search box
    @Test
    public void shopSearchTest() throws InterruptedException {
        driver.get("https://dambulu-city-clothing-shop.vercel.app/home");
        driver.findElement(By.id("hs-search")).sendKeys("saree" + Keys.ENTER);
        Thread.sleep(3000);
        System.out.println("URL after search: " + driver.getCurrentUrl());//shop page ekata yanawa search=saree ekka

        //product link okkoma ganna (/product/ walin patan ganna link)
        List<WebElement> productList = driver.findElements(By.xpath("//a[contains(@href,'/product/')]"));
        System.out.println("Number of product links: " + productList.size());
        for (WebElement element : productList) {
            String productName = element.getText();
            if (!productName.isEmpty()) {
                System.out.println(productName); //methanin apita one product eke nama print wela anthimata hari kenagata click karanna puluwan
            }
        }
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }
}
