package frameworkproject;

import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.OrderPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class VerifyInvalidPurchasedataTest extends BaseClass {
	@Test
	public void verifyInvalidPurchasedataTest() throws Throwable {
		UtilityClassObject.getTest().log(Status.INFO, "Place the order");

		String Name = eLib.getDataFromExcel("project", 7, 0) + jLib.getRandomNumber();
		String Country = eLib.getDataFromExcel("project", 7, 1) + jLib.getRandomNumber();
		String City = eLib.getDataFromExcel("project", 7, 2);
		String CreditCart = eLib.getDataFromExcel("project", 7, 3);
		String Month = eLib.getDataFromExcel("project", 7, 4) + jLib.getRandomNumber();
		String Year = eLib.getDataFromExcel("project", 7, 5);
		Thread.sleep(4000);
		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Enter all the details");

		OrderPage op = new OrderPage(driver);
		op.getOrderBtn1().click();
		op.verifyorder(Name, Country, City, CreditCart, Month, Year);
		op.getPurchaseBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Validate alert message for invalid purchase data");

		Alert alert = driver.switchTo().alert();
		String alertText = alert.getText();
		Assert.assertEquals(alertText, "Please fill out Name and Creditcard.");

		alert.accept();

	}

}
