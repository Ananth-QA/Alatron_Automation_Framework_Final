package pages;

import org.openqa.selenium.*;

import org.openqa.selenium.support.ui.*;

public class DashboardPage {

 WebDriver driver;
 WebDriverWait wait;

 private By profile = By.xpath("//button[@class='flex items-center gap-2 p-4 rounded-lg transition-colors']");
 private By logout = By.xpath("//button[@class='w-full flex items-center px-4 py-2 text-sm text-red-600 hover:bg-red-50 transition-colors']");

 public DashboardPage(WebDriver driver, WebDriverWait wait) {
  this.driver = driver;
  this.wait = wait;
 }

 public boolean isDisplayed() {
  return wait.until(ExpectedConditions.visibilityOfElementLocated(profile)).isDisplayed();
 } 

 public void signOut() {
  wait.until(ExpectedConditions.elementToBeClickable(profile)).click();
  wait.until(ExpectedConditions.elementToBeClickable(logout)).click();
 }
}






