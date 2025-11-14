package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;


public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest()
    {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // Testcases 
    public  void testCase01(){
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.leetcode.com/");
        if(driver.getCurrentUrl().contains("leetcode")){
            System.out.println(" Test Step : The URL of the Leetcode homepage contains leetcode.");
        }
        System.out.println("End Test case: testCase01");
    }

    public void testCase02(){
        System.out.println("Start Test case: testCase02");
        WebElement QuesLink = driver.findElement(By.xpath("//p[text()='View Questions ']"));
        QuesLink.click();
        if(driver.getCurrentUrl().contains("problemset")){
            System.out.println("Test Step : Verified url it contains problemset.");
        }

        for(int i=1; i<=5; i++){
            List<WebElement> Questions = driver.findElements(By.id(String.valueOf(i)));
            for(WebElement QuesList : Questions){
                String Ques = QuesList.getText();
                System.out.println(Ques);
            }
        }
        System.out.println("End Test case: testCase02");
    }

    public void testCase03(){
        System.out.println("Start Test case: testCase03");
        WebElement twoSum = driver.findElement(By.id("1"));
        twoSum.click();
        if(driver.getCurrentUrl().contains("two-sum")){
            System.out.println("Url of problem contains Two Sum.");
        }
        System.out.println("End Test case: testCase03");
    }

    public void testCase04() throws InterruptedException {
        System.out.println("Start Test case: testCase04");
        WebElement submission = driver.findElement(By.xpath("//div[@data-layout-path='/ts0/tb3']"));
        submission.click();
        WebElement message = driver.findElement(By.linkText("Register or Log in"));
        String text = message.getText();
        System.out.println(text);
        Thread.sleep(3000);
        if(message.isDisplayed()){
            System.out.println("The message is displayed when you click on the submissions tab.");
        } else {
            System.out.println("Message is not displayed.");
        }
        System.out.println("End Test case: testCase04");
    }


}
