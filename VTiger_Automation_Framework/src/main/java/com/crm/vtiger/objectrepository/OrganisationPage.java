
package com.crm.vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationPage {
	
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement createIcon;
	
	@FindBy(name="accountname")
	private WebElement organisationNameTextField;
	
	@FindBy(xpath="//input[@name='button'])[1]")
	private WebElement saveButton;
	
	public OrganisationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateIcon() {
		return createIcon;
	}

	public WebElement getOrganisationNameTextField() {
		return organisationNameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
}
