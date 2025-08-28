package pageObject3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import utilities.RandomDataGenerator;

import static utilities.RandomDataGenerator.randomAlphaNumeric;

public class AdminPage3 extends BasePage3
{
    public AdminPage3(WebDriver driver)
    {
        super(driver);
    }

    private By admin_clk =By.xpath("//span[text()='Admin']");
    private By add_user_clk = By.xpath("//button[normalize-space()='Add']");
    private By user_role_txt = By.xpath("//div[@class='oxd-select-text oxd-select-text--active']");
    private By user_role_txt1 = By.xpath("//div[@class='oxd-select-text-input']");
    private By employee_name_txt = By.xpath("//input[@placeholder='Type for hints...']");
    private By status_txt = By.xpath("(//div[@class='oxd-select-text oxd-select-text--active'])[2]");
    private By status_txt1 = By.xpath("(//div[@class='oxd-select-text-input'])[2]");
    private By username_txt = By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]");
    private By password_txt = By.xpath("(//input[@type='password'])[1]");
    private By confirm_password_txt = By.xpath("(//input[@type='password'])[2]");
    private By save_btn = By.xpath("//button[normalize-space()='Save']");

    public void adminBar3()
    {
        clickElement(admin_clk);
    }
   public void UserAddition3() throws InterruptedException {
        clickElement(add_user_clk);
        clickElement(user_role_txt);
        inputText(user_role_txt1,"a"+Keys.ENTER);
        clickElement(employee_name_txt);
        inputText(employee_name_txt,"Ca");
        Thread.sleep(3000);
        inputText(employee_name_txt,""+Keys.ARROW_DOWN);
        inputText(employee_name_txt,""+Keys.ENTER);
        clickElement(status_txt);
        inputText(status_txt1,"e"+Keys.ENTER);
        inputText(username_txt,"Lissa"+ RandomDataGenerator.randomAlphaNumeric().toUpperCase());
        //inputText(username_txt,"Lissa"+randomAlphaNumeric().toUpperCase());

        //
        //declaring a string variable for password
/*
        String password = randAlphaNumSpec();
        inputText(password_txt,password.trim());
        inputText(confirm_password_txt,password.trim());
*/

        inputText(password_txt,"Abc@123");
        inputText(confirm_password_txt,"Abc@123");


        clickElement(save_btn);

        }
}
