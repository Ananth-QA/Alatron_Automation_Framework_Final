package base;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

public class BaseTest {

 protected WebDriver driver;
 protected WebDriverWait wait;

 @BeforeClass
 public void setUp() {
//  System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
  driver = new ChromeDriver();
  driver.manage().window().maximize();
  wait = new WebDriverWait(driver, Duration.ofSeconds(15));
 }

 @AfterClass
 public void tearDown() {
  driver.quit();
 }
}
