package contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.Status;
import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListnerUtility;
import com.crm.vtiger.objectrepository.ContactsPage;
import com.crm.vtiger.objectrepository.HomePage;

@Listeners(ListnerUtility.class)
public class TC_VT_002 extends BaseClass{
	public void createContact() throws EncryptedDocumentException, IOException {
	HomePage hp= new HomePage(driver);
	hp.getContactsLink().click();
	
	ContactsPage cp= new ContactsPage(driver);
	cp.getCreatebutton().click();
	cp.getLastnameTextfield().sendKeys(eutil.GetStringDataFromExcel("Contacts", 1, 0));
	Assert.assertEquals(cp.getHeaderText().isDisplayed(), true);
	test.log(Status.PASS, "Contact has been created");
	}
}
