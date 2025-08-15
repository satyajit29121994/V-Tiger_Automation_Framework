package com.crm.vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement createbutton;
	
	@FindBy(name="lastname")
	private WebElement lastnameTextfield;
	
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstnameTextfield;
	
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement headerText;
	
	@FindBy(xpath="(//img[@title='Select'])[1]")
	private WebElement organisationSelectIcon;
	
	@FindBy(id="1")
	private WebElement firstOrganisation;
	
	@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveButton;
	
	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getFirstOrganisation() {
		return firstOrganisation;
	}

	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrganisationSelectIcon() {
		return organisationSelectIcon;
	}

	public WebElement getHeaderText() {
		return headerText;
	}

	public WebElement getCreatebutton() {
		return createbutton;
	}

	public WebElement getLastnameTextfield() {
		return lastnameTextfield;
	}

	public WebElement getFirstnameTextfield() {
		return firstnameTextfield;
	}
}
