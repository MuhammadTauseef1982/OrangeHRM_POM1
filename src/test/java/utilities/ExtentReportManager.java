package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import testBase3.BaseClass3;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    String repName;

    public void onStart(ITestContext testContext) {

/*
        //below are the detailed time stamp but we write in one line as below
        SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
        Date dt=new Date();
        String currentdatetimestamp=df.format(dt);
*/

        // time stamp define
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        // name of the report concatenating with Test-Report- + timestamp + html format
        repName = "Test-Report-" + timeStamp + ".html";
        // specify location of Report
        /*sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);*/
        sparkReporter = new ExtentSparkReporter(".\\reports3\\" + repName);
        // Title of report
        sparkReporter.config().setDocumentTitle("Orange HRM Automation Report");
        // name of the report
        sparkReporter.config().setReportName("Orange HRM Functional Testing");
        //define the theme of the report
        sparkReporter.config().setTheme(Theme.STANDARD);

        //**********below are the details of the application modules, user, environment
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Application", "Orange HRM");
        extent.setSystemInfo("Module", "Login");
        extent.setSystemInfo("Sub Module", "Admin");
        extent.setSystemInfo("Muhammad Tauseef", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
        //*********
        //*********this data will take data from testng.xml
        String os = testContext.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("Operating System", os);
        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);
        //*********
        //*********which Groups(sanity, regression) we mention and execute from testng.xml will display in the report
        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
        //*********
    }

    //********* class name is mentioned in the report
    public void onTestSuccess(ITestResult result) {
        //get the class name with upper case
        test = extent.createTest(result.getTestClass().getName().toUpperCase());
        // to display groups in report
        test.assignCategory(result.getMethod().getGroups());
        //logs
        test.log(Status. PASS, result.getName()+" got successfully executed");
    }

    //*********
    // same activities which were in onTestSuccess
    public void onTestFailure(ITestResult result) {

        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL, result.getName()+" got failed");
        test.log(Status.INFO, result.getThrowable().getMessage());
        try {
            String imgPath = new BaseClass3().captureScreen(result.getName());
            test.addScreenCaptureFromPath(imgPath);
        } catch (IOException e1) {
            e1.printStackTrace();
        }
    }

    // whatever the test cases skipped
    public void onTestSkipped(ITestResult result) {
        test = extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.SKIP, result.getName()+" got skipped");
        test.log(Status.INFO, result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext testContext) {
        extent.flush();
        //optional code it will automatically open the Report from the specific location
        /*String pathofExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;*/
        /*String pathofExtentReport = System.getProperty("user.dir") + "\\reports3\\" + repName;
        File extentReport = new File(pathofExtentReport);
        try {
            Desktop.getDesktop().browse(extentReport.toURI());
        } catch (IOException e) {
            e.printStackTrace();
        }*/
        /*try {
            URL url = new URL("file:///" + System.getProperty("user.dir") + "\\reports\\" + repName);
            // Create the email message
            ImageHtmlEmail email = new ImageHtmlEmail();
            email.setDataSourceResolver(new DataSourceUrlResolver(url));
            email.setHostName("smtp.googlemail.com");
            email.setSmtpPort(465);
            email.setAuthenticator(new DefaultAuthenticator("tauseefamin@gmail.com", "password"));
            email.setSSLOnConnect(true);
            email.setFrom("tauseefamin@gmail.com"); //Sender
            email.setSubject("Test Results");
            email.setMsg("Please find Attached Report....");
            email.addTo("tauseefamin@gmail.com"); //Receiver
            email.attach(url, "extent report", "please check report...");
            email.send(); // send the email
        } catch (Exception e) {
            e.printStackTrace();
        }*/
    }
}
