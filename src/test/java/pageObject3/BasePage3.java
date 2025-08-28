package pageObject3;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BasePage3 {
 public WebDriver driver;
 public BasePage3(WebDriver driver)
 {
   this.driver=driver;

 }
public WebElement waitElementToBeInteractable(By locator)
{
 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
 return wait.until(ExpectedConditions.elementToBeClickable(locator));
}
 public void clickElement(By locator)
 {
  waitElementToBeInteractable(locator);
  driver.findElement(locator).click();
 }
 public void inputText(By locator, String text)
 {
  waitElementToBeInteractable(locator);
  driver.findElement(locator).sendKeys(text);
 }
 public void assertTextContains(By locator, String expectedSubstring, String elementName) {
  waitElementToBeInteractable(locator);
  String actualText = driver.findElement(locator).getText();
  Assert.assertTrue(actualText.contains(expectedSubstring), elementName + " is not visible on the page."+" but the actual output "+actualText);
 }

 /*public String randomString() {
  return RandomStringUtils.randomAlphabetic(8);
 }

 public String randomNumber() {
  return RandomStringUtils.randomNumeric(5);
 }

 public String randomAlphaNumeric() {
  String s = RandomStringUtils.randomAlphabetic(2);
  String n = RandomStringUtils.randomNumeric(3);
  return (n + s);
 }
 public String randAlphaNumSpec() {
  String s = RandomStringUtils.randomAlphabetic(2);
  String n = RandomStringUtils.randomNumeric(3);
  return (n +"@"+ s+"*");
 }
*/
}
