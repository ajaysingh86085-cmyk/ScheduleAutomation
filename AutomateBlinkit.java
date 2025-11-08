package Locator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

public class AutomateBlinkit {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blinkit.com/");
		
        Thread.sleep(2000);
      
		WebElement locationSelect = driver.findElement(By.cssSelector("input[placeholder=\"search delivery location\"]"));
		locationSelect.sendKeys("Qspider Gurugram");
		
		 Thread.sleep(2000);
		 
		WebElement properLocation = driver.findElement(By.cssSelector("div[class=\"LocationSearchList__LocationDetails-sc-93rfr7-3 cHFMUd\"]"));
		properLocation.click();
		
		Thread.sleep(5000);
		
		WebElement clickOnSearchBar = driver.findElement(By.cssSelector("div[class=\"SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS\"]"));
		clickOnSearchBar.click();
		
		Thread.sleep(5000);
		
		WebElement searchAnItem = driver.findElement(By.cssSelector("input[placeholder=\"Search for atta dal and more\"]"));
		searchAnItem.sendKeys("Vegatable");
		
		Thread.sleep(5000);
		
		WebElement selectGreenVegatable = driver.findElement(By.cssSelector("span[class=\"tw-text-black-900 tw-text-400 tw-font-semibold\"]"));
		selectGreenVegatable.click();
		Thread.sleep(5000);

		WebElement clickONGreenPeas = driver.findElement(By.cssSelector("div[class='tw-w-full tw-px-3']"));
		clickONGreenPeas.click();
		Thread.sleep(5000);

		WebElement clickOnBlinkitLogo = driver.findElement(By.cssSelector("a[class='BlinkitLogo__LogoContainer-sc-xocpjl-0 jzxMvs']"));
		clickOnBlinkitLogo.click();
		
         Thread.sleep(5000);
		
		WebElement clickOnSearchBar2nd = driver.findElement(By.cssSelector("div[class=\"SearchBar__AnimationWrapper-sc-16lps2d-1 iJnYYS\"]"));
		clickOnSearchBar2nd.click();
		
	    Thread.sleep(5000);
		
		WebElement search2ndItem = driver.findElement(By.cssSelector("input[placeholder=\"Search for atta dal and more\"]"));
		search2ndItem.sendKeys("Paneer");
	    Thread.sleep(5000);

		WebElement clickOnAmulPaneer = driver.findElement(By.cssSelector("img[class='tw-h-full tw-w-full tw-transition-opacity tw-opacity-100 tw-rounded-lg']"));
		clickOnAmulPaneer.click();
		
		WebElement clickOnTazaPaneer = driver.findElement(By.cssSelector(""));
		clickOnTazaPaneer.click();
		
    }

} 
