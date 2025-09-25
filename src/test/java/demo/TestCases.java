package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import org.testng.Assert;
import java.beans.Transient;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
//import dev.failsafe.internal.util.Assert;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start Test Case 01");
        double starRating=4.0;
        driver.get("https://www.flipkart.com/");
        Wrappers.enterTextWrapper(driver, By.xpath("//input[contains(@title,'Search for Products')]"), "Washing Machine");
        Thread.sleep(3000);
        Wrappers.clickElementWrapper(driver, By.xpath("//*[contains(@class,'zg-M3Z') and text()='Popularity']"));

        Boolean status=Wrappers.searchStarRatingAndPrintCount(driver, By.xpath("//span[contains(@id,'productRating')]"), starRating);
        Assert.assertTrue(status);

        System.out.println("End Test Case 01");

    }


    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Start Test Case 02");
        
        int discount=17;
        driver.get("https://www.flipkart.com/");
        Wrappers.enterTextWrapper(driver, By.xpath("//input[contains(@title,'Search for Products')]"), "iPhone");
        Thread.sleep(5000);
        Boolean status=Wrappers.printTitleAndDiscountIphone(driver, By.xpath("//*[@class='UkUFwK']"), discount);
        Assert.assertTrue(status);
        System.out.println("End Test Case 02");

    }


    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Start Test Case 03");
        
        driver.get("https://www.flipkart.com/");
        Wrappers.enterTextWrapper(driver, By.xpath("//input[contains(@title,'Search for Products')]"), "Coffee Mug");
        Thread.sleep(3000);
        Wrappers.clickElementWrapper(driver, By.xpath("//*[contains(text(),'4★ & above')]"));
        Thread.sleep(3000);
        Boolean status=Wrappers.printTitleAndImageUrlOfCoffeeMug(driver, By.xpath("//*[@class='Wphh3N']"));
        Assert.assertTrue(status);

        System.out.println("End Test Case 03");
    }




    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}