package testCase3;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase3.BaseClass3;
import utilities.DataProviders;

public class AdminPageTest3 extends BaseClass3
{
    @Test(groups={"Sanity","Regression"})
    public void AdminTest3() throws InterruptedException {
        logger.debug("*******CLICK THE ADMIN BAR FOR ADDITION OF USER *********");
        try {
            admin3.adminBar3();

            logger.debug("*******PROVIDE USER DETAILS*********");
            admin3.UserAddition3();
        }
        catch (Exception  e)
        {
            logger.error("*********Test got FAILED*********");
            logger.debug("******DEBUG LOGS*************");
            Assert.fail();
        }
    }
}
