package frameworkproject;

import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.LoginPage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;

public class DeleteProductFromCartTest extends BaseClass {
	@Test
	public void DeleteProductsFromcartTest() throws Throwable {
		UtilityClassObject.getTest().log(Status.INFO, "Selecting Galaxy S6 phone and adding to cart");

		HomePage hp = new HomePage(driver, wlib);
		Thread.sleep(4000);
		wlib.scrollDown(driver);
		hp.getPhoneEdt().click();
		ProductPage pp = new ProductPage(driver);
		pp.getGalaxyS6Edt().click();
		pp.addProductToCart();
		LoginPage lp = new LoginPage(driver);
		lp.getHomeBtn().click();
		Thread.sleep(2000);

		UtilityClassObject.getTest().log(Status.INFO, "Selecting Dell laptop and adding to cart");

		hp.getLaptopEdt().click();
		pp.getDellEdt().click();
		pp.addProductToCart();
		CartPage cp = new CartPage(driver);
		cp.getCartBtn().click();

		UtilityClassObject.getTest().log(Status.INFO, "Delete first & second product and capture Screenshot");

		cp.getDeletecart1().click();
		wlib.takeScreenShotDate(driver);
		Thread.sleep(2000);
		cp.getDeletecart2().click();
		Thread.sleep(2000);
		wlib.takeScreenShotDate(driver);

	}

}
