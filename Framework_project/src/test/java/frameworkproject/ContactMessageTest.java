package frameworkproject;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.HomePage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class ContactMessageTest extends BaseClass {
	@Test
	public void verifyContactMessageTest() throws Throwable {
		UtilityClassObject.getTest().log(Status.INFO, "Test data fetched from Excel");

		String Email = eLib.getDataFromExcel("project", 1, 1);
		String Name = eLib.getDataFromExcel("ninza_hrm", 1, 2) + jLib.getRandomNumber();
		String Message = eLib.getDataFromExcel("ninza_hrm", 1, 3);
		
		UtilityClassObject.getTest().log(Status.INFO, "Clicking on Contact link");
		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getContactEdt().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Entering contact details: Email, Name, and Message");
		ContactPage cp = new ContactPage(driver);
		cp.verifyContact(Email, Name, Message);
		cp.getSendmsgEdt().click();
		Thread.sleep(1000);
		
		UtilityClassObject.getTest().log(Status.INFO, "Handling alert");
		String alertText = driver.switchTo().alert().getText();
		System.out.println("Message:" + alertText);
		Assert.assertEquals(alertText, "Thanks for the message!!");

		driver.switchTo().alert().accept();

	}
	

}
