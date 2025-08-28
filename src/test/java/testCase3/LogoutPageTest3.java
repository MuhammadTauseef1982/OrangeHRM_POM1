package testCase3;

import org.testng.Assert;
import org.testng.annotations.Test;
import testBase3.BaseClass3;

public class LogoutPageTest3 extends BaseClass3
{
    @Test(groups={"Smoke","Regression"})
    public void LogoutExecution3()
    {
        logger.debug("*******LOGOUT TESTING PAGE OF ORANGE HRM*********");
        try {
            Thread.sleep(3000);
            logout3.log_out3();
            logger.debug("*******ENDING OF TESTING OF ORANGE HRM*********");
            }
        catch (Exception e)
            {
            logger.error("*********Test got FAILED*********");
            logger.debug("******DEBUG LOGS*************");
            Assert.fail();
            }
    }

}
