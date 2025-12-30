
package testng_com.crm.genericbaseUtility;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentTest;
import com.comcast.crm.generic.databaseutility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	// create Object
	public DataBaseUtility dLib = new DataBaseUtility();
	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public JavaUtility jLib = new JavaUtility();
	public WebDriverUtility wlib = new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public static ExtentTest test;

	public String username;
	public String password;

	@BeforeClass

	public void configBC() throws Throwable {

		// String BROWSER = Browser;
		String BROWSER = fLib.getDataFromPropertiesFile("browser");

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else {
			driver = new ChromeDriver();
		}

		System.out.println("===Launch the BROWSER===");
		UtilityClassObject.setDriver(driver);
	    sdriver = driver;

	}

	@AfterClass
	public void configAC() {
		System.out.println("====close the BROWSER====");

		driver.quit();
	}

	@BeforeMethod
	public void configBM() throws Throwable {
		String url = fLib.getDataFromPropertiesFile("url");
		username = fLib.getDataFromPropertiesFile("username");
		password = fLib.getDataFromPropertiesFile("password");

		LoginPage lp = new LoginPage(driver);
		driver.manage().window().maximize();
		wlib.waitForPageToLoad(driver);
		driver.get(url);
		lp.getLoginEdt().click();
		lp.loginToapp(username, password);

	}

//	@AfterMethod
//	public void configAM() throws InterruptedException {
//		System.out.println("==logout==");
//
//		HomePage hp = new HomePage(driver);
//		hp.logout();

}
