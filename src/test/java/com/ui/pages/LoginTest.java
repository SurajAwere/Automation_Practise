package com.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.BrowserUtility;

public class LoginTest  {

	public static void main(String[] args) {

		
		WebDriver wd = new ChromeDriver();
		
		BrowserUtility browserUtility = new BrowserUtility(wd);
		
		browserUtility.gotoWebsite("http://www.automationpractice.pl/index.php");
		browserUtility.maximizeWindow();
		
		By SignInLinkLocator = By.xpath("//a[contains(text(),\"Sign in\")]");
		WebElement SignInWebElement = wd.findElement(SignInLinkLocator);
		SignInWebElement.click();
		
		By emailtextboxLocator = By.id("email");
		WebElement emailtextboxWebElement = wd.findElement(emailtextboxLocator);
		emailtextboxWebElement.sendKeys("suraj7@gmail.com");
		
		By passwordLocator = By.id("passwd");
		WebElement passwordWebElement = wd.findElement(passwordLocator);
		passwordWebElement.sendKeys("suraj12341");
		
		By SubmitbuttonLocator = By.id("SubmitLogin");
		WebElement SubmitbuttonWebElement = wd.findElement(SubmitbuttonLocator);
		SubmitbuttonWebElement.click();
		
		
	}

}
