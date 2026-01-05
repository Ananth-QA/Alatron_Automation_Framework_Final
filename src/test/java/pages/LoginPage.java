package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class LoginPage {

 WebDriver driver;
 WebDriverWait wait;

 private By mobile = By.xpath("//input[@placeholder='Enter your number (India)']");
 private By password = By.xpath("//input[@placeholder='Enter your password']");
 private By loginBtn = By.xpath("//button[@type='submit']");
 private By logoutBtn = By.xpath("//button[@class='flex items-center gap-2 p-4 rounded-lg transition-colors']");

 public LoginPage(WebDriver driver, WebDriverWait wait) {
  this.driver = driver;
  this.wait = wait;
 }

 public void open() {
  driver.get("https://admin.alatron.id/login");
 }

 public void login(String mob, String pass) {
  wait.until(ExpectedConditions.visibilityOfElementLocated(mobile)).sendKeys(mob);
  driver.findElement(password).sendKeys(pass);
  driver.findElement(loginBtn).click();
 }
}
