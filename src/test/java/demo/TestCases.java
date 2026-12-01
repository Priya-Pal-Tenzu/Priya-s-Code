package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;

import java.time.LocalDate;
import java.time.Duration;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
    public void testCase01() throws InterruptedException {
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform?usp=send_form&pli=1&authuser=0");
        WebElement nameTextField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@type='text']")));
        nameTextField.sendKeys("Crio Learner");
        System.out.println("Entered learner name.");
        WebElement practicingAutomationTextField = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.tagName("textarea")));
// epoch time in seconds
        long epoch = System.currentTimeMillis()/1000;
        String date = new java.text.SimpleDateFormat("MM/dd/yyyy HH:mm:ss").format(new java.util.Date (1800000000*1000));
        practicingAutomationTextField.sendKeys("I want to be the best QA Engineer! " + date);
        System.out.println("Entered automation response.");

        //step 4 radio button experience year
        driver.findElement(By.cssSelector("#i19")).click();
        //driver.findElement(By.id("i19")).click();

        //step 5 check box
        driver.findElement(By.cssSelector("#i34")).click();
        driver.findElement(By.cssSelector("#i37")).click();
        driver.findElement(By.cssSelector("#i43")).click();

        //step 6 address dropdown
        driver.findElement(By.xpath("//div[@role='presentation']//span[text()='Choose']")).click();
        WebElement mrsOption = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='option' and @data-value='Mrs']")));
        mrsOption.click();

        //step 7 -> 7 days ago date
        WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
        LocalDate sevenDaysAgo = LocalDate.now().minusDays(7);
        //String formattedDate = sevenDaysAgo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        String formattedDate = sevenDaysAgo.toString(); 
        dateInput.sendKeys(formattedDate);


        //step 8 time type
        driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[1]/div[2]/div[1]/div/div[1]/input")).sendKeys("07");
        driver.findElement(By.xpath("//*[@id='mG61Hd']/div[2]/div/div[2]/div[7]/div/div/div[2]/div/div[3]/div/div[1]/div/div[1]/input")).sendKeys("30");

        // click subimt button
        driver.findElement(By.xpath("//span[text()='Submit']")).click();

        Thread.sleep(2000);

        // assertion to check if the form is submitted successfully
        String expectedText = "Thanks for your response, Automation Wizard!";
        Assert.assertTrue(driver.findElement(By.xpath("//div[@class='vHW8K']")).getText().contains(expectedText));
        System.out.println("Form submitted successfully with message: " + expectedText);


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