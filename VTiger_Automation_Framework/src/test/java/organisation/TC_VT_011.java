package organisation;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListnerUtility;
import com.crm.vtiger.objectrepository.HomePage;

@Listeners  (ListnerUtility.class)
public class TC_VT_011 extends BaseClass {
	@Test
	public void clickOnOrganisation() {
		HomePage hp = new HomePage(driver);
		hp.getOrganizationLink().click();
		Assert.assertTrue(driver.getTitle().contains("Organizations"));
		test.log(Status.PASS, "Organisations page is displayed");
	}
}
