package TodoAutomation.Lumel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;



public class Base {
	
	public static WebDriver driver;
	public static WebDriverWait wait;
	int MaxWaitTime = 20;
	
	@BeforeTest
	public void driverSetup() {
		
		driver = new ChromeDriver();
		driver.get("https://todomvc.com/examples/angular/dist/browser/#/all");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	}
	
	public void waitFOR(WebElement element)
	{
		wait = new WebDriverWait(driver,Duration.ofSeconds(MaxWaitTime));
		try {
			element = wait.until(ExpectedConditions.visibilityOf(element));
			wait.until(ExpectedConditions.elementToBeClickable(element));

		}

		catch(Exception e)
		{
			System.out.println("Webdriver wait exception "+e.getMessage());
		}
	}
	
	@AfterTest
	public void teardown()
	{
		driver.quit();
	}

	
	

}
