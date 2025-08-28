package pageObject3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage3 extends BasePage3{

    //constructor
    public LoginPage3(WebDriver driver) {
        super(driver);
    }
    //Locators
    By UserName_txt = By.xpath("//input[@name='username']");
    By Password_txt = By.xpath("//input[@name='password']");
    By Submit_btn = By.xpath("//button[@type='submit']");
    By anchor_links = By.tagName("a");

    //action items
    public void Login3(String username, String password) {
    //public void Login3() {
       /* List<WebElement> all_links =driver.findElements(anchor_links);

        for (WebElement link : all_links) {

            String linktext = link.getAttribute("href");
            System.out.println(linktext);
        }
       */
        inputText(UserName_txt,username);
        //inputText(UserName_txt,"Admin");
        inputText(Password_txt,password);
        //inputText(Password_txt,"admin123");
        clickElement(Submit_btn);
    }
}
