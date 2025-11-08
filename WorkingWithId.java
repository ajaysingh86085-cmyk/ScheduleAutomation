package Locator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithId {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.facebook.com");
	    
	    
		WebElement createNewAccountButton = driver.findElement(By.linkText("Create new account"));
		createNewAccountButton.click();
 
	// driver.findElement(By.name("login")).click();
	 
	 WebElement firstNameTextField = driver.findElement(By.name("firstname"));
	 firstNameTextField.sendKeys("Ajay");
	 Thread.sleep(1000);
	 
	 WebElement lastNameTextField = driver.findElement(By.name("lastname"));
	 lastNameTextField.sendKeys("Singh");
	 Thread.sleep(1000);
	 WebElement dayField = driver.findElement(By.name("birthday_day"));
	 dayField.sendKeys("9");
	 Thread.sleep(1000);
	 
	 WebElement monthField = driver.findElement(By.name("birthday_month"));
	 monthField.sendKeys("10");
	 Thread.sleep(1000);
	 
	 WebElement yearField = driver.findElement(By.name("birthday_year"));
	 yearField.sendKeys("2004");
	 
//	 WebElement genderButton = driver.findElement(By.className("_8esa"));
//	 genderButton.click();
	 
	 List<WebElement> genderButtons = driver.findElements(By.name("sex"));
	 for (WebElement gender : genderButtons) {
	     if (gender.getAttribute("value").equals("2")) {
	         gender.click();
	         break;
	     }
	 }
	}
	
}
	 
	 //WebElement genderradioButton = driver.findElement(By.id("u_0_d_n1"));
	// genderradioButton.click();
	 
//	 WebElement MobileTextField = driver.findElement(By.name("reg_email__"));
//	 MobileTextField.sendKeys("8221866085");
//	 
//	 WebElement PasswordTextField = driver.findElement(By.name("reg_passwd__"));
//	 PasswordTextField.sendKeys("ciosdfmjsdifor");
//	 
	 	//	 WebElement dateTextField = driver.findElement(By.tagName("select"));
//	 firstNameTextField.sendKeys("09");
//	 
	 
	 
	 
	 //_58mt



