package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="MainPageObjects"                                
     , summary=""
     , relativeUrl=""
     , connection="SivaSaiArava"
     )             
public class MainPageObjects {

	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Accounts']")
	public WebElement accounts;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Opportunities']")
	public WebElement opportunities;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Quotes']")
	public WebElement quotes;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Tasks']")
	public WebElement tasks;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Home']")
	public WebElement home;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Contacts']")
	public WebElement contacts;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Report Library']")
	public WebElement reportLibrary;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Cases']")
	public WebElement cases;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Legal Agreements']")
	public WebElement legalAgreements;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//h1[normalize-space(.)='Accounts']")
	public WebElement accountsPage_Ele;
	@LinkType()
	@FindBy(xpath = "//a[@title=\"New\"and @role='button']")
	public WebElement accountNew_Btn;
	@TextType()
	@FindBy(xpath = "//h2[text()='New Account']")
	public WebElement newAccount_Ele;
	@BooleanType()
	@FindBy(xpath = "//span[text()='Main']/ancestor::label//span[@class=\"slds-radio--faux\"]")
	public WebElement mainRecordType_Btn;
	@ButtonType()
	@FindBy(xpath = "//button[normalize-space(.)='Next']")
	public WebElement nextButton;
	@TextType()
	@FindBy(xpath = "//label[text()='Account Name']/parent::div/div")
	public WebElement Name;
	@TextType()
	@FindBy(xpath = "//label[text()='External Account Name']/parent::div/div")
	public WebElement External_Account_Name__c;
	@TextType()
	@FindBy(xpath = "//legend[text()='Address']/parent::fieldset//input[@placeholder=\"Search Address\"]")
	public WebElement address;
	@TextType()
	@FindBy(xpath = "//label[text()='Firm Description']/parent::div/div")
	public WebElement Firm_Description_dp;
	@TextType()
	@FindBy(xpath = "//lightning-base-combobox-item[@data-value=\"Institutional Asset Management\"]")
	public WebElement firmDescriptionValue_dpv;
	@ButtonType()
	@FindBy(xpath = "//button[@name='SaveEdit']")
	public WebElement save;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordStageNameField']//button/span")
	public WebElement RecordStageNameField;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//input[@name='Account-search-input']")
	public WebElement listSearch;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='L2C_Automation_User_Account_01']")
	public WebElement ACCOUNT_NAME;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='Account.Amendment_Quote']")
	public WebElement Account_Inbound_Order_Btn;
			
}
