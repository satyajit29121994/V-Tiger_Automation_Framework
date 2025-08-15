package com.crm.vtiger.genericutility;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.crm.vtiger.objectrepository.HomePage;
import com.crm.vtiger.objectrepository.LoginPage;


public class BaseClass {
	
	public static ExtentReports ereport;	//made the ExtentReport global
	public static WebDriver driver;
	public static ExtentTest test;			//This is written later
	
	public JavaUtility jutil = new JavaUtility(); //to make this as a global variable and use this in below codes
	public WebDriverUtility wutil = new WebDriverUtility();
	public FileUtility futil = new FileUtility();
	public ExcelUtility eutil = new ExcelUtility();
	
	@BeforeSuite
	public void reportCounfig() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./HTML_Reports/ExtentReport_"+jutil.GetSystemTime()+".html");
		//ExtentReports ereport = new ExtentReports();		
		//here we have to use this again and again so we make it global
		ereport= new ExtentReports();
		ereport.attachReporter(spark);
	}
	
	@BeforeClass
	public void openBrowser() throws IOException {
		driver= new ChromeDriver();
		wutil.maximize(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(futil.GetDataFromProperty("url"));
	}
	
	@BeforeMethod
	public void login() throws IOException {
		LoginPage lp= new LoginPage(driver);
		lp.getUsernameTextField().sendKeys(futil.GetDataFromProperty("username"));
		lp.getPasswordTextField().sendKeys(futil.GetDataFromProperty("password"));
		lp.getLoginButton().click();
	}
	
	@AfterMethod
	public void logout() {
		HomePage hp = new HomePage(driver);
		wutil.mouseHover(driver, hp.getProfileIcon());
		hp.getSignOutLink().click();
	}
		
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	@AfterSuite
	public void reportBackup() {
		ereport.flush(); 
	}
}
