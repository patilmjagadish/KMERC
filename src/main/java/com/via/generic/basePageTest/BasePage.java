package com.via.generic.basePageTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.via.generic.listners.TestListner;
import com.via.generic.webdriverutility.*;


public class BasePage extends TestListner {

	
		public WebDriver driver=null;
		public WebdriverHelper wlib;
		
			@org.testng.annotations.BeforeClass
			public void openBrowsers()
			{
				 String Browser="Chrome";
				if(Browser.equals("Chrome"))
				{
					driver=new ChromeDriver();
				}
				else if(Browser.equals("Firefox"))
				{
					driver=new FirefoxDriver();
				}
				else if(Browser.equals("Edge"))
				{
					driver=new EdgeDriver();
				}
				else {
					driver=new ChromeDriver();
				}
				UtilityObjectHelper.setDriver(driver);
				wlib=new WebdriverHelper(driver);
				driver.manage().window().maximize();
				wlib.waitForPageToLoad();
				 //driver.get("https://49.204.72.13:8443");
				driver.get("https://www.facebook.com");
				
			}
			@org.testng.annotations.AfterClass
			public void closeBrowser()
			{
				driver.close();
			}
		}


