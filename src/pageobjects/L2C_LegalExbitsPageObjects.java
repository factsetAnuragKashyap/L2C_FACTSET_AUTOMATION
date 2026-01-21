package pageobjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L2C_LegalExbitsPageObjects"                                
     , summary=""
     , relativeUrl=""
     , connection="SystemAdmin_Dev"
     )             
public class L2C_LegalExbitsPageObjects {
     WebDriver driver;
 
	public L2C_LegalExbitsPageObjects(WebDriver driver)
	{
		this.driver=driver;
	}

	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//h1[normalize-space(.)='Legal Exhibits']")
	public WebElement LegalExhibitPageTitle;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='New']")
	public WebElement New;
	@TextType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//h2[normalize-space(.)='New Legal Exhibit: CTS Exhibit']")
	public WebElement newLegalExhibitsTitle;
	@TextType()
	@FindBy(xpath = "//label[text()='Legal Exhibit Name']/parent::div//input")
	public WebElement legal_Exhibit_Name;
	@TextType()
	@FindBy(xpath = "//label[text()='Legal Agreement Name']/parent::lightning-grouped-combobox//input")
	public WebElement Legal_Agreement_Name__c;
	@TextType()
	@FindBy(xpath = "//button[@aria-label='Exhibit Type']")
	public WebElement exhibitType;
	@TextType()
	@FindBy(xpath = "//button[@aria-label='Exhibit Status']")
	public WebElement exhibitStatus;
	@TextType()
	@FindBy(xpath = "//label[text()='Product Name']/parent::lightning-grouped-combobox//input")
	public WebElement Product_Name__c;
	@BooleanType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegacy_Exhibit_cField']//input")
	public WebElement legacyExhibit;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordLegacy_Product_Data_cField']//textarea")
	public WebElement Legacy_Product_Data__c;
	@ButtonType()
	@FindBy(xpath = "//button[@name='SaveEdit']")
	public WebElement save;
	@ButtonType()
	@FindBy(xpath = "//button[@name='Edit']")
	public WebElement Edit;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAuthorized_Use_Case_cField']")
	public WebElement authorizedUseCase;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordUnit_of_Measurement_cField']//button")
	public WebElement unitOfMeasurement;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordNumber_of_Languages_cField']//input")
	public WebElement numberOfLanguages;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSubscription_Tier_1_cField']//input")
	public WebElement subscriptionTier1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAnnual_Service_Fees_Tier_1_cField']//input")
	public WebElement annualServiceFeesTier1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSubscription_Tier_2_cField']//input")
	public WebElement subscriptionTier2;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAnnual_Service_Fees_Tier2_cField2']//input")
	public WebElement Annual_Service_Fees_Tier2__c;
	
	
	public String deliveryPlatformOption_Ele = "//span[@part='label' and text()='%s']//ancestor::records-record-layout-checkbox[@data-input-element-id='input-field']//input";
	public void selectDeliveryPlatform(String option) {
	String xpath = String.format(deliveryPlatformOption_Ele, option);
	driver.findElement(By.xpath(xpath)).click();
	}

	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordUpdate_Frequency_cField']//button[@role='combobox']")
	public WebElement updateFrequency;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_Items_cField']//button[@role='combobox']")
	public WebElement dataItems;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_History_cField']//button[@role='combobox']")
	public WebElement dataHistory;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_History_Custom_Text_cField']//div[@part='rich-text-editor-textarea']//div")
	public WebElement Data_History_Custom_Text__c;
	
	String securityUniverseOption_Ele = "//span[text()='%s']/ancestor::lightning-input//input";
	/****SelectSecurityUniverseCheckBoxValue***/
	public void selectSecurityUniverse(String option){
	String xpathValue = String.format(securityUniverseOption_Ele, option);
	driver.findElement(By.xpath(xpathValue)).click();
	}

	@BooleanType()
	@FindBy(xpath = "//span[@part='label' and text()='Snowflake']//ancestor::records-record-layout-checkbox[@data-input-element-id='input-field']//input")
	public WebElement snowflake;
	@TextType()
	@FindBy(xpath = "//span[@part='label' and text()='Standard Delivery (FTP/SFTP)']//ancestor::records-record-layout-checkbox[@data-input-element-id='input-field']//input")
	public WebElement StandardDelivery_Check;
	@BooleanType()
	@FindBy(xpath = "//span[text()='Global']/ancestor::lightning-input//input")
	public WebElement global;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordWorkflow_cField']//span[@title='Research']")
	public WebElement Workflow;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[normalize-space(.)='Move to ChosenMove selection to Chosen']")
	public WebElement moveToChosenMoveSelectionToChosen;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordTeamOrGroupDescription_cField']//input")
	public WebElement TeamOrGroupDescription__c;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAuthorized_Use_Case_cField']//lightning-formatted-text")
	public WebElement RecordAuthorized_Use_Case_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordUnit_of_Measurement_cField']//lightning-formatted-text[@slot='output']")
	public WebElement RecordUnit_of_Measurement_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordNumber_of_Languages_cField']//lightning-formatted-number")
	public WebElement RecordNumber_of_Languages_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSubscription_Tier_1_cField']//lightning-formatted-number")
	public WebElement RecordSubscription_Tier_1_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSubscription_Tier_2_cField']//lightning-formatted-number")
	public WebElement RecordSubscription_Tier_2_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAnnual_Service_Fees_Tier_1_cField']//lightning-formatted-number")
	public WebElement RecordAnnual_Service_Fees_Tier_1_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAnnual_Service_Fees_Tier2_cField2']//lightning-formatted-number")
	public WebElement RecordAnnual_Service_Fees_Tier2_cField2;
	@TextType()
	@FindBy(xpath = "//lightning-formatted-text[@slot=\"primaryField\"]")
	public WebElement title;
	@TextType()
	@FindBy(xpath = "//records-record-layout-rich-text[@data-input-element-id=\"input-field\"]//div[@aria-label=\"Data History Custom Text\"]//div[@class=\"slds-rich-text-editor__textarea slds-grid\"]")
	public WebElement Data_History_Custom_Text__c1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordDPlatformSnowflake_cField']")
	public WebElement RecordDPlatformSnowflake_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordUpdate_Frequency_cField']//lightning-formatted-text")
	public WebElement RecordUpdate_Frequency_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_Items_cField']//lightning-formatted-text[@slot='output']")
	public WebElement RecordData_Items_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_History_cField']//lightning-formatted-text")
	public WebElement RecordData_History_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordTeamOrGroupDescription_cField']//lightning-formatted-text")
	public WebElement RecordTeamOrGroupDescription_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordWorkflow_cField']//lightning-formatted-text")
	public WebElement RecordWorkflow_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAPXT_Redlining_Status_cField']//button[@role='combobox']")
	public WebElement RecordAPXT_Redlining_Status_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAPXT_Redlining_Status_cField']//lightning-formatted-text")
	public WebElement RecordProduct_Name_cField;
	String agreementType = "//span[text()='%s']/ancestor::label//span[@class='slds-radio--faux']";
	

}
