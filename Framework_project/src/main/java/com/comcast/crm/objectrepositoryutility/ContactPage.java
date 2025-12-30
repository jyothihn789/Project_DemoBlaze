package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPage {
	WebDriver driver;

	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	@FindBy(id ="recipient-email")
	private WebElement EmailEdt;

	@FindBy(id ="recipient-name")
	private WebElement NameEdt;
	
	@FindBy(id="message-text")
	private WebElement MsgEdt;
	
	@FindBy(xpath="//button[text()='Send message']")
	private WebElement SendmsgEdt;

	public WebElement getEmailEdt() {
		return EmailEdt;
	}

	public WebElement getNameEdt() {
		return NameEdt;
	}

	public WebElement getMsgEdt() {
		return MsgEdt;
	}

	public WebElement getSendmsgEdt() {
		return SendmsgEdt;
	}
	
	public void verifyContact(String Email,String Name,String message) {
		EmailEdt.sendKeys(Email);
		NameEdt.sendKeys(Name);
		MsgEdt.sendKeys(message);
	}
	
	
	
}
