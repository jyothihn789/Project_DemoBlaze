package com.comcast.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.comcast.crm.generic.fileutility.FileUtility;

public class LoginPage extends FileUtility {
	public FileUtility fLib = new FileUtility();
	
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	
	@FindBy(id = "loginusername")
	private WebElement usernameEdt;

	@FindBy(id = "loginpassword")
	private WebElement passwordBtn;
	
	@FindBy(xpath="//button[text()='Log in']")
	private WebElement Login2Btn;
	
	@FindBy(xpath="//li[@class=\'nav-item active\']")
	private WebElement homeBtn;
	
	@FindBy(id = "login2")
	private WebElement LoginEdt;

	
	public WebElement getLoginEdt() {
		return LoginEdt;
	}

	public WebElement getUsernameEdt() {
		return usernameEdt;
	}

	public WebElement getPasswordBtn() {
		return passwordBtn;
	}
	
	public WebElement getLogin2Btn() {
		return Login2Btn;
	}
	

	public WebElement getHomeBtn() {
		return homeBtn;
	}


	public void loginToapp(String username, String password) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(usernameEdt)).sendKeys(username);
	   // usernameEdt.sendKeys(username);
		passwordBtn.sendKeys(password);
		Login2Btn.click();
	}

}
