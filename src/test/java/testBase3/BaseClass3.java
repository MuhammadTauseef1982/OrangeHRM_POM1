package testBase3;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import pageObject3.AdminPage3;
import pageObject3.LoginPage3;
import pageObject3.LogoutPage3;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class BaseClass3 {
    public static WebDriver driver;
    public static LoginPage3 lp3;
    public static AdminPage3 admin3;
    public static LogoutPage3 logout3;
    public static Logger logger;

    @BeforeTest(groups = {"Sanity","Regression","Smoke"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws InterruptedException {
        logger= LogManager.getLogger(getClass());

        //driver = new ChromeDriver();
        //define multiple browsers
        switch (br.toLowerCase())
        {
            case "chrome": driver = new ChromeDriver(); break;
            case "edge": driver = new EdgeDriver(); break;
            case "firefox": driver = new FirefoxDriver(); break;
            default: System.out.println("Invalid browser name"); return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        initializeObj();
    }

    public void initializeObj() throws InterruptedException {
        lp3 = new LoginPage3(driver);
        admin3 = new AdminPage3(driver);
        logout3 = new LogoutPage3(driver);
    }

    @AfterTest(groups = {"Sanity","Regression","Smoke"})
    public void tearDown() {
        //Thread.sleep(3000);
        driver.quit();
    }
    public String captureScreen(String tname) throws IOException {
        // Format current timestamp to append to screenshot filename
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        // Take a screenshot using Selenium
        TakesScreenshot ts = (TakesScreenshot) driver;
        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
        // Define path and file where screenshot will be saved
        String targetFilePath = System.getProperty("user.dir") + "\\screenShots3\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);
        // Ensure the screenshots directory exists
        File directory = new File(System.getProperty("user.dir") + "\\screenShots3");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        // Copy the screenshot file to the target location
        Files.copy(sourceFile.toPath(), targetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

        return targetFilePath;
    }

}
