package com_emapan_Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Kar_web_Lgoin {
	
	
	@Test
	public void LoginUser()
	{
		
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		        // Ensure you provide the correct URL
		        driver.get("https://emapan.karnataka.gov.in/Default.aspx"); 

		        // Locate the dropdown
		        WebElement dd = driver.findElement(By.xpath("//select[@name='ddlLanguage']"));
		        
		        // Ensure the dropdown is present and interactable
		        if (dd.isDisplayed() && dd.isEnabled()) {
		            Select languageDD = new Select(dd);
		            languageDD.selectByValue("1"); // Ensure this value exists in the <option> list
		        } else {
		            System.out.println("Dropdown is not visible or enabled.");
		        }
		        
		        driver.findElement(By.xpath("//input[@value='Click Here to Login']")).click();
		        
		        driver.findElement(By.xpath("//input[@name='UserName']")).sendKeys("Jagadish12");
		        
		        driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("Test123");
		        
		        driver.findElement(By.xpath("//input[@name='LoginButton']")).click();
		        
		        driver.findElement(By.xpath("//a[text()='Apply for New License']")).click();

		        // Close the browser
		       // driver.quit();
		    }
		

		
	}


