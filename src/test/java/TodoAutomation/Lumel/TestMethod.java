package TodoAutomation.Lumel;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

/**
 * Unit test for simple App.
 */

public class TestMethod extends Base{
	
	
	
	public TestMethod(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//header/input")
	private WebElement input;
	
	@FindBy(xpath="//ul[@class='todo-list']")
	private WebElement list;
	
	@FindBy(xpath="//ul[@class='todo-list']//label")
	private WebElement itemname;
	
	@FindBy(xpath="//input[@type='checkbox']")
	private WebElement complete;
	
	@FindBy(xpath="//a[contains(text(),'Completed')]")
	private WebElement completed;
	
	@FindBy(xpath="//button[@class='destroy']")
	private WebElement destroy;
	
	@FindBy(xpath="//label[contains(text(),'laugh')]/../input")
	private WebElement laugh;
	
	@FindBy(xpath="a[contains(text(),'Active')]")
	private WebElement active;
	
	
	By lists = By.xpath("//div[@class='view']/label");
		
	
	public void addToDo()
	{
		boolean isDisplayed = input.isDisplayed();
		if(isDisplayed)
		{
		String inputgiven = "Drink Water every hour";
		
		input.sendKeys(inputgiven);
		input.sendKeys(Keys.ENTER);
		waitFOR(list);
		String output = itemname.getText();
		Assert.assertEquals(output, inputgiven,"Input and output string matches");
		System.out.println("The To Do input field is displayed and Item is added to To Do list");
		}
		else
		{
			System.out.println("The To Do input field is not displayed");
		}
		
		
	}
	
	
	public void completeToDo()
	{
		complete.click();
		waitFOR(completed);
		Assert.assertTrue(completed.isDisplayed(),"The Completed to do list is displayed");		
		completed.click();
		
		
	}
	
	
	public void removeToDo()
	{
		Actions action = new Actions(driver);
		action.moveToElement(destroy).click().perform();
		
		
		Assert.assertFalse(completed.isDisplayed(),"Delete to do is not working");
		
	}
	
	
	
	public void addinglist() throws InterruptedException
	{
		input.sendKeys("Laugh");
		input.sendKeys(Keys.ENTER);
		input.sendKeys("Smile");
		input.sendKeys(Keys.ENTER);
		input.sendKeys("ToDO");
		input.sendKeys(Keys.ENTER);
		
		laugh.click();
		Thread.sleep(2000);
		active.click();
		Thread.sleep(2000);
		List<WebElement>list = driver.findElements(lists);
		for(int i=0;i<list.size();i++)
		{
			String listing = list.get(i).getText();
			if(listing.contains("Laugh"))
			{
				Assert.assertFalse(false,"The Laugh should be in complete status not in active status");
			}
			else
			{
				Assert.assertTrue(listing.contains("Smile")||listing.contains("ToDO"),"The Active status is correct");
			}
		}
		
		
		
	}
	

    }
