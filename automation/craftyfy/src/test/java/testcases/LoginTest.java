package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.TestBase;
import pages.HomePage;
import pages.LoginPage;
import pages.LogoutPage;

public class LoginTest extends TestBase{
	LoginPage obj;
	HomePage hobj;
	LogoutPage lobj;
	
	

	@BeforeClass
	public void objInit() {
		obj=new LoginPage(driver);
	}
 @Test(priority=1)
 public void Logininvalid() throws InterruptedException {
	obj.loginEmail("adminn@example.com");
	obj.loginPass("greatstack12");
	obj.signIn();
	
 }
 @Test(priority=2)
	public void Login() throws InterruptedException {
		obj.loginEmail("admin@example.com");
		obj.loginPass("greatstack123");
		obj.signIn();
 }
 @Test(priority=3)
 public void home() {
	 hobj.dlt_product();
 }
 @Test(priority=4)
 public void logout() {
 lobj.logOut();
 }
 
}

