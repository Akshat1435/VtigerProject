package com.Vtiger.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.vtiger.GenericLibrary.SeleniumUtility;

public class OrganizationPage {

	//decleration
		@FindBy(xpath = "//img[@alt='Create Organization...']")
		private WebElement plusicon;
		
		@FindBy(name = "accountname")
		private WebElement orgname;
		
		@FindBy(name = "industry")
		private WebElement industryaddress;
		
		@FindBy(name = "accounttype")
		private WebElement typeaddress;
		
		@FindBy(name = "assigntype")
		private WebElement assignedTo;
		
		@FindBy(name = "button")
		private WebElement savebtn;
		
		@FindBy(xpath = "//input[@value='  Cancel  ']")
		private WebElement cancelbtn;
		
		//intialization
		public OrganizationPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		//utilization
		public WebElement getPlusicon() {
			return plusicon;
		}

		public WebElement getOrgname() {
			return orgname;
		}

		public WebElement getIndustryaddress() {
			return industryaddress;
		}

		public WebElement getTypeaddress() {
			return typeaddress;
		}

		public WebElement getAssignedTo() {
			return assignedTo;
		}

		public WebElement getSavebtn() {
			return savebtn;
		}

		public WebElement getCancelbtn() {
			return cancelbtn;
		}
		
		//business logic
	    public void createorg(WebDriver driver,String name,String value) {
	     OrganizationPage op =new OrganizationPage(driver);
	     op.getPlusicon().click();
	     op.getOrgname().sendKeys(name);
	     WebElement addess1=op.getIndustryaddress();
	     SeleniumUtility sutil=new SeleniumUtility();
	     sutil.selectOptionByValue(addess1, value);
	     
	    	
	    }
}
