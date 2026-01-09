package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

WebDriver driver;
WebDriverWait wait;

  public LoginPage(WebDriver driver) {
	this.driver=driver;
	wait = new WebDriverWait(driver,Duration.ofSeconds(60));
  }
  
  
  //to send email address
   public void loginEmail(String e_mail) {
		WebElement emaiL=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='your@email.com']")));
		emaiL.clear();
		emaiL.sendKeys(e_mail);
}
 //to send password
    public void loginPass(String pass) {
		WebElement passw=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='Enter your password']")));
		passw.clear();
		passw.sendKeys(pass);
		}
		
    public void signIn() throws InterruptedException {
			WebElement log_In=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));
			log_In.click();
			Thread.sleep(500);
    }
  //to valid homepage 
  	public boolean isHomePageDisplayed() {
  		WebElement hme=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"root\"]/div/div[1]/img")));
  		return hme.isDisplayed();
  	}
  		
}
	