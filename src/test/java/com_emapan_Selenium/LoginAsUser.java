package com_emapan_Selenium;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;

import org.testng.annotations.Test;

import com.via.generic.basePageTest.BasePage;
import com.via.generic.objectrepository.HomePage;
import com.via.generic.objectrepository.Login;
import com.via.generic.objectrepository.SuperAdminLogin;
 @Listeners(com.via.generic.listners.TestListner.class)
public class LoginAsUser extends BasePage{
@Test
public void loginAsUser() throws InterruptedException
{      
	      Login log=new Login(driver);
	          log.getUserNameTF().sendKeys("8050740930");
	          log.getPasswordTF().sendKeys("JP198@bldea()");
	          log.getLoginButton().click();
//	HomePage HM=new HomePage(driver);
//	SuperAdminLogin admin=new SuperAdminLogin(driver);
//	    HM.getLogin().click();
//	    String parentWindow = driver.getWindowHandle();
//	    String title = driver.getTitle();
//	    
//	    Set<String> allwindow = driver.getWindowHandles();
//	        for(String window :allwindow)
//	        {
//	        	if(!window.equals(parentWindow))
//	        	  driver.switchTo().window(window);
//
//	              admin.getUsername().sendKeys("superadmin");
//	              admin.getPassword().sendKeys("opr@123");
//	              Thread.sleep(50);
//	              break;
//	        }
	    
	
	
}
}
