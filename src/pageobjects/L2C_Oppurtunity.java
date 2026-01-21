package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L2C_Oppurtunity"                                
     , summary=""
     , relativeUrl=""
     , connection="SivaSaiArava"
     )             
public class L2C_Oppurtunity {

	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordNameField']//input")
	public WebElement oppurtunityName;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAccountIdField']//input")
	public WebElement RecordAccountIdField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordStageNameField']//button/span")
	public WebElement RecordStageNameField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordCloseDateField']//input")
	public WebElement RecordCloseDateField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSentiment_cField']//button/span")
	public WebElement RecordSentiment_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSentiment_cField']//button/span")
	public WebElement RecordSentiment_cField1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSentiment_cField']//lightning-base-combobox//button/span")
	public WebElement RecordSentiment_cField2;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[@name='SaveEdit']")
	public WebElement SaveEdit;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordStageNameField']//button[@role='combobox']")
	public WebElement RecordStageNameField1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordSentiment_cField']//button[@role='combobox']")
	public WebElement RecordSentiment_cField3;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='Opportunity.New_Contract_Quote']")
	public WebElement Opportunity_New_Contract_Quote;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='New Contract Quote']")
	public WebElement Opportunity_New_Contract_Quote1;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Show more actions']")
	public WebElement showMoreActions;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='New']")
	public WebElement accountNew_Btn;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='MoreTabs']")
	public WebElement moreTabs;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Details']")
	public WebElement details;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Change Record Type']")
	public WebElement RecordRecordTypeIdField;
	@BooleanType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//label[normalize-space(.)='Add-On']/div[1]/span")
	public WebElement RecordType;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[normalize-space(.)='Next']")
	public WebElement save;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='Opportunity.Amendment_Sales']")
	public WebElement Opportunity_Amendment_Sales;
	@ChoiceListType()
	@FindBy(xpath = "//select[@name='Amendment_Reason']")
	public WebElement Amendment_Reason;
	@ChoiceListType()
	@FindBy(xpath = "//select[@name='pickContracts']")
	public WebElement Pick_a_Contract;
	@ChoiceListType()
	@FindBy(xpath = "//select[@name='Pick_a_Contract']")
	public WebElement Pick_a_Contract_InBound_Order;
			
}
