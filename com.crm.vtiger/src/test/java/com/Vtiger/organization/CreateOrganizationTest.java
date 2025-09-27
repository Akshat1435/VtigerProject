package com.Vtiger.organization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Vtiger.ObjectRepository.HomePage;
import com.Vtiger.ObjectRepository.OrganizationPage;
import com.crm.vtiger.GenericLibrary.BaseClass;
import com.crm.vtiger.GenericLibrary.FileUtils;
import com.crm.vtiger.GenericLibrary.JavaUtility;
import com.crm.vtiger.GenericLibrary.ListenerImplementation;

@Listeners(ListenerImplementation.class)
public class CreateOrganizationTest extends BaseClass {
    @Test
	public void createOrg() throws EncryptedDocumentException, IOException {
		HomePage hp =new HomePage(driver);
		hp.clickonOrganization(driver);
		OrganizationPage op =new OrganizationPage(driver);
		FileUtils f = new FileUtils();
		JavaUtility jutil=new JavaUtility();
		int ran = jutil.getRandom(25);
		String name= f.readStringDataFromExcel("sheet1", 1, 1);
		op.createorg(driver, name+" "+ran,"Engineering");
	}
    
    @Test
   	public void intentionalFail() {
   		Assert.fail();
   	}
}
