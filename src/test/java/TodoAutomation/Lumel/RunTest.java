package TodoAutomation.Lumel;



import static extentReports.ExtentTestManager.getTest;
import static extentReports.ExtentTestManager.startTest;

import java.lang.reflect.Method;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;




public class RunTest extends Base{
	
@Test(priority=1)
	
	public void verifyToDoPage(Method method) throws InterruptedException
	{
	startTest(method.getName(),"TODO Homepage");
		
		
		TestMethod tm = new TestMethod(driver);
		tm.addToDo();
		tm.completeToDo();
		tm.removeToDo();
		tm.addinglist();
		
		getTest().log(Status.PASS,"TODO TestCase passed");
		
		
		
		
	}

}
