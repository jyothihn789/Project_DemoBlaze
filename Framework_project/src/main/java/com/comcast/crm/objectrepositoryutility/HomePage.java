package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class HomePage {

	WebDriver driver;
	WebDriverUtility wlib;

	public HomePage(WebDriver driver,WebDriverUtility wlib) {
		this.driver = driver;
		this.wlib=wlib;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "login2")
	private WebElement LoginEdt;

	@FindBy(xpath = "//a[text()='Phones']")
	private WebElement phoneEdt;
	
	@FindBy(linkText = "Laptops")
	private WebElement laptopEdt;

	@FindBy(linkText = "Contact")
	private WebElement contactEdt;
	
	@FindBy(xpath="//a[text()='Monitors']")
	private WebElement MonitorEdt;


	public WebElement getMonitorEdt() {
		return MonitorEdt;
	}

	public WebElement getContactEdt() {
		return contactEdt;
	}

	public WebElement getLaptopEdt() {
		return laptopEdt;
	}

	public WebElement getLoginEdt() {
		return LoginEdt;
	}

	public WebElement getPhoneEdt() {
		return phoneEdt;
	}

}
