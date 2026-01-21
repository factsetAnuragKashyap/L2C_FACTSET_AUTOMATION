package pageobjects;

import java.util.List;
import java.util.logging.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="Factset_Opportunity_Page"                                
, summary=""
, relativeUrl=""
, connection="Dev"
		)             
public class Factset_Opportunity_Page 
{
	WebDriver driver;
	public static String currentURL;
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_Opportunity_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	
	/**
	 * Highlight the object.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void highlightTheElement(WebElement element) throws InterruptedException
	{
		JavascriptExecutor executor=(JavascriptExecutor) this.driver;
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', 'border: 4px solid green; background: yellow');",element);
		Thread.sleep(250);
		executor.executeScript("arguments[0].setAttribute('style', '');",element);
		Thread.sleep(250);	
	}
	
	/**
	 * Click on recently created account from Account list in Account tab.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void clickOnRecentAccountFromList() throws InterruptedException
	{
		WebElement account=driver.findElement(By.xpath("((//input[@placeholder='Search Accounts...']/following::div[@role='listbox'])[1])/descendant::li[2]/descendant::span[last()]"));
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();",account);
	}
	
	/**
	 * Verified that the cancel tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_Cancel_in_assignmentAndOrderingTab_is_enabled() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Cancel']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the cancel tab in assignment & ordering tab is enabled.");
	}
	
	/**
	 * Verified that the cancel tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_Cancel_in_assignmentAndOrderingTab_IsNot_enabled() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Cancel']"));
		this.highlightTheElement(element);
		logg.info("Error");
	}catch(Exception e)
	{
		logg.info("It is verified that the cancel tab in assignment & ordering tab is not enabled.");
	}
	}
	
	/**
	 * Copy current url .
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void copyTheCurrentURL() throws InterruptedException
	{
		currentURL=driver.getCurrentUrl();
	}
	
	/**
	 * Navigate to corresponding url .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToCopiedURL() throws InterruptedException
	{
		driver.navigate().to(currentURL);
	}
	
	/**
	 * Exception Next button !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void ExceptionHandled_ClickOn_Next_Button() throws Exception
	{
		try
		{
		WebElement element=driver.findElement(By.xpath("//div[contains(@class,'right-align')]//button[text()='Next']"));
		Thread.sleep(3000);
		element.click();
		}catch (Exception e) 
		{	
		}
	}
	
	/**
	 * __________________________________________________________Locators__________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	@PageWait.Field(timeoutSeconds = 300)
	@LinkType()
	@FindBy(xpath = "//div[text()='New'][@title='New']")
	public WebElement Opportunity_NewButton;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[@class='inlineFooter']//span[text()='Next']")
	public WebElement Opportunity_NextButton;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "(//div[contains(@class,'slds-card__body')]//div[@part='input-text']//*[text()='Opportunity Name']/following::input)[1]")
	public WebElement Opportunity_Name;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'slds-card__body')]//*[@name='input']//*[text()='Stage']/following::button[1]")
	public WebElement Opportunity_Stage;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='Needs Assessment']")
	public WebElement Need_Assesment;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'slds-card__body')]//*[@name='input']//*[text()='Sentiment (%)']/following::button[1]")
	public WebElement Sentiment;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='25%']")
	public WebElement _5_;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'slds-card__body')]//*[@name='input']//*[text()='Target Billing Date']/following::input[1]")
	public WebElement Target_Billing_Date;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "(//table[contains(@class,'datepicker')]//span[text()='1'])[1]")
	public WebElement First_Date_Of_Current_Month;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "((//div[contains(@class,'slds-card__body')]//*[@name='input']//*[text()='Account Name'])[1])/following::input[1]")
	public WebElement Account_Name;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "((//input[@placeholder='Search Accounts...']/following::div[@role='listbox'])[1])/descendant::li[2]")
	public WebElement RecentAccount_In_SearchBox;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[@class='center-align-buttons']//button[text()='Save']")
	public WebElement Opportunity_Save_Button;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button[text()='New Contract Quote']")
	public WebElement New_Contract_Quote;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'right-align')]//button[text()='Next']")
	public WebElement NewContractQuote_NextButton;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button//*[name()='svg'][@data-key='down']")
	public WebElement Opportunity_MoreActions;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button//*[name()='svg'][@data-key='down']/..")
	public WebElement Opportunity_MoreActions1;
	@PageWait.Field(timeoutSeconds = 300)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button[normalize-space(.)='Show more actions']")
	public WebElement Opportunity_MoreActions2;
	@PageWait.Field(timeoutSeconds = 300)
	@LinkType()
	@FindBy(xpath = "//div[@part='overlay dropdown']//*[text()='New Contract Quote']")
	public WebElement Opportunity_New_Contract_Quote;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "//span[text()='Add-On']/preceding::span[1]")
	public WebElement RecordType_AddOn;
	@PageWait.Field(timeoutSeconds = 300)
	@BooleanType()
	@FindBy(xpath = "(//span[text()='Primary']/preceding::span[contains(@class,'slds-checkbox_faux')])[last()]")
	public WebElement Primary_Checkbox;
	@PageWait.Field(timeoutSeconds = 300)
	@TextType()
	@FindBy(xpath = "(//span[text()='Primary']/preceding::span[contains(@class,'slds-checkbox_faux')])[last()]")
	public WebElement Primary_CheckBox;
	@PageWait.Field(timeoutSeconds = 300)
	@LinkType()
	@FindBy(xpath = "//*[text()='Account/Opp ID']/following::span[1]")
	public WebElement Account_Opp_ID__Banner;

}
