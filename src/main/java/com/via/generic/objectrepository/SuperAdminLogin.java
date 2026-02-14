package com.via.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SuperAdminLogin {

	/**
	 * This Class Describes SuperAdmin Login of KMERC Department 
	 * 
	 */
	@FindBy (xpath = "//input[@id='txtUserID']")
	private WebElement username;
	@FindBy(xpath = "//input[@id='pswd']")
	private WebElement password;
	public SuperAdminLogin(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement getUsername() {
		return username;
	}
	public WebElement getPassword() {
		return password;
	}
	
}
