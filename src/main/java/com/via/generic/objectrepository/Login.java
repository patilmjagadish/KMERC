package com.via.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
		/**
		 * This class Describes facebook Login page
		 * @param driver
		 */
	public Login(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
		@FindBy(id = "email")
		private WebElement userNameTF;
		@FindBy(id="paswakdbfurf")
		private WebElement passwordTF;
		@FindBy(xpath="//button[text()='Log in']")
		private WebElement loginButton;
		public WebElement getUserNameTF() {
			return userNameTF;
		}
		public WebElement getPasswordTF() {
			return passwordTF;
		}
		public WebElement getLoginButton() {
			return loginButton;
		}
	

}
