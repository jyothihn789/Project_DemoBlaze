package frameworkproject;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class AddProductsTocartTest extends BaseClass {
	@Test
	public void AddProductsToCartTest() throws Throwable {
		UtilityClassObject.getTest().log(Status.INFO, "Add Products To Cart Test Started");

		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Clicking on Phone category");
		hp.getPhoneEdt().click();

		ProductPage pp = new ProductPage(driver);
		UtilityClassObject.getTest().log(Status.INFO, "Selecting Galaxy S6 product");
		pp.getGalaxyS6Edt().click();
		UtilityClassObject.getTest().log(Status.INFO, "Adding Galaxy S6 to cart");
		pp.addProductToCart();

		LoginPage lp = new LoginPage(driver);
		lp.getHomeBtn().click();
		Thread.sleep(2000);
		UtilityClassObject.getTest().log(Status.INFO, "Clicking on Laptop category");
		hp.getLaptopEdt().click();
		UtilityClassObject.getTest().log(Status.INFO, "Selecting Dell laptop");
		pp.getDellEdt().click();
		UtilityClassObject.getTest().log(Status.INFO, "Adding Dell laptop to cart");
		pp.addProductToCart();

		lp.getHomeBtn().click();
		Thread.sleep(2000);
		UtilityClassObject.getTest().log(Status.INFO, "Clicking on Monitor category");
		hp.getMonitorEdt().click();
		UtilityClassObject.getTest().log(Status.INFO, "Selecting Apple Monitor");
		pp.getAppleMonitorEdt().click();
		
		wlib.waitForPageToLoad(driver); 
		UtilityClassObject.getTest().log(Status.INFO, "Adding Apple Monitor to cart");
		pp.addProductToCart();
		
		
		
		
	}

}
