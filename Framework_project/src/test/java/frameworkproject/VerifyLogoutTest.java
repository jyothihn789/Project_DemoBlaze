package frameworkproject;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class VerifyLogoutTest extends BaseClass {
	@Test
	public void verifyLogouttest() throws Throwable {
		
		UtilityClassObject.getTest().log(Status.INFO, "Login to HomePage");

		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getPhoneEdt().click();

		UtilityClassObject.getTest().log(Status.INFO, "Select Galaxy phone & add to cart");

		ProductPage pp = new ProductPage(driver);
		pp.getGalaxyS6Edt().click();
		pp.addProductToCart();
		
		UtilityClassObject.getTest().log(Status.INFO, "Logout");

		CartPage cp=new CartPage(driver);
		cp.getLogoutBtn().click();
		
		
	}

}
