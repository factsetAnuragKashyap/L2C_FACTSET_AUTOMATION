package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L2C_LegalAgreement_Page"                                
     , summary=""
     , relativeUrl=""
     , connection="SivaSaiArava"
     )             
public class L2C_LegalAgreement_Page {
	WebDriver driver;
 
	public L2C_LegalAgreement_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Legal Agreements']")
	public WebElement legalAgreements;
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='New']")
	public WebElement New_btn;
	@BooleanType()
	@FindBy(xpath = "//span[text()='Legacy Agreements']/ancestor::label/div[@class='changeRecordTypeOptionLeftColumn']")
	public WebElement RecordType_Agreement;
	@ButtonType()
	@FindBy(xpath = "//button[normalize-space(.)='Next']")
	public WebElement Next_btn;
	@TextType()
	@FindBy(xpath = "//label[text()='Account Name']/parent::lightning-grouped-combobox//div/input[@type='text']")
	public WebElement accountName_NewAgreement;
	@TextType()
	@FindBy(xpath = "//label[text()='Legacy - Agreement Sub-Type']/parent::div//button[@role='combobox']")
	public WebElement legacyAgreementSubType;
	@TextType()
	@FindBy(xpath = "//input[@name=\"Schedule_Number__c\"]")
	public WebElement scheduleNumber;
	@TextType()
	@FindBy(xpath = "//input[@name='Schedule_Name__c']")
	public WebElement scheduleName;
	@TextType()
	@FindBy(xpath = "//input[@name='Initial_Term_Start_Date__c']")
	public WebElement initialTermStartDate;
	@TextType()
	@FindBy(xpath = "//input[@name='Initial_Term_End_Date__c']")
	public WebElement initialTermEndDate;
	@TextType()
	@FindBy(xpath = "//label[text()='License Agreement Type']/parent::div//lightning-base-combobox")
	public WebElement LicenseAgreement_Type;
	@TextType()
	@FindBy(xpath = "//label[text()='FactSet Entity']/parent::div//button[@role='combobox']")
	public WebElement Factset_Entity;
	@TextType()
	@FindBy(xpath = "//label[text()='Cancellation Terms (Y/N)']/parent::div//button[@role='combobox']")
	public WebElement cancellationTermsYN;
	@TextType()
	@FindBy(xpath = "//label[text()='Partial Cancellation Option (Y/N)']/parent::div//button[@role='combobox']")
	public WebElement partialCancellationOptionYN;
	@TextType()
	@FindBy(xpath = "//input[@name='Cancellation_Notice_Period__c']")
	public WebElement cancellationNoticePeriod;
	@TextType()
	@FindBy(xpath = "//label[text()='Minimums (Y/N)']/parent::div//button[@role='combobox']")
	public WebElement minimumsYN;
	@TextType()
	@FindBy(xpath = "//label[text()='First Price Increase Date (if appl)']/parent::div//input")
	public WebElement firstPriceIncreaseDateIfAppl;
	@TextType()
	@FindBy(xpath = "//label[text()='Rolling 1 Year Lock (Y/N)']/parent::div//button[@role='combobox']")
	public WebElement rolling1YearLockYN;
	@TextType()
	@FindBy(xpath = "//label[text()='Invoicing Frequency']/parent::div//button[@role='combobox']")
	public WebElement invoicingFrequency;
	@TextType()
	@FindBy(xpath = "//label[text()='Legal Authorized Affiliates']/parent::lightning-textarea//textarea")
	public WebElement Legal_Authorized_Affiliates_cField;
	@TextType()
	@FindBy(xpath = "//label[text()='Legal Authorized Locations']/parent::lightning-textarea//textarea")
	public WebElement Legal_Authorized_Locations_cField;
	@TextType()
	@FindBy(xpath = "//label[text()='Product Name']/parent::lightning-textarea//textarea")
	public WebElement productName;
	@ButtonType()
	@FindBy(xpath = "//button[@name='SaveEdit']")
	public WebElement SaveEdit;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegacy_Document_Number_cField']//input")
	public WebElement legacyDocumentNumber;
	@ButtonType()
	@FindBy(xpath = "//div//button[@name='Clone']")
	public WebElement Clone;
	@TextType()
	@FindBy(xpath = "//span[text()='Legal Agreement Full Name']/ancestor::record_flexipage-record-field//lightning-formatted-text")
	public WebElement RecordLegal_Agreement_Full_Name_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegal_Agreement_Full_Name_cField']//slot/lightning-formatted-text")
	public WebElement title;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//h1[normalize-space(.)='Legal Agreements']")
	public WebElement legalpagetitle;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='window']")
	public WebElement RecordAPXT_Redlining_Account_cField;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//span[normalize-space(.)='6/1/2021']/slot[@name='output']/lightning-formatted-text")
	public WebElement RecordInitial_Term_Start_Date_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordInitial_Term_End_Date_cField']//lightning-formatted-text")
	public WebElement RecordInitial_Term_End_Date_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLicense_Agreement_Type_cField']//lightning-formatted-text")
	public WebElement RecordLicense_Agreement_Type_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordFactSet_Entity_cField']//lightning-formatted-text")
	public WebElement RecordFactSet_Entity_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordCancellation_Terms_cField']//lightning-formatted-text[@slot='output']")
	public WebElement RecordCancellation_Terms_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordMinimums_cField']//lightning-formatted-text[@slot='output']")
	public WebElement RecordMinimums_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordCancellation_Notice_Period_cField']//lightning-formatted-text")
	public WebElement RecordCancellation_Notice_Period_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordFirst_Price_Increase_Date_if_appl_cField']//lightning-formatted-text")
	public WebElement RecordFirst_Price_Increase_Date_if_appl_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordInvoicing_Frequency_cField']//lightning-formatted-text")
	public WebElement RecordInvoicing_Frequency_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegal_Authorized_Affiliates_cField']//lightning-formatted-text")
	public WebElement RecordLegal_Authorized_Affiliates_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegal_Authorized_Locations_cField']//lightning-formatted-text")
	public WebElement RecordLegal_Authorized_Locations_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAPXT_Redlining_Status_cField']//lightning-formatted-text")
	public WebElement RecordProduct_Name_cField;
	String agreementType = "//span[text()='%s']/ancestor::label//span[@class='slds-radio--faux']";
	
	/**Select the LegalAgreementType**/
	public void selectLegalAgreementType(String selectType){
	//driver.findElement(By.xpath("//span[text()='Legacy Agreements']/ancestor::label//span[@class='slds-radio--faux']")).click();
	driver.findElement(By.xpath(String.format(agreementType,selectType))).click();
	}
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegal_Agreement_Full_Name_cField']//lightning-formatted-text")
	public WebElement RecordLegal_Agreement_Full_Name_cField1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordPayment_Terms_days_cField']//input")
	public WebElement paymentTermsDays;
	@ButtonType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordFactSet_Entity_cField']//button[@title='Edit FactSet Entity']")
	public WebElement RecordFactSet_Entity_cField_EditBtn;
	@ButtonType()
	@FindBy(xpath = "//button[@title='Edit FactSet Entity']")
	public WebElement FactSet_Entity_EditBtn;
	@ButtonType()
	@FindBy(xpath = "//button[@title='Edit FactSet Entity']/span[@class='inline-edit-trigger-icon slds-button__icon slds-button__icon_hint']")
	public WebElement RecordAPXT_Redlining_Effective_Date_cField;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Edit Account Name']")
	public WebElement RecordAPXT_Redlining_Account_cField1;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Edit Effective Date']")
	public WebElement Effective_date_EditBtn;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id=\"RecordLicense_Agreement_Type_cField\"]//button[@part='input-button']")
	public WebElement RecordLicense_Agreement_Type_cField1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordCancellation_Notice_Requirements_cField']//input")
	public WebElement RecordCancellation_Notice_Requirements_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAPXT_Redlining_Status_cField']//button[@role='combobox']")
	public WebElement RecordAPXT_Redlining_Status_cField;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//span[normalize-space(.)='Upload Files']/lightning-primitive-icon")
	public WebElement NewFile;
	@ButtonType(file = true)
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//span[normalize-space(.)='Upload Files']")
	public WebElement NewFile1;			
}
