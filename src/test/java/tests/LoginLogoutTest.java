package tests;

import base.BaseTest;
import pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginLogoutTest extends BaseTest {

 @Test
 public void loginLogoutFlow() {

  LoginPage login = new LoginPage(driver, wait);
  DashboardPage dash = new DashboardPage(driver, wait);
 

  login.open();
  login.login("9876543210", "Admin@1234");

  Assert.assertTrue(dash.isDisplayed(), "Dashboard not visible");
  dash.signOut();
 
 }
 
 
}
