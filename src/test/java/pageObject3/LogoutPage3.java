package pageObject3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage3 extends BasePage3{

    public LogoutPage3(WebDriver driver){
        super(driver);
    }
    private By logoutDropDown = By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']");
    private By logout = By.xpath("//a[normalize-space()='']");

    public void log_out3()
    {
        clickElement(logoutDropDown);
        clickElement(logout);
    }
}
