package contacts;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListnerUtility;
import com.crm.vtiger.objectrepository.HomePage;

@Listeners(ListnerUtility.class)
public class TC_VT_001 extends BaseClass {
	@Test
	public void clickOnContacts() {
		HomePage hp = new HomePage(driver);
		hp.getContactsLink().click();
		Assert.assertTrue(driver.getTitle().contains("Contacts"));
		test.log(Status.PASS, "contacts page is displayed");
	}
	
	
}
