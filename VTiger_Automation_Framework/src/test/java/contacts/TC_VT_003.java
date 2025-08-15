package contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListnerUtility;
import com.crm.vtiger.objectrepository.ContactsPage;
import com.crm.vtiger.objectrepository.HomePage;

@Listeners(ListnerUtility.class)
public class TC_VT_003 extends BaseClass{
	@Test
	public void createContactWithOrganisation() throws EncryptedDocumentException, IOException {
	HomePage hp = new HomePage(driver);
	hp.getContactsLink().click();
	
	ContactsPage cp= new ContactsPage(driver);
	cp.getCreatebutton().click();
	cp.getLastnameTextfield().sendKeys(eutil.GetStringDataFromExcel("Contact", 1, 0));
	cp.getOrganisationSelectIcon().click();
	
	wutil.SwitchToWindow(driver, "Accounts&action");
	cp.getFirstOrganisation().click();
	
	wutil.SwitchToWindow(driver, "Contacts&action");
	cp.getSaveButton().click();
	Assert.assertTrue(cp.getHeaderText().isDisplayed());
	test.log(Status.PASS, "Contact has been created with organisation name");
	}
}
