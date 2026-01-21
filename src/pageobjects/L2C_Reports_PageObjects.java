package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L2C_Reports_PageObjects"                                
     , summary=""
     , relativeUrl=""
     , connection="SivaSaiArava"
     )             
public class L2C_Reports_PageObjects {

	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Reports']")
	public WebElement reports;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='All Folders']")
	public WebElement All_Folders;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//div/input")
	public WebElement listSearch;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CLM Reports']")
	public WebElement CLM_Reports;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CTS Reports']")
	public WebElement CTS_Reports;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CTS Renewal Calendar by Account']")
	public WebElement renewalCalendarByAccount;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CTS Renewal Calendar by Specialist']")
	public WebElement renewalCalendarBySpecialist;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CTS Exhibits by Account']")
	public WebElement exhibitsByAccount;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements by Account']")
	public WebElement legal_Agreement_By_Account;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='CLM Legal Reports']")
	public WebElement CLM_Legal_Reports_Folder;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements w/ Cancellation Terms']")
	public WebElement name;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements - End Date 6 Months']")
	public WebElement name1;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements w/Initial Term End Date']")
	public WebElement Legal_Agreements_w_Initial_Term_End_Date;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements w/ 1st Price Inc. Date']")
	public WebElement Legal_Agreements_w__1st_Price_Inc__Date;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements - End Date 1 Year']")
	public WebElement Legal_Agreements___End_Date_1_Year;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements w/ Minimums']")
	public WebElement Legal_Agreements_w__Minimums;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements w/o Rolling 1 Yr Lock']")
	public WebElement Legal_Agreements_w_o_Rolling_1_Yr_Lock;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Top Tier Accounts with Legal Agreements']")
	public WebElement Top_Tier_Accounts_with_Legal_Agreements;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Recent Legal Agreements']")
	public WebElement Recent_Legal_Agreements;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements Filtered by Name']")
	public WebElement Legal_Agreements_Filtered_by_Name;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal Agreements Terms and Conditions']")
	public WebElement Legal_Agreements_Terms_and_Conditions;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Legal - Contracts with Subscriptions']")
	public WebElement Legal___Contracts_with_Subscriptions;
			
}
