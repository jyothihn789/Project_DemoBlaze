package frameworkproject;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.CartPage;
import com.comcast.crm.objectrepositoryutility.HomePage;
import com.comcast.crm.objectrepositoryutility.ProductPage;

import testng_com.crm.genericbaseUtility.BaseClass;
@Listeners(com.comcast.crm.generic.listenerutility.ListenerImplementation.class)
public class VerifyCartProductDetailsTest extends BaseClass {
	
		@Test
		public void verifyCartProductDetailsTest() throws Throwable {
			UtilityClassObject.getTest().log(Status.INFO, "Select Laptop & add to cart");

			HomePage hp = new HomePage(driver, wlib);
			Thread.sleep(4000);
			wlib.scrollDown(driver);
			hp.getLaptopEdt().click();
			ProductPage pp = new ProductPage(driver);
			pp.getDellEdt().click();
			pp.addProductToCart();
			CartPage cp = new CartPage(driver);
			cp.getCartBtn().click();
			
			UtilityClassObject.getTest().log(Status.INFO, "Verify product name and price");

			String actualProduct = cp.getProductName();
			System.out.println("product name verified successfully");
			String actualPrice = cp.getProductPrice();
			System.out.println("product price verified successfully");
			
			UtilityClassObject.getTest().log(Status.INFO, "Validate product price & name");

			Assert.assertEquals(actualProduct, "Dell i7 8gb", "product name mismatch");
			Assert.assertEquals(actualPrice, "700", "price mismatch");

		}
		
	}

