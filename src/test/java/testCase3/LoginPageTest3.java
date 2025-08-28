package testCase3;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import testBase3.BaseClass3;
import utilities.DataProviders;

public class LoginPageTest3 extends BaseClass3 {


    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups={"Smoke","Regression"}) // if data provided from another class
    public void LoginExecution3(String username, String password) throws InterruptedException {
    //public void LoginExecution3() throws InterruptedException {
        //if we need to access action items from other class, we create OBJECT
        //System.out.println("print "+username);
        logger.debug("*******START TESTING ON ORANGE HRM*********");
       try {
           lp3.Login3(username, password);
           //lp3.Login3();

        Thread.sleep(3000);
        logger.debug("*******VALIDATION AFTER LOGIN*********");
        Assert.assertEquals(driver.getTitle(),"OrangeHRM");
       }
       catch (Exception  e)
       {
           logger.error("*********Test got FAILED*********");
           logger.debug("******DEBUG LOGS*************");
           Assert.fail();
       }
    }


}
