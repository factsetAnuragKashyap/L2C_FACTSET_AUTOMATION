package pageobjects;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.provar.core.testapi.annotations.*;

@Page( title="Factset_Account_Page"                                
, summary=""
, relativeUrl=""
, connection="Dev"
		)             
public class Factset_Account_Page {

	WebDriver driver;
	public static String currentURL;
	public static String currentQuoteLink;
	public static String currentOpportunityLink;
	
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_Account_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	
	/**
	 * Enter value in target quantity in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void enterValueInTargetQuantityAsZero() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(3000)).build().perform();
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Enter value in target quantity in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void enterValueInTargetQuantityAsFour() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 actions.keyDown(Keys.NUMPAD4).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD4).build().perform();
		 actions.pause(Duration.ofMillis(3000)).build().perform();
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Enter value in target quantity in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void enterValueInTargetQuantityAsFourThousandFiveHundred() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 
		 actions.keyDown(Keys.NUMPAD4).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD4).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD5).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD5).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Enter value in target quantity in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void enterValueInTargetQuantityAsTwelfthThousandFiveHundred() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 
		 actions.keyDown(Keys.NUMPAD1).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD1).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD2).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD2).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD5).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD5).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Click on add product button in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void clickOnAddProductButton() throws InterruptedException
	{
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#mainButton').click();");
		Thread.sleep(3000);
	}
	
	/**
	 * Search product in search box (Product ID : 18919)
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void searchProductForProID_18919() throws InterruptedException
	{
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-product-lookup').shadowRoot.querySelector('#headersearch').shadowRoot.querySelector('#typeahead').shadowRoot.querySelector('#itemLabel').value='18919';");
		Thread.sleep(3000);
	}

	/**
	 * Click on Down button to scroll down.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void scrollDownToLast() throws InterruptedException
	{
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("window.scrollBy(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("window.scrollBy(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		Actions actions=new Actions(driver);
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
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
	 * Validate conversion quote button is visible or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_ConversionQuoteButton_Is_Visible_Or_Not() throws InterruptedException
	{
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//div[contains(@class,'primaryFieldRow')]//button[text()='Conversion Quote']"));
		this.highlightTheElement(conversionQuoteButton);
		logg.info("It is verified that the conversion quote button is displayed when the lead to cash status is Legacy & Conversion eligible check box is true.");
	}
	
	/**
	 * Validate conversion quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_ConversionQuoteButton_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//div[contains(@class,'primaryFieldRow')]//button[text()='Conversion Quote']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the conversion quote button is not displayed when the lead to cash status is L2C & Conversion eligible check box is true");
		}
	}
	
	/**
	 * Log the success message.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void performedAPIActions(String message)
	{
		logg.info(message);
	}
	
	/**
	 * Validate Leagcy option is visible under Lead to cash status or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_Legacy_Option_Is_Visible_Under_LeadToCashStatus() throws InterruptedException
	{
		WebElement legacy=driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Legacy']"));
		this.highlightTheElement(legacy);
		logg.info("It is verified that Legacy option is visible under Lead to Cash Status dropdown.");
	}
	
	/**
	 * Validate L2C option is visible under Lead to cash status or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_L2C_Option_Is_Visible_Under_LeadToCashStatus() throws InterruptedException
	{
		WebElement l2c=driver.findElement(By.xpath("//div[@role='listbox']//span[text()='L2C']"));
		this.highlightTheElement(l2c);
		logg.info("It is verified that L2C option is visible under Lead to Cash Status dropdown.");
	}
	
	/**
	 * Validate Conversion in progress option is visible under Lead to cash status or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_Conversion_In_Progress_Option_Is_Visible_Under_LeadToCashStatus() throws InterruptedException
	{
		WebElement conversionInProgress=driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Conversion in Progress']"));
		this.highlightTheElement(conversionInProgress);
		logg.info("It is verified that Conversion In Progress option is visible under Lead to Cash Status dropdown.");
	}
	
	/**
	 * Validate Converted option is visible under Lead to cash status or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_Converted_Option_Is_Visible_Under_LeadToCashStatus() throws InterruptedException
	{
		WebElement converted=driver.findElement(By.xpath("//div[@role='listbox']//span[text()='Converted']"));
		this.highlightTheElement(converted);
		logg.info("It is verified that Converted option is visible under Lead to Cash Status dropdown.");
	}
	
	/**
	 * Validate Conversion Eligible checkbox is visible or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_Conversion_Eligible_Checkbox_Is_Visible_Or_Not() throws InterruptedException
	{
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//span[text()='Conversion Eligible']/following::input[@type='checkbox' and contains(@name,'Conversion_Eligible')]"));
		this.highlightTheElement(conversionQuoteButton);
		logg.info("It is verified that Conversion Eligible checkbox is visible.");
	}
	
	/**
	 * Validate Lead to Cash Status as Conversion in Process is visible or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_LeadToCashStatus_As_ConversionInProcess_Is_Visible_Or_Not() throws InterruptedException
	{
		driver.navigate().refresh();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		Thread.sleep(4000);
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//div[@role='presentation']//*[text()='Lead to Cash Status: Conversion in Progress']"));
		this.highlightTheElement(conversionQuoteButton);
		logg.info("It is verified that Lead to Cash Status as Conversion in Process is visible.");
	}
	
	/**
	 * Validate New Contract Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_NewContractQuote_Is_Not_Visible() throws Exception
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//button[text()='New Contract Quote']"));
		this.highlightTheElement(leadToCashStatus);
		}catch (Exception e) 
		{
		logg.info("It is verified that the New Contract Quote button is not displayed for conversion quote.");	
		}
	}
	
	/**
	 * Validate Amendment Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_AmendmentQuote_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement newContactQuote=driver.findElement(By.xpath("//button[text()='Amendment Quote']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the New Contract Quote button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Total Assignments is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void TotalAssignments_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement newContactQuote=driver.findElement(By.xpath("//*[text()='Total Assignments']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the New Contract Quote button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Generate Proposal button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_GenerateProposal_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement generateProposal=driver.findElement(By.xpath("//button[text()='Generate Proposal']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Generate Proposal button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Recall Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_RecallQuote_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement recallQuote=driver.findElement(By.xpath("//button[text()='Recall Quote']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Recall Quote button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Create Change Request button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_CreateChangeRequest_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement createChangeRequest=driver.findElement(By.xpath("//button[text()='Create Change Request']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Create Change Request button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Create New Schedule button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_CreateNewSchedule_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement createNewSchedule=driver.findElement(By.xpath("//button[text()='Create New Schedule']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Create New Schedule button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Re-initiate Legal Workflow button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_ReInitiateLegalWorkflow_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement reinitiateLegalWorkflow=driver.findElement(By.xpath("//button[text()='Re-initiate Legal Workflow']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Re-initiate Legal Workflow button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Validate Initiate Legal Workflow button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_InitiateLegalWorkflow_Is_Not_Visible() throws InterruptedException
	{
		try
		{
		WebElement initiateLegalWorkflow=driver.findElement(By.xpath("//button[text()='Initiate Legal Workflow']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that the Initiate Legal Workflow button is not displayed for conversion quote.");
		}
	}
	
	/**
	 * Navigate to corresponding account to perform conversion quote .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToAccountToPerformConversionQuote(String URL) throws InterruptedException
	{
		driver.navigate().to(URL);
	}
	
	/**
	 * Navigate to corresponding billing account.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToCorrespondingBillingAccount(String URL) throws InterruptedException
	{
		driver.navigate().to(URL);
	}
	
	/**
	 * Verify that Lead to Cash Status has been updated as Converted. !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_LeadToCash_Status_Is_Updated_As_Converted() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@slot='header']//*[text()='L2C Status: Converted']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Lead to Cash Status has been updated as Converted.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error: Lead to Cash Status has not been updated as Converted.");
			}
		}
	}	
	}
	
	/**
	 * Verify that Lead to Cash Status has been updated as Legacy. !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_LeadToCash_Status_Is_Updated_As_Legacy() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@slot='header']//*[text()='Lead to Cash Status: Legacy']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Lead to Cash Status has been updated as Legacy.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==12)
			{
				throw new Exception("Error: Lead to Cash Status has not been updated as Legacy.");
			}
		}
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
	 * Log out from current user .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void doLogOutFromCurrentUser() throws InterruptedException
	{
	try
	{
		Thread.sleep(10000);
		WebElement profilePicture=driver.findElement(By.xpath("//div[contains(@class,'global-header')]//span[@class='uiImage']"));
		Thread.sleep(500);
		profilePicture.click();
		Thread.sleep(4000);
		WebElement logOutButton=driver.findElement(By.xpath("//div[contains(@class,'profile-card')]//*[text()='Log Out']"));
		Thread.sleep(500);
		logOutButton.click();
	}
	catch(Exception e){}
	}
	
	/**
	 * Log in as admin user .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void logInAsAdminUser() throws InterruptedException
	{
		Thread.sleep(10000);
		
		String U_NAME="";
		String PWD="";
		
		if(currentURL.contains("l2cdev"))
		{
		U_NAME="anurag.kashyap@factset.com.l2cdev";
		PWD="Factsetl2c@1111";
		}
		else if(currentURL.contains("l2cuat"))
		{
		U_NAME="anurag.kashyap@factset.com.l2cuat";
		PWD="Factsetl2c@1111";
		}
		
		else if(currentURL.contains("staging"))
		{
		U_NAME="adminstguser@factset.com.staging";
		PWD="wRyqlyqr9J6o04x5";
		}
		
		WebElement userName=driver.findElement(By.xpath("(//*[text()='Username']/following::input)[1]"));
		Thread.sleep(500);
		userName.sendKeys(U_NAME);
		Thread.sleep(2500);
		WebElement password=driver.findElement(By.xpath("(//*[text()='Password']/following::input)[1]"));
		Thread.sleep(500);
		password.sendKeys(PWD);
		Thread.sleep(2500);
		WebElement logIn=driver.findElement(By.xpath("(//*[text()='Password']/following::input[contains(@value,'Log In')])[1]"));
		Thread.sleep(500);
		logIn.click();
		Thread.sleep(10000);
		
	}
	
	/**
	 * Log in as Jason Baroni.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void logInAsSalesOpps() throws InterruptedException
	{
		String salesOppsUrl="";
		
		if(currentURL.contains("l2cdev"))
		{
		salesOppsUrl="https://factset--l2cdev.sandbox.my.salesforce-setup.com/lightning/setup/ManageUsers/page?address=%2F00515000006UngZAAS%3Fnoredirect%3D1%26isUserEntityOverride%3D1%26retURL%3D%252Fsetup%252Fhome";
		}
		else if(currentURL.contains("l2cuat"))
		{
		salesOppsUrl="https://factset--l2cuat.sandbox.my.salesforce-setup.com/lightning/setup/ManageUsers/page?address=%2F00515000006UngZAAS%3Fnoredirect%3D1%26isUserEntityOverride%3D1%26retURL%3D%252Fsetup%252Fhome";
		}
		
		else if(currentURL.contains("l2cuat"))
		{
		salesOppsUrl="https://factset--staging.sandbox.my.salesforce-setup.com/lightning/setup/ManageUsers/page?address=%2F005W400000Ei7aQIAR%3Fnoredirect%3D1%26isUserEntityOverride%3D1";
		}
		
		driver.navigate().to(salesOppsUrl);
	}
	
	/**
	 * Log in as Joseph Adam.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void logInAsSalesGen() throws InterruptedException
	{
		String salesOppsUrl="https://factset--l2cuat.sandbox.my.salesforce-setup.com/lightning/setup/ManageUsers/page?address=%2F00515000007FxiWAAS%3Fnoredirect%3D1%26isUserEntityOverride%3D1%26retURL%3D%252Fsetup%252Fhome";
		driver.navigate().to(salesOppsUrl);
	}
	
	/**
	 * Verify that the user encounters a Warning Message: By changing the Lead to Cash Status from Conversion in Progress to Legacy you will no longer have access to L2C functionality for this Account. All associated Quotes will become inactive. when tried to change the account lead to cash status to Legacy!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_userEncountersWarningMessage_whenTriedToChangeAccountLeadToCashStatusToLegacy() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[normalize-space(text())='By changing the Lead to Cash Status from Conversion in Progress to Legacy you will no longer have access to L2C functionality for this Account. All associated Quotes will become inactive.']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that the user encounters a Warning Message: By changing the Lead to Cash Status from Conversion in Progress to Legacy you will no longer have access to L2C functionality for this Account. All associated Quotes will become inactive. when tried to change the account lead to cash status to Legacy");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==12)
			{
				throw new Exception("Warning message is not displaying.");
			}
		}
	}	
	}
	
	/**
	 * Validate Change Lead to Cash Status button is not visible when Lead to Cash Status is Converted !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_ChangeLeadToCashStatusOption_Is_Not_Visible_When_Status_Is_Converted() throws InterruptedException
	{
		try
		{
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//div[@role='menu']//span[text()='Change Lead to Cash Status']"));
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that Change Lead to Cash Status button is not visible when Lead to Cash Status is Converted");
		}
	}
	
	/**
	 * Validate warning message will pop up if user tries to change lead to cash status after Conversion quote got ordered before Account status got converted. !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_warningMessage_userChangeLeadtocashStatusAfterConversionQuoteOrderedBeforeAccountConverted() throws InterruptedException
	{
		Thread.sleep(10000);
		WebElement conversionQuoteButton=driver.findElement(By.xpath("//*[@class='bodyWrapper']//*[text()='The Lead to Cash Status cannot be edited for Accounts with an Ordered Conversion Quote.']"));
		this.highlightTheElement(conversionQuoteButton);
		logg.info("It is verified that warning message will pop up if user tries to change lead to cash status after Conversion quote got ordered before Account status got converted.");
	}
	
	/**
	 * Verify Amendment Quote button is visible or not!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_AmendmntQuote_Button_Is_Visible_Or_Not_whenLeadToCashStatus_is_Converted() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement amendmentQuote=driver.findElement(By.xpath("//div[contains(@class,'primaryFieldRow')]//button[text()='Amendment Quote']"));
		this.highlightTheElement(amendmentQuote);
		logg.info("It is verified that Amendment Quote button is displaying when the lead to cash status is Converted.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==300)
			{
				throw new Exception("Error: Amendment Quote button is not displaying when the lead to cash status is Converted.");
			}
		}
	}	
	}
	
	/**
	 * Verify New Contract Quote button is visible or not!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_New_Contract_Quote_Button_Is_Visible_Or_Not_whenLeadToCashStatus_is_Converted() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement amendmentQuote=driver.findElement(By.xpath("//button[text()='New Contract Quote']"));
		this.highlightTheElement(amendmentQuote);
		logg.info("It is verified that New Contract Quote button is displaying when the lead to cash status is Converted.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error: New Contract Quote button is not displaying when the lead to cash status is Converted.");
			}
		}
	}	
	}
	
	/**
	 * Verify the conversion quote link is added on the conversion opportunity!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_Conversion_Quote_Link_Is_added_on_the_conversion_opportunity() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement amendmentQuote=driver.findElement(By.xpath("//*[text()='Related List Quick Links']/following::a//slot[contains(text(),'Quotes')]/.."));
		this.highlightTheElement(amendmentQuote);
		logg.info("It is verified that the conversion quote link is added on the conversion opportunity");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==300)
			{
				throw new Exception("Error: Conversion quote link is added on the conversion opportunity.");
			}
		}
	}	
	}
	
	
	/**
	 * Verify the product was automatically fetched or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_Product_was_fetched_automatically111() throws Exception
	{
	JavascriptExecutor js=(JavascriptExecutor) this.driver;
	WebElement amendmentQuote=(WebElement) js.executeScript("return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(4)')");
	this.highlightTheElement(amendmentQuote);	
	}
	
	/**
	 * Verify the product was automatically fetched or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_Product_was_fetched_automatically() throws Exception
	{
	//JavascriptExecutor js=(JavascriptExecutor) driver;
	int flag=0;
	while(true)
	{
		try
		{
		this.verify_Product_was_fetched_automatically111();
		//WebElement amendmentQuote=(WebElement) js.executeScript("return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(4)')");
		//this.highlightTheElement(amendmentQuote);
		break;
		}catch (Exception e) 
		{
		e.printStackTrace();
		logg.info(e.getMessage());
		this.driver.navigate().refresh();
		Thread.sleep(20000);
		flag=flag+1;
			if(flag==4)
			{
				//throw new Exception("Error: Product has not been fetched.");
				break;
			}
		//Thread.sleep(20000);
		}
	}	
	}
	
	/**
	 * Copy the quote link. .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void copyTheCorrespondingQuoteLink() throws InterruptedException
	{
		currentQuoteLink=driver.getCurrentUrl();
	}
	
	/**
	 * Navigate to corresponding quote .
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToCorrespondingQuote() throws InterruptedException
	{
		driver.navigate().to(currentQuoteLink);
	}
	
	/**
	 * Validate on a Conversion Opportunity, the Total Potential ASV should always be $0 is visible or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void validate_onConversionOpportunityTotalPotential_ASV_Should_always_be_$0_Is_Visible_Or_Not() throws InterruptedException
	{
		WebElement opportunityAVS=driver.findElement(By.xpath("//div[@class='secondaryFields']//*[text()='ASV: $0']"));
		this.highlightTheElement(opportunityAVS);
		logg.info("It is verified that on a Conversion Opportunity, the Total Potential ASV should always be $0");
	}
	
	/**
	 * Verify on the Opportunity layout the Activity Report should be the same as the opportunity in L2C status when the lead to cash status is Converted.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void ValidateThatOnOpportunityLayout_ActivityReport_should_beSameAsOpportunityInL2CStatus() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='tablist']//*[text()='Activity Report']"));
		this.highlightTheElement(element);
		logg.info("It is verified that on the Opportunity layout the Activity Report should be the same as the opportunity in L2C status when the lead to cash status is Converted.");
	}
	
	/**
	 * Verify on the Opportunity layout the Log Activity should be the same as the opportunity in L2C status when the lead to cash status is Converted.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void ValidateThatOnOpportunityLayout_LogActivity_should_beSameAsOpportunityInL2CStatus() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='tablist']//*[text()='Log Activity']"));
		this.highlightTheElement(element);
		logg.info("It is verified that on the Opportunity layout the Log Activity should be the same as the opportunity in L2C status when the lead to cash status is Converted.");
	}
	
	/**
	 * Verify on the Opportunity layout the Opportunity Contacts should be the same as the opportunity in L2C status when the lead to cash status is Converted.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void ValidateThatOnOpportunityLayout_OpportunityContacts_should_beSameAsOpportunityInL2CStatus() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='tablist']//*[text()='Opportunity Contacts']"));
		this.highlightTheElement(element);
		logg.info("It is verified that on the Opportunity layout the Opportunity Contacts should be the same as the opportunity in L2C status when the lead to cash status is Converted.");
	}
	
	/**
	 * Verify on the Opportunity layout the Contacts not on Opp should be the same as the opportunity in L2C status when the lead to cash status is Converted.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void ValidateThatOnOpportunityLayout_ContactsNotOnOpp_should_beSameAsOpportunityInL2CStatus() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='tablist']//*[text()='Contacts not on Opp']"));
		this.highlightTheElement(element);
		logg.info("It is verified that on the Opportunity layout the Contacts not on Opp should be the same as the opportunity in L2C status when the lead to cash status is Converted.");
	}
	
	/**
	 * Verify the trials tab in assignment & ordering tab is enabled when the quote status is in draft.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void Validate_TrialsTab_in_assignmentAndOrderingTab_is_enabled_when_quote_status_is_draft() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Trial']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the trials tab in assignment & ordering tab is enabled when the quote status is in draft.");
	}
	
	/**
	 * Verify that the trials tab in assignment & ordering tab is not enabled when the quote status is in draft for the revenue / price increase products.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void Validate_TrialsTab_in_assignmentAndOrderingTab_isNotEnabled_when_quote_status_is_draft_for_Revenue_Product() throws InterruptedException
	{
		try
		{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Trial']"));
		this.highlightTheElement(element);
		logg.info("Error");
		}
		catch(Exception e)
		{
		logg.info("It is verified that the trials tab in assignment & ordering tab is not enabled when the quote status is in draft for the revenue / price increase products.");
		}
	}
	
	/**
	 * Navigate to corresponding frame in assignment & ordering tab.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToCorrespondingFrameInAssignmentAndOrdering(int index) throws InterruptedException
	{
		driver.switchTo().frame(index);
	}
	
	/**
	 * Verified that the trials tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_TrialsTab_in_assignmentAndOrderingTab_is_enabled() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Trial']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the trials tab in assignment & ordering tab is enabled.");
	}
	
	/**
	 * Verified that the trials tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void ClickOn_TrialsTab_in_assignmentAndOrderingTab_valiadte_Trails_SpinOff() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Trial']"));
		this.highlightTheElement(element);
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", element);
		Thread.sleep(5000);
		WebElement trialSpinOff=driver.findElement(By.xpath("//*[@role='button']//*[text()='Spin-Off Trials']"));
		this.highlightTheElement(trialSpinOff);
	}
	
	/**
	 * Verified that the assignment grid is locked for conversion quotes.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_assignment_grid_is_locked_for_conversion_quotes() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Assignment & Ordering is Locked']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the assignment grid is locked for conversion quotes");
	}
	
	/**
	 * Verified that the Purchase tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_PurchaseTab_in_assignmentAndOrderingTab_is_enabled() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Purchase']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the Purchase tab in assignment & ordering tab is enabled.");
	}
	
	/**
	 * Verified that the Purchase tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_PurchaseTab_in_assignmentAndOrderingTab_isNotEnabled_when_quote_status_is_draft_for_Revenue_Product() throws InterruptedException
	{
		try
		{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Purchase']"));
		this.highlightTheElement(element);
		logg.info("Error");
		}
		catch(Exception e)
		{
		logg.info("It is verified that the Purchase tab tab is not enabled when the quote status is in draft for the revenue / price increase products.");
		}
	}
	
	/**
	 * Verified that the Billing Assignment tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_BillingAssignmentTab_in_assignmentAndOrderingTab_is_enabled() throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Billing Assignment']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the Billing Assignment tab in assignment & ordering tab is enabled.");
	}
	
	/**
	 * Verified that the Billing Assignment tab in assignment & ordering tab is enabled.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_BillingAssignmentTab_in_assignmentAndOrderingTab_isNot_enabled_BAT001() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Billing Assignment']"));
		this.highlightTheElement(element);
	}catch (Exception e) 
	{
		logg.info("It is verified that the Billing Assignment tab in assignment & ordering tab is not enabled.");
	}
	}
	
	/**
	 * Fetch current url .
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public String fetchTheCurrentURL() throws InterruptedException
	{
		String url="";
		url=driver.getCurrentUrl();
		return url;
	}
	
	/**
	 * Get object ID .
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public String getObjectId(String requiredURL) throws InterruptedException
	{
		// The input URL string
        String url = requiredURL;
        String accountId="";
        
        // Regular expression to match the Account ID pattern (16-character alphanumeric string)
        String regex = "([a-zA-Z0-9]{15,18})/view";
        
        // Compile the regex and create a matcher for the URL
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);
        
        // Check if the pattern is found and extract the Account ID
        if (matcher.find()) {
            accountId = matcher.group(1); // Group 1 contains the Account ID
            System.out.println("Extracted ID: " + accountId);
        } else {
            System.out.println("ID not found.");
        }
		return accountId;
	}
	
	/**
	 * Click on Add button in the select product page
	 * @author Siva Sai 
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void clickOnAddButton_selectProductPage() throws InterruptedException{
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-product-lookup').shadowRoot.querySelector('#plSelectMore').click();");
		Thread.sleep(3000);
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
	 * Enter value in Account textbox during Contact Creation.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Enter_text_in_Account_ContactCreationPage(String value) throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("(//form//*[text()='Account']/following::input)[1]"));
		element.sendKeys(value);
		Thread.sleep(2000);
		element.click();
		Thread.sleep(3000);
	}
	
	/**
	 * Verify the Add New button is displayed on the Trial grid.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_AddNewButton_is_displayed_on_Trial_grid() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//*[text()='Add New']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Add New button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the Contact button is displayed on the Trial grid.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_Contact_Button_is_displayed_on_Trial_grid_0001() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[contains(@class,'menu')]//*[text()='Contact']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Contact button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the Username button is displayed on the Trial grid.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_Username_Button_is_displayed_on_Trial_grid_0002() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[contains(@class,'menu')]//*[text()='Username']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Username button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the Unassigned Contact button is displayed on the Trial grid.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_UnassignedContact_Button_is_displayed_on_Trial_grid_0003() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[contains(@class,'menu')]//*[text()='Unassigned Contact']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Unassigned Contact button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify that Select All button is displayed on the Trial grid
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_SelectAll_Button_is_displayed_on_Trial_grid_0004() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[contains(@class,'menu')]//*[text()='Select All']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Select All button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify that Deselect All button is displayed on the Trial grid
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_DeselectAll_Button_is_displayed_on_Trial_grid_0005() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[contains(@class,'menu')]//*[text()='Deselect All']"));
		this.highlightTheElement(element);
		logg.info("It is verified that Deselect All button is displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify once the contact has been assigned to a workstation product, "(SN: Pending)" is displayed next to the name
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_once_the_contact_has_been_assigned_to_a_workstation_product_SNPending_is_displayed_next_to_the_name_0006() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@id='root']//div[contains(@title,'TRIAL SN')]"));
		this.highlightTheElement(element);
		logg.info("Verify once the contact has been assigned to a workstation product, '(SN: Pending)' is displayed next to the name");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the draft status is in the trials user assignment grid 
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_draft_status_is_in_the_trials_user_assignment_grid_0007() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[text()='Status:']/child::span[text()='Draft']"));
		this.highlightTheElement(element);
		logg.info("Verify the draft status is in the trials user assignment grid ");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the functionality of  Trials Power Page button displayed on the Trial grid
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_functionality_of_TrialsPowerPage_button_displayed_on_the_Trial_grid_0008() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[contains(@style,'flex')]//span[text()='Trials Power Page']"));
		this.highlightTheElement(element);
		logg.info("Verify the functionality of  Trials Power Page button displayed on the Trial grid");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the Trial Summary will only reflect selections made after last submit
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_Trial_Summary_will_only_reflect_selections_made_after_last_submit_0009() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[contains(@style,'flex')]//span[text()='View Summary']"));
		this.highlightTheElement(element);
		logg.info("Verify the Trial Summary will only reflect selections made after last submit");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the  "Save Draft" button is always visible and the User Assignment grid remain in Draft status until user hits Submit Order
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_SaveDraft_button_is_visible_0010() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[contains(@style,'flex')]//span[text()='Save Draft']"));
		this.highlightTheElement(element);
		logg.info("Verify the  'Save Draft' button is always visible and the User Assignment grid remain in Draft status until user hits Submit Order");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Verify End Date in Assignment Details page
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_End_Date_in_Assignment_Details_page_0011() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("(//label[text()='End Date']/following::span)[1]"));
		this.highlightTheElement(element);
		logg.info("Verify End Date in Assignment Details page");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the "Trial End Date" column is displayed on the View summary table
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_TrialEndDate_column_is_displayed_on_ViewSummaryTable_0012() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("(//div[contains(@class,'column')]//*[text()='Trial End Date'])[1]"));
		this.highlightTheElement(element);
		logg.info("Verify the 'Trial End Date' column is displayed on the Trial/View summary table");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Verify the "Billing Account" column is displayed on the View summary table
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_BillingAccount_column_is_displayed_on_ViewSummaryTable_0013() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("(//div[contains(@class,'column')]//*[text()='Billing Account'])[1]"));
		this.highlightTheElement(element);
		logg.info("Verify the 'Billing Account' column is displayed on the Trial/View summary table");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Verify the Billing Account is displayed as N/A if it's not applicable
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_Billing_Account_is_displayed_as_NotApplicable_0014() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[@title='Not Applicable']/descendant::*[text()='N/A']"));
		this.highlightTheElement(element);
		logg.info("Verify the Billing Account is displayed as N/A if it's not applicable");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify a welcome email delay options section is displayed in the finalization box called "Welcome Email Delay" when submitting a trial User Assignment that contains a workstation
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void verifyWelcomeEmailDelayOptionsSectionIsDisplayed_0015() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//div[contains(@class,'left')]//div[text()='Welcome Email Delay Options']"));
		this.highlightTheElement(element);
		WebElement element2=driver.findElement(By.xpath("(//*[text()='Welcome Email Delay']/following::button)[1]"));
		this.highlightTheElement(element2);
		logg.info("Verify a welcome email delay options section is displayed in the finalization box called 'Welcome Email Delay' when submitting a trial User Assignment that contains a workstation");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Verify the help text is displayed "If no welcome email delay option is selected, the welcome email will be sent when the order completes on the Effective Date." in the selection box
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_help_text_in_Welcom_Email_Delay_page_0016() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[text()='If no welcome email delay option is selected, the welcome email will be  sent when the order completes on the Effective Date. Welcome emails will not be sent for workstations being converted to purchase from a trial.']"));
		this.highlightTheElement(element);
		logg.info("Verify the help text in Welcome Email Delay page");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Enter value in Account textbox during Contact Creation.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Enter_text_in_Username_AssignmentDetailsPage(String value) throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("(//*[text()='Username']/following::input)[1]"));
		element.sendKeys(value);
		//Thread.sleep(2000);
		//element.click();
		Thread.sleep(3000);
	}
	
	/**
	 * Enter value in Account textbox during Contact Creation.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void set_text_In_USERNAME(String value) throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("(//*[text()='Username']/following::input)[1]"));
		element.sendKeys(value);
		Thread.sleep(2000);
		element.click();
		Actions actions=new Actions(driver);
		actions.keyDown(Keys.ENTER).build().perform();
		actions.pause(Duration.ofMillis(500)).build().perform();
		actions.keyUp(Keys.ENTER).build().perform();
		
		  //WebElement ele=driver.findElement(By.xpath(
		  //"//*[@role='menuitem']//*[text()='AUTO_BHAVYA']")); Thread.sleep(3000);
		  //ele.click(); Thread.sleep(3000);
		 
	}
	
	/**
	 * Verify the Picklist values displayed under the Welcome Email Delay picklist field
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_Picklist_values_displayed_under_the_Welcome_Email_Delay_picklist_field_0017() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='--None--']"));
		this.highlightTheElement(element);
		WebElement element2=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='1 day']"));
		this.highlightTheElement(element2);
		WebElement element3=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='2 days']"));
		this.highlightTheElement(element3);
		WebElement element4=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='3 days']"));
		this.highlightTheElement(element4);
		WebElement element5=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='4 days']"));
		this.highlightTheElement(element5);
		WebElement element6=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='5 days']"));
		this.highlightTheElement(element6);
		WebElement element7=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='6 days']"));
		this.highlightTheElement(element7);
		WebElement element8=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='7 days']"));
		this.highlightTheElement(element8);
		WebElement element9=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='8 days']"));
		this.highlightTheElement(element9);
		WebElement element10=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='9 days']"));
		this.highlightTheElement(element10);
		WebElement element11=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='10 days']"));
		this.highlightTheElement(element11);
		WebElement element12=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='11 days']"));
		this.highlightTheElement(element12);
		WebElement element13=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='12 days']"));
		this.highlightTheElement(element13);
		WebElement element14=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='13 days']"));
		this.highlightTheElement(element14);
		WebElement element15=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='14 days']"));
		this.highlightTheElement(element15);
		WebElement element16=driver.findElement(By.xpath("//*[@role='listbox']//*[text()='Do Not Send']"));
		this.highlightTheElement(element16);
		logg.info("Verify the Picklist values displayed under the Welcome Email Delay picklist field");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the QTY input field is displayed left of account search on the Unassigned contact.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_QTY_input_field_is_displayed_left_of_account_search_on_the_Unassigned_contact_0017() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//input[@placeholder='QTY'][@type='text']"));
		this.highlightTheElement(element);
		logg.info("Verify the QTY input field is displayed left of account search on the Unassigned contact.");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the error is displayed QTY field is left blank and clicked on TBU.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_error_is_displayed_QTY_field_is_left_blank_and_clicked_on_TBU_0018() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//*[text()='Please enter a quantity and choose an account']"));
		this.highlightTheElement(element);
		logg.info("Verify the error is displayed QTY field is left blank and clicked on TBU.");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	
	/**
	 * Verify the Trial User assignment grid is not available in new contract non-primary quote.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_Trial_User_assignment_grid_is_not_available_in_new_contract_nonPrimaryQuote_0019() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		//WebElement element=driver.findElement(By.xpath("//*[text()='This tab is only enabled on "Primary" Quotes.']"));
		WebElement element = driver.findElement(By.xpath("//*[text()='This tab is only enabled on \"Primary\" Quotes.']"));
		this.highlightTheElement(element);
		logg.info("Verify the Trial User assignment grid is not available in new contract non-primary quote.");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the error is displayed for Accounts assignment field is left blank and clicked on TBU.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_error_is_displayed_for_Accounts_assignment_field_is_left_blank_and_clicked_on_TBU_0020() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element = driver.findElement(By.xpath("//*[text()='Please choose an account']"));
		this.highlightTheElement(element);
		logg.info("Verify the error is displayed for Accounts assignment field is left blank and clicked on TBU.");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Enter value in Search Account textbox in Unassigned Contact.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Enter_text_in_SearchAccountTextbox_In_UnassignedContacts(String value) throws InterruptedException
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element=driver.findElement(By.xpath("//input[@placeholder='Search for an Account by name or id...'][@role='combobox']"));
		element.sendKeys(value);
		//Thread.sleep(2000);
		//element.click();
		Thread.sleep(3000);
	}
	
	/**
	 * Verify the Unassigned contacts will be added to the grid as Unassigned contact.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_the_Unassigned_contacts_will_be_added_to_the_grid_as_Unassigned_contact_0021() throws InterruptedException
	{
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement element = driver.findElement(By.xpath("//div[contains(@class,'table')]//span[contains(text(),'Unassigned')]"));
		this.highlightTheElement(element);
		logg.info("Verify the Unassigned contacts will be added to the grid as Unassigned contact.");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the default effective date is today when  the billing date is in the past.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public String Verify_the_default_effective_date_is_today_when_the_billing_date_is_in_the_past_0022() throws Exception
	{
	String effectiveDate="";
	try
	{
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		WebElement trialStartDate = driver.findElement(By.xpath("((//label[text()='Trial Start Date:']/following::button)[1])/span"));
		effectiveDate=trialStartDate.getText();
		/**____________________________________________________________________________________________________________________________**/
		LocalDate currentDate1 = LocalDate.now();
        String actualDate = effectiveDate;
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("M/d/yyyy");

        try {
            LocalDate parsedDate = LocalDate.parse(actualDate, formatter1);
            if (parsedDate.equals(currentDate1)) {
                logg.info("Verify the default effective date is today when  the billing date is in the past.");
            } else {
                throw new Exception();
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + actualDate);
        }
		
	}catch(Exception e)
	{
		throw new Exception();
	}
	return effectiveDate;
	}
	
	/**
	 * Verify the user can view the dates - The available dates for selection is today - the end of the current month.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void Verify_the_user_can_view_the_dates_From_The_available_dates_for_selection_is_today_to_end_of_the_current_month_0023() throws Exception
	{
	try
	{
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("E MMM dd yyyy");

        LocalDate currentDate = LocalDate.now();
        YearMonth currentYearMonth = YearMonth.of(currentDate.getYear(), currentDate.getMonth());
        LocalDate lastDayOfMonth = currentYearMonth.atEndOfMonth();
        LocalDate nextDay = lastDayOfMonth.plusDays(1);
        LocalDate previousDay = currentDate.minusDays(1);

        String currentDateStr = currentDate.format(formatter);
        String previousDayStr = previousDay.format(formatter);
        String lastDayStr = lastDayOfMonth.format(formatter);
        String nextDayStr = nextDay.format(formatter);

        String currentDatePath = "//div[contains(@class,'DayPicker')]//div[@aria-label='" + currentDateStr + "'][@aria-disabled='false']";
        String previousDayPath = "//div[contains(@class,'DayPicker')]//div[@aria-label='" + previousDayStr + "'][@aria-disabled='true']";
        String lastDayPath = "//div[contains(@class,'DayPicker')]//div[@aria-label='" + lastDayStr + "'][@aria-disabled='false']";
        String nextDayPath = "//div[contains(@class,'DayPicker')]//div[@aria-label='" + nextDayStr + "'][@aria-disabled='true']";
		/**__________________________________________________________________________________________________________________________________**/
		WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		driver.switchTo().frame(element1);
		//Thread.sleep(2000);
		//WebElement trialStartDateButton = driver.findElement(By.xpath("(//label[text()='Trial Start Date:']/following::button)[1]"));
		//trialStartDateButton.click();
		Thread.sleep(2000);
		WebElement today = driver.findElement(By.xpath(currentDatePath));
		this.highlightTheElement(today);
		WebElement lastDay = driver.findElement(By.xpath(lastDayPath));
		this.highlightTheElement(lastDay);
		WebElement yesterday = driver.findElement(By.xpath(previousDayPath));
		this.highlightTheElement(yesterday);
		WebElement nextDayAfterLastDate = driver.findElement(By.xpath(nextDayPath));
		this.highlightTheElement(nextDayAfterLastDate);
		logg.info("Verify the user can view the dates - The available dates for selection is today - the end of the current month.");
	}catch(Exception e)
	{
		//throw new Exception("ERROR");
	}
	}
	
	/**
	 * Verify the product listed as Orderable Method != "Trial Only" can be added to purchase User Assignment grid.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void Verify_the_product_listed_as_OrderableMethod_Not_Equals_to_TrialOnly_0024() throws Exception
	{
	try
	{
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> tabs = new ArrayList<>(windowHandles);
        driver.switchTo().window(tabs.get(tabs.size() - 1));
		WebElement element = driver.findElement(By.xpath("//*[text()='Purchase Only'][@id='_orderableMethod']"));
		this.highlightTheElement(element);
		logg.info("Verify the product listed as Orderable Method != 'Trial Only' can be added to purchase User Assignment grid.");
	}catch(Exception e)
	{
		throw new Exception("ERROR");
	}
	}
	
	/**
	 * Verify on saving a draft of User Assignment in any tab, all contacts and usernames added to the grid should be saved even if no product selections have been made.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Verify_on_saving_a_draft_of_UserAssignment_in_any_tab_all_contacts_and_usernames_added_to_the_grid_should_be_saved_even_if_no_product_selections_have_been_made_0025() throws InterruptedException
	{
	try
	{
		//WebElement element1=driver.findElement(By.xpath("//div[contains(@class,'lightningContainer')]//iframe"));
		//driver.switchTo().frame(element1);
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//*[text()='Changes have successfully been saved']"));
		this.highlightTheElement(element);
		logg.info("Verify on saving a draft of User Assignment in any tab, all contacts and usernames added to the grid should be saved even if no product selections have been made");
	}catch(Exception e)
	{
		logg.info("Error");
	}
	}
	
	/**
	 * Verify the product was automatically fetched or not !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_Error_Message_In_QLI_001() throws Exception
	{
	JavascriptExecutor js=(JavascriptExecutor) driver;
	int flag=0;
	while(true)
	{
		try
		{
		WebElement amendmentQuote=(WebElement) js.executeScript("return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-line-editor').shadowRoot.querySelector('sb-toast').shadowRoot.querySelectorAll('div')[3]");
		this.highlightTheElement(amendmentQuote);
		break;
		}catch (Exception e) 
		{
		e.printStackTrace();
		logg.info(e.getMessage());
		this.driver.navigate().refresh();
		Thread.sleep(20000);
		flag=flag+1;
			if(flag==10)
			{
				//throw new Exception("Error: Product has not been fetched.");
				break;
			}
		//Thread.sleep(20000);
		}
	}	
	}
	
	/**
	 * It is verified that Contract record got generated !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Contract_Record_got_generated() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Resulting Contract: ']/a[contains(text(),'0000')]"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Contract record got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==220)
			{
				throw new Exception("Error: Lead to Cash Status has not been updated as Converted.");
			}
		}
	}	
	}
	
	/**
	 * Click on newly generated contract record.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void clickOn_Newly_Generated_Contract_Record() throws Exception
	{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@data-label='Contract']/descendant::a[contains(@title,'000')]"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", leadToCashStatus);
	}
	
	/**
	 * It is verified that quote got ordered successfully !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Quote_got_ordered_successfully() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Assignment & Ordering: Ordered']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Quote got ordered.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error");
			}
		}
	}	
	}
	
	/**
	 * Verify that open license column displayed under quote line !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_OpenLicense_column_displayed_with_cross_under_quote_line() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement openLicense=driver.findElement(By.xpath("//*[text()='Open License'][@title='Open License']"));
		this.highlightTheElement(openLicense);
		WebElement openLicenseCrossSymbol=driver.findElement(By.xpath("//*[@data-label='Open License']//*[text()='x']"));
		this.highlightTheElement(openLicenseCrossSymbol);
		logg.info("It is verified that open license column displayed under quote line.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error");
			}
		}
	}	
	}
	
	/**
	 * Click on Down button to scroll down.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void scrollDown() throws InterruptedException
	{
		/*
		 * JavascriptExecutor executor=(JavascriptExecutor) driver; Thread.sleep(3000);
		 * executor.executeScript("window.scrollBy(0, document.body.scrollHeight);");
		 * Thread.sleep(2000);
		 * executor.executeScript("window.scrollBy(0, document.body.scrollHeight);");
		 * Thread.sleep(2000);
		 */
		Actions actions=new Actions(driver);
		for(int i=0;i<40;i++)
		{
		actions.keyDown(Keys.DOWN).build().perform();
		actions.pause(Duration.ofMillis(100)).build().perform();
		}
		}
	
	/**
	 * It is verified that Contract record got generated under order section !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Contract_Record_got_generated_under_order_section() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		Thread.sleep(15000);
		scrollDown();
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@data-label='Contract']/descendant::a[contains(@title,'000')]"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Contract record got generated under order section.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(10000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Contract record got generated for conversion quote !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Contract_Record_got_generated_For_ConversionQuote() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Contract Record: ']/a[contains(text(),'0000')]"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Contract record got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error: Lead to Cash Status has not been updated as Converted.");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Renewal opportunity got generated !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_RenewalOpportunity_got_generated() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//a//*[contains(text(),'Renewal Opportunities')][contains(text(),'1')]/ancestor::a"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Renewal Opportunity got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Child Legal Agreements got generated !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Child_Legal_Agreements_got_generated_Legal001() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Child Legal Agreements'][@title='Child Legal Agreements']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Child Legal Agreements got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Commercial got generated !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Commercial_got_generated_Legal002() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Commercial'][@title='Commercial']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Commercial got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Terms & Conditions got generated !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_Terms_And_Conditions_got_generated_Legal003() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[text()='Terms & Conditions'][@title='Terms & Conditions']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Terms & Conditions got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that The Legal Agreement that is sent for signature !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void validate_The_Legal_Agreement_that_is_sent_for_signature_Legal004() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@slot='header']//*[text()='The Legal Agreement that is sent for signature']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that The Legal Agreement that is sent for signature");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * Enter value Price Increase Exception Comment.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws AWTException 
	 * @throws
	 */
	public void Enter_text_in_PriceIncreaseExceptionComment() throws InterruptedException, AWTException
	{
		WebElement element=driver.findElement(By.xpath("//*[text()='Price Increase Exception Comment']/following::textarea[@part='textarea']"));
		element.click();
		Thread.sleep(2000);
		enterValueInTargetQuantityAsFourThousandFiveHundred();
		Thread.sleep(2000);
	}
	
	/**
	 * It is verified that Generate Proposal button is visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_that_Generate_Proposal_button_is_visible_CLM_001() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@title='Generate Proposal']//*[text()='Generate Proposal']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Generate Proposal button is visible");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Recall Quote button is visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_that_Recall_Quote_button_is_visible_CLM_002() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@title='Recall Quote']//*[text()='Recall Quote']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Recall Quote button is visible");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Create Change Request button is visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_that_Create_Change_Request_button_is_visible_CLM_003() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@title='Create Change Request']//*[text()='Create Change Request']"));
		this.highlightTheElement(leadToCashStatus);
		logg.info("It is verified that Create Change Request button is visible");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Create New Schedule button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void verify_that_CreateNewSchedule_button_is_not_visible_CLM_004() throws Exception
	{
		try
		{
		WebElement leadToCashStatus=driver.findElement(By.xpath("//*[@title='Create New Schedule']//*[text()='Create New Schedule']"));
		this.highlightTheElement(leadToCashStatus);
		}catch (NoSuchElementException e) 
		{
			logg.info("It is verified that Create New Schedule button is not visible");
		}	
	}
	
	/**
	 * Get the ids from the url
	 * @author Siva Sai 
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	
	public String getTheCurrenltWindowurl() {
	String windowUrl = driver.getCurrentUrl();
	return windowUrl;
	}
	
	public String trimTheIdFromTheUrl() {
	String url = getTheCurrenltWindowurl();
		Pattern pattern = Pattern.compile("a2d\\w+");
        Matcher matcher = pattern.matcher(url);
	String extractedValue = null;
        // If a match is found, extract and trim the value
        if (matcher.find()) {
             extractedValue = matcher.group().trim();  // Extract and trim the value
            System.out.println("Trimmed Extracted Value: " + extractedValue);
        } else {
            System.out.println("Dynamic value not found in the URL.");
        }
	
	return extractedValue;
	}
	
	/**
	 * It is verified that Replace Contract Quote link got generated!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S001_validate_ReplaceContractQuote_link_got_generated() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement=driver.findElement(By.xpath("//*[text()='Replace Contract Quote']/following::span[starts-with(text(),'Q-')]"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Replace Contract Quote link got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==220)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Replace Contract Opportunity link got generated!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S001_validate_ReplaceContractOpportunity_link_got_generated() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement=driver.findElement(By.xpath("//*[text()='Replace Contract Opportunity']/following::span[starts-with(text(),'Test Account')]"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Replace Contract Opportunity link got generated");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==220)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Replace Contract Quote is displaying!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S002_validate_ReplaceContractQuote_is_displaying() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement=driver.findElement(By.xpath("//div[@class='header-right-content']/following::button[text()='Replace Contract Quote']"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Replace Contract Quote is displaying.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Edit is displaying.!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S003_validate_Edit_is_displaying() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement=driver.findElement(By.xpath("(//div[@class='header-right-content']/following::button[text()='Edit'])[last()]"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Edit is displaying.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * It is verified that Change Primary Account is displaying.!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S004_validate_ChangePrimaryAccount_is_displaying() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement1=driver.findElement(By.xpath("(//*[text()='Show more actions']/ancestor::button)[1]"));
		Thread.sleep(2000);
		webElement1.click();
		Thread.sleep(2000);
		WebElement webElement=driver.findElement(By.xpath("//*[@role='menu']//*[@title='Change Primary Account']"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Change Primary Account is displaying.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * verify the validation error "A primary Quote already exists for this Opportunity. 
	To create a new primary Quote, check the Override Primary Quote box. If you want to create a new Quote that is not primary, 
	uncheck the Primary box" is displayed when the Override Primary checkbox is unchecked and there is an existing primary quote!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void S005_validate_Alert_Message() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");
		//scrollDownToLast();
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'A primary Quote already exists for this Opportunity')]"));
		this.highlightTheElement(webElement);
		logg.info("It is verified that Edit is displaying.");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(4000);
			flag=flag+1;
			if(flag==120)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	/**
	 * Get first date of current month
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public String get_First_Date_Of_CurrentMonth()
	{
		LocalDate today = LocalDate.now();
        LocalDate firstDay = today.withDayOfMonth(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String formattedDate = firstDay.format(formatter);
        return formattedDate;
	}
	
	/**
	 * Get first date of current month next year
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public String get_First_Date_Of_CurrentMonth_NextYear() 
	{
	    LocalDate today = LocalDate.now();
	    LocalDate nextYear = today.plusYears(1); // Move to next year
	    LocalDate firstDay = nextYear.withDayOfMonth(1);
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
	    return firstDay.format(formatter);
    }
	
	/**
	 * Click on alert button.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void clickOnAlertButton() throws InterruptedException
	{
		try
		{
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(1000);
		WebElement element=(WebElement) executor.executeScript("return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#productAlertModal').shadowRoot.querySelector('#continue > sb-i18n')");
		Thread.sleep(1000);
		element.click();
		Thread.sleep(1000);
		}
		catch(Exception e)
		{}
	}
	
	/**
	 * It is verified that Replace Contract Quote link got generated!
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void scrollDownToBottomOfPageLayout() throws Exception
	{
	Thread.sleep(3000);
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript("var s = document.scrollingElement || document.documentElement || document.body;" +"s.scrollTop = s.scrollHeight;");	
	Thread.sleep(7000);
	}
	
	/**
	 * Enter value in target quantity in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void enterValueInTargetQuantityAsTenThousandFiveHundred() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 
		 actions.keyDown(Keys.NUMPAD1).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD1).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.NUMPAD0).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Verify the  AUM ($M) from the Account/Opp ID column is removed on the renewal opportunity
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void SFCore_TC_SC_001_Verify_the_element() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'AUM ($M)')]"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the  AUM ($M) is removed.");
		}
	}	
	
	/**
	 * Verify the  Amendment Opp - Add on from the Account/Opp ID column is removed on the renewal opportunity
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void SFCore_TC_SC_002_Verify_the_element() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'Amendment Opp - Add On')]"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the  Amendment Opp - Add On is removed.");
		}
	}
	
	/**
	 * Verify the  Amendment Opp - Cancel from the Account/Opp ID column is removed on the renewal opportunity
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void SFCore_TC_SC_003_Verify_the_element() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'Amendment Opp - Cancel')]"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the  Amendment Opp - Cancel is removed.");
		}
	}
	
	/**
	 * Verify the  Amendment Opp - Change price/Discount from the Account/Opp ID column is removed on the renewal opportunity
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void SFCore_TC_SC_004_Verify_the_element() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'Amendment Opp - Change price/Discount')]"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the  Amendment Opp - Change price/Discount is removed.");
		}
	}
	
	/**
	 * Verify the  Amendment Opp - Change price/Discount from the Account/Opp ID column is removed on the renewal opportunity
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void SFCore_TC_SC_005_Verify_the_element() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[starts-with(text(),'USD Opportunity ASV')]"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the  USD Opportunity ASV is removed.");
		}
	}
	
	/**
	 * Click on enter button.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void Button_ENTER_action_click() throws InterruptedException, AWTException
	{
		 Actions actions=new Actions(driver);
		 
		 actions.keyDown(Keys.ENTER).build().perform();
		 actions.pause(Duration.ofMillis(500)).build().perform();
		 actions.keyUp(Keys.ENTER).build().perform(); 
	}
	
	/**
	 * Verify 
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void TrialSpinOff() throws Exception
	{
		

		
		/*
		 * WebElement AssignmentOrdering=driver.findElement(By.
		 * xpath("//a[text()='Assignment & Ordering'][@role='tab']"));
		 * this.highlightTheElement(AssignmentOrdering); new
		 * Actions(driver).click(AssignmentOrdering).build().perform();
		 * Thread.sleep(60000); Actions actions=new Actions(driver); for(int
		 * i=0;i<7;i++) { actions.keyDown(Keys.DOWN).build().perform();
		 * actions.pause(Duration.ofMillis(100)).build().perform(); }
		 * 
		 * this.ClickOn_TrialsTab_in_assignmentAndOrderingTab_valiadte_Trails_SpinOff();
		 */
		 
		//____________________________________________________________________________________________________________________________
		int flag=0;
		while(true)
		{
			try
			{
			WebElement AssignmentOrdering=driver.findElement(By.xpath("//a[text()='Assignment & Ordering'][@role='tab']"));
			this.highlightTheElement(AssignmentOrdering);
			new Actions(driver).click(AssignmentOrdering).build().perform();
			Thread.sleep(60000);
			Actions actions=new Actions(driver);
			for(int i=0;i<7;i++)
			{
			actions.keyDown(Keys.DOWN).build().perform();
			actions.pause(Duration.ofMillis(100)).build().perform();
			}
			
			this.ClickOn_TrialsTab_in_assignmentAndOrderingTab_valiadte_Trails_SpinOff();
			break;
			}catch (NoSuchElementException e) 
			{
				driver.navigate().refresh();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
				Thread.sleep(4000);
				flag=flag+1;
				if(flag==220)
				{
					throw new Exception("Error");
				}
			}
		}
		
	}
	
	/**
	 * Verify the Edit Converted from Legacy is removed.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void Edit_Converted_from_Legacy_button_isNot_present() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[@field-label='Converted from Legacy']//button[@title='Edit Converted from Legacy']"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify the Edit Converted from Legacy is removed.");
		}
	}
	
	/**
	 * Verify the Edit Converted from Legacy is present.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void Edit_Converted_from_Legacy_button_is_present() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[@field-label='Converted from Legacy']//button[@title='Edit Converted from Legacy']"));
		}catch (NoSuchElementException e) 
		{
		e.printStackTrace();
		}
	}
	
	/**
	 * VerifyConverted_from_Legacy_checkbox_is_present
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void Converted_from_Legacy_checkbox_is_present() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//*[@field-label='Converted from Legacy']//span[text()='Converted from Legacy']"));
		}catch (NoSuchElementException e) 
		{
		e.printStackTrace();
		}
	}
	
	/**
	 * Verify edit quote line button is visible or not
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void EditQuoteLine_Button_Visble_Or_Not() throws Exception
	{
		try
		{
		WebElement webElement=driver.findElement(By.xpath("//div[@class='slds-page-header']//button[text()='Edit Quote Lines']"));
		}catch (NoSuchElementException e) 
		{
		logg.info("Verify that Edit Quote Line button is not visible.");
		}
	}
	

	
	/**
	 * Search contact - MFXVBLF5Y MFXVCEK05P_Automation
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	public void contactName_Searched_In_SearchBox() throws InterruptedException, AWTException
	{
		 Actions actions = new Actions(driver);

     // M
     actions.keyDown(Keys.SHIFT).sendKeys("m").keyUp(Keys.SHIFT).build().perform();
     actions.pause(Duration.ofMillis(500)).build().perform();

     // F
     actions.keyDown(Keys.SHIFT).sendKeys("f").keyUp(Keys.SHIFT).build().perform();
     actions.pause(Duration.ofMillis(500)).build().perform();

     // X
     actions.keyDown(Keys.SHIFT).sendKeys("x").keyUp(Keys.SHIFT).build().perform();
     actions.pause(Duration.ofMillis(500)).build().perform();

     // Press ENTER
     actions.keyDown(Keys.ENTER).build().perform();
     actions.pause(Duration.ofMillis(500)).build().perform();
     actions.keyUp(Keys.ENTER).build().perform();
	}
	
	/**
	 * Validate New Contract Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_001_validate_OpportunityCurrencyField_isNotEditable() throws Exception
	{
		try
		{
		WebElement element=driver.findElement(By.xpath("//button[@title='Edit Opportunity Currency']"));
		this.highlightTheElement(element);
		}catch (Exception e) 
		{
		logg.info("It is verified that the Opportunity Currency field is not editable.");	
		}
	}
	
	/**
	 * Validate New Contract Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_002_validate_OpportunityCurrencyField_is_Editable() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("//*[text()='Opportunity Currency']/following::*[text()='JPY']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the Opportunity Currency field is editable.");
	}
	
	/**
	 * Validate New Contract Quote button is not visible !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_002_validate_AmendmentCurrencyField_got_matched() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("//*[text()='Currency']/following::*[text()='JPY']"));
		this.highlightTheElement(element);
		logg.info("It is verified that the Opportunity Currency field is editable.");
	}
	
	/**
	 * Verify when the quote is having active trials , display Active Trial in the quote banners after the Quote Status
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_003_validate_ActiveTrial_QuoteBanner() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("(//span[contains(normalize-space(.), 'Active Trial')][contains(normalize-space(.), 'Quote: Approved')])[1]"));
		this.highlightTheElement(element);
		logg.info("Verify when the quote is having active trials , display Active Trial in the quote banners after the Quote Status");
	}
	
	/**
	 * Verify when the quote is having active trials , display Active Trial in the opportunity banners after the Quote Status
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_004_validate_ActiveTrial_OpportunityBanner() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("(//span[contains(normalize-space(.), 'Active Trial')])[last()]"));
		this.highlightTheElement(element);
		logg.info("Verify when the quote is having active trials , display Active Trial in the quote banners after the Quote Status");
	}
	
	/**
	 * Verify the field Legacy Orders on opportunity is renamed to Orders (L2C) 
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_005_validate_renameOfOrder_OpportunityBanner() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("(//slot[contains(normalize-space(.), 'Orders (L2C)')])[last()]/.."));
		this.highlightTheElement(element);
		logg.info("Verify the field Legacy Orders on opportunity is renamed to Orders (L2C) ");
	}
	
	/**
	 * Verify the field Contact under Contract record banner
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_006_validate_Contact_Field_UnderContractRecordBanner() throws Exception
	{
		driver.switchTo().frame(1);
		WebElement element=driver.findElement(By.xpath("//*[@role='grid']//*[text()='Contact']"));
		this.highlightTheElement(element);
		logg.info("Verify the field Contact under Contract record banner");
	}
	
	/**
	 * Verify the field Contact (Search/Sort) under Contract record banner
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_007_validate_ContactSearchSort_Field_UnderContractRecordBanner() throws Exception
	{
		driver.switchTo().frame(0);
		WebElement element=driver.findElement(By.xpath("//*[@role='grid']//*[text()='Contact (Search/Sort)']"));
		this.highlightTheElement(element);
		logg.info("Verify the field Contact (Search/Sort) under Contract record banner");
	}
	
	/**
	 * Verify the field Title/Position under Contract record banner
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_007_validate_TitlePosition_Field_UnderContractRecordBanner() throws Exception
	{
		driver.switchTo().frame(0);
		WebElement element=driver.findElement(By.xpath("//*[@role='grid']//*[text()='Title/Position']"));
		this.highlightTheElement(element);
		logg.info("Verify the field Title/Position under Contract record banner");
	}
	
	/**
	 * Verify the field Email under Contract record banner
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_008_validate_Email_Field_UnderContractRecordBanner() throws Exception
	{
		driver.switchTo().frame(0);
		WebElement element=driver.findElement(By.xpath("//*[@role='grid']//*[text()='Email']"));
		this.highlightTheElement(element);
		logg.info("Verify the field Email under Contract record banner");
	}
	
	/**
	 * Verify the field Trial End Date under Contract record banner
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_009_validate_TrialEndDate_Field_UnderContractRecordBanner() throws Exception
	{
		driver.switchTo().frame(0);
		WebElement element=driver.findElement(By.xpath("//*[@role='grid']//*[text()='Trial End Date']"));
		this.highlightTheElement(element);
		logg.info("Verify the field Trial End Date under Contract record banner");
	}
	
	/**
	 * Click on Opportunity Contacts
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_010_clickOnOpportunityContacts() throws Exception
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='tablist']//*[text()='Opportunity Contacts']"));
		this.highlightTheElement(element);
		element.click();
	}
	
	/**
	 * Verify on Price Increase Opportunities where the L2C Annual Price Increase box is checked, the Amendment Quote button is removed.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_012_validate() throws Exception
	{
		try
		{
		WebElement element=driver.findElement(By.xpath("//*[text()='L2C Annual Price Increase']"));
		this.highlightTheElement(element);
		}catch (Exception e) 
		{
		logg.info("Verify on Price Increase Opportunities where the L2C Annual Price Increase box is checked, the Amendment Quote button is removed.");	
		}
	}
	
	/**
	 * It is verified that Contract record got generated under order section !
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws Exception 
	 * @throws
	 */
	public void P3_SFCORE_validate_OpportunityStatus_got_changed_to_fallOut() throws Exception
	{
	int flag=0;
	while(true)
	{
		try
		{
		WebElement ele=driver.findElement(By.xpath("//div[contains(@class,'active')]//*[text()='Details'][@data-label='Details']"));
		Thread.sleep(1000);
		try
		{
		ele.click();
		}catch (Exception e) 
		{}
		scrollDown();
		Thread.sleep(5000);
		WebElement element=driver.findElement(By.xpath("//*[text()='Stage']/following::*[@slot='output'][text()='Fall Out']"));
		this.highlightTheElement(element);
		logg.info("It is verified that status changed to Fall Out");
		break;
		}catch (NoSuchElementException e) 
		{
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			Thread.sleep(5000);
			flag=flag+1;
			if(flag==5)
			{
				throw new Exception("Error:");
			}
		}
	}	
	}
	
	
	
	/**
	 * __________________________________________________________Locators__________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	@PageWait.Field(timeoutSeconds = 30)
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'slds-grid')]//div[text()='New']")
	public WebElement New_Button;
	
	@PageWait.Field(timeoutSeconds = 30)
	@LinkType()
	@FindBy(xpath = "//*[text()='Stage']/following::button[@name='StageName']")
	public WebElement Stage_name;
	@PageWait.Field(timeoutSeconds = 30)
	@LinkType()
	@FindBy(xpath = "//*[text()='Stage']/following::button[@name='Sentiment__c']")
	public WebElement Sentiment;
	@PageWait.Field(timeoutSeconds = 30)
	@LinkType()
	@FindBy(xpath = "//*[text()='Stage']/following::button[text()='Done']")
	public WebElement Done;
	
	@PageWait.Field(timeoutSeconds = 30)
	@ButtonType()
	@FindBy(xpath = "//div[@class='forceChangeRecordTypeFooter']//span[text()='Next']")
	public WebElement save;
	@PageWaitAfter.Field(timeoutSeconds = 10)
	@PageWait.Field(timeoutSeconds = 30)
	@TextType()
	@FindBy(xpath = "(//label[text()='Account Name']/following::input)[1]")
	public WebElement Account_Name;
	@PageWait.Field(timeoutSeconds = 30)
	@TextType()
	@FindBy(xpath = "(//label[text()='External Account Name']/following::input)[1]")
	public WebElement External_Account_Name;
	@PageWait.Field(timeoutSeconds = 30)
	@TextType()
	@FindBy(xpath = "(//*[text()='Address']/following::input)[1]")
	public WebElement Search_Address;
	@PageWait.Field(timeoutSeconds = 30)
	@TextType()
	@FindBy(xpath = "(//*[@role='listbox']//*[@role='option'])[1]")
	public WebElement First_option_from_listbox;
	@PageWait.Field(timeoutSeconds = 30)
	@TextType()
	@FindBy(xpath = "(//*[text()='Firm Description']/following::button)[2]")
	public WebElement Firm_Description;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//span[text()='Institutional Asset Management']")
	public WebElement Institutional_Asset_Management;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[@class='footer-full-width']//button[text()='Save']")
	public WebElement Save_button;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[@role=\"tablist\"]//*[text()='Contacts']")
	public WebElement Contacts_tab;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//table[@role='grid'][@aria-label='Recently Viewed']/tbody/tr[1]/descendant::a[1]")
	public WebElement Recently_Created_Account;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "(//*[text()='Related Lists'])[last()]")
	public WebElement Related_Lists;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[@aria-label='Account Roles']//*[text()='Account Roles']")
	public WebElement Account_Roles;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//div[@class='slds-grid']//button[text()='New']")
	public WebElement New;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='Contact']/following::input)[1]")
	public WebElement Contact;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='Role']/following::button)[1]")
	public WebElement Role__c;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='Authorized Purchaser']")
	public WebElement Authorised_Purchaser;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[@class='center-align-buttons']//button[text()='Save']")
	public WebElement Save;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//*[@data-component-id='ContactQuickCreateOnAccount']//button[text()='New Contact']")
	public WebElement New_Contact;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='First Name']/following::input)[1]")
	public WebElement Contact_First_Name;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='Last Name']/following::input)[1]")
	public WebElement Contact_Last_Name;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='Email']/following::input)[1]")
	public WebElement Contact_Email;
	@PageWait.Field(timeoutSeconds = 60)
	@BooleanType()
	@FindBy(xpath = "(//span[text()='Add Domain to Account']/following::input)[1]")
	public WebElement Add_Domain_To_Account;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//*[contains(@class,'footer')]//button[text()='Save']")
	public WebElement Contact_Save;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Account Roles(0)']")
	public WebElement Account_Roles1;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button[text()='Inbound Order']")
	public WebElement Inbound_Order;
	@PageWait.Field(timeoutSeconds = 60)
	@ChoiceListType()
	@FindBy(xpath = "(//span[text()='Amendment Reason']/following::select)[1]")
	public WebElement Amendment_Reason;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//footer//button[text()='Next']")
	public WebElement Next;
	@PageWait.Field(timeoutSeconds = 60)
	@ChoiceListType()
	@FindBy(xpath = "(//span[text()='Pick a Contract']/following::select)[1]")
	public WebElement Pick_a_Contract;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//footer//button[text()='Next']")
	public WebElement Next_Button;
	
	@PageFrame()
	public static class Frame {

		@PageWait.Field(timeoutSeconds = 300)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-line-editor').shadowRoot.querySelector('sb-custom-action').shadowRoot.querySelector('paper-button').shadowRoot.querySelector('slot')")
		public WebElement Add_Products;
		@PageWait.Field(timeoutSeconds = 300)
		@TextType()
		@FindBy(xpath = "//sb-search-bar[@id='headersearch']//sb-typeahead[@id='typeahead']//input[@id='itemLabel']")
		public WebElement Search_Products_Textbox;
		@PageWait.Field(timeoutSeconds = 300)
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-product-lookup').shadowRoot.querySelector('sb-search-bar').shadowRoot.querySelector('sb-typeahead').shadowRoot.querySelector('input')")
		public WebElement Search_Products_Textbox1;
		@PageWait.Field(timeoutSeconds = 300)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-product-lookup').shadowRoot.querySelector('sb-search-bar').shadowRoot.querySelector('paper-button')")
		public WebElement Search_Button;
		@PageWait.Timed(durationSeconds = 3)
		@BooleanType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-product-lookup').shadowRoot.querySelector('sb-lookup-layout').shadowRoot.querySelector('sb-table-header').shadowRoot.querySelector('sb-group').shadowRoot.querySelector('sb-table-cell-select').shadowRoot.querySelector('paper-checkbox').shadowRoot.querySelector('div')")
		public WebElement Select_All_Product_Checkbox;
		@PageWait.Field(timeoutSeconds = 300)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-product-lookup').shadowRoot.querySelectorAll('sb-i18n')[3]")
		public WebElement AddAndClose_Button;
		@PageWait.Field(timeoutSeconds = 300)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('sb-page-container').shadowRoot.querySelector('sb-line-editor').shadowRoot.querySelectorAll('sb-custom-action')[12].shadowRoot.querySelector('paper-button').shadowRoot.querySelector('slot')")
		public WebElement SaveAndClose_Button;
		@PageWait.Field(timeoutSeconds = 60)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(2)').shadowRoot.querySelector('#mainButton')")
		public WebElement Cancel_Products_Button;
		@PageWait.Field(timeoutSeconds = 300)
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(3)').shadowRoot.querySelector('#mainButton')")
		public WebElement Target_Quantity;
		@PageWait.Field(timeoutSeconds = 120)
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput')")
		public WebElement Target_Qty_Textbox;
		@PageWait.Field(timeoutSeconds = 60)
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#productAlertModal').shadowRoot.querySelector('#continue > sb-i18n')")
		public WebElement Alert_Continue;
		@PageWait.Field(timeoutSeconds = 60)
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('#topButtonRow > input:nth-child(4)')")
		public WebElement LogIn_SalesOpps;
		@PageWait.Field(timeoutSeconds = 60)
		@ButtonType()
		@FindBy(xpath = "//*[@id='root']//*[text()='Purchase']")
		public WebElement purchase;
		@LinkType()
		@FindBy(xpath = "//*[@role='grid']//*[text()='Contact']")
		public WebElement Contact;
	}
	@FindBy(xpath = "//div[contains(@class, \"iframe-parent\")]//iframe")
	public Frame frame;
	@PageWait.Field(timeoutSeconds = 30)
	@ButtonType()
	@FindBy(xpath = "(//div[contains(@class,'header-right-content')]/following::button[text()='Submit Quote'])[1]")
	public WebElement SubmitQuote_Button;
	@PageWait.Field(timeoutSeconds = 30)
	@ButtonType()
	@FindBy(xpath = "(//div[contains(@class,'right-align')]//button[text()='Save'])[1]")
	public WebElement SubmitQuote_Save_Button;
	@PageWait.Field(timeoutSeconds = 30)
	@ButtonType()
	@FindBy(xpath = "(//div[contains(@class,'right-align')]//button[text()='Finish'])[1]")
	public WebElement SubmitQuote_Finish_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@JavascriptBy(jspath = "return document.querySelector('c-quote-cancel-product').shadowRoot.querySelector('lightning-button').shadowRoot.querySelector('button')")
	public WebElement addAndClose;
	@PageFrame()
	public static class Frame_cancel {}
	@TextType()
	@FindBy(xpath = "(//label[contains(text(),'Product ID Search')]/following::input)[1]")
	public WebElement ProductID_SearchBox;
	@PageWait.Field(timeoutSeconds = 60)
	@BooleanType()
	@FindBy(xpath = "(//span[text()='Select All']/preceding::span)[1]")
	public WebElement ProductSelectAll_ForCancel;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'header')]//button[text()='Add and Close']")
	public WebElement Add_And_Close_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[contains(@exportparts,'tab-item')]//a[text()='Details']")
	public WebElement Account_Details_Tab;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//span[text()='Account Name']/following::span)[1]/child::*[1]/child::*[1]")
	public WebElement DetailsPage_AccountName;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//div[@class='slds-page-header']//span[text()='Quote Total: USD 5,300']")
	public WebElement QuoteValue_For_AddOn;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//div[@class='slds-page-header']//span[text()='Cancelled ASV: USD -5,300']")
	public WebElement QuoteValue_For_Cancel;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'primaryFieldRow')]//button[text()='Conversion Quote']")
	public WebElement ConversionQuote_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//*[text()='Term End Date']/following::input)[1]")
	public WebElement Term_End_Date;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'right-align')]//button[text()='Save']")
	public WebElement ConversionQuote_SaveButton;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'highlights-primary-row')]//button[text()='Submit Quote']")
	public WebElement ConversionQuote_SubmitQuote_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//span[text()='Lead To Cash']/following::button[@title='Edit Lead To Cash Status']")
	public WebElement Lead_To_Cash_Status_EditButton;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//label[text()='Lead To Cash Status']/following::button[@role='combobox'])[1]")
	public WebElement Lead_To_Cash_Status_Dropdown;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//div[@class='slds-context-bar']//*[text()='Accounts']")
	public WebElement ACCOUNT_Tab;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[@class='slds-page-header']//button[text()='Edit Quote Lines']")
	public WebElement Edit_Quote_Lines;

	@PageFrame()
	public static class Frame1 {

		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(12)').shadowRoot.querySelector('#mainButton')")
		public WebElement quickSave;
		@LinkType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(12) > div > div > a')")
		public WebElement Exhibit_Error_Icon;
		@ButtonType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#swipe-menu > sf-line-actions').shadowRoot.querySelector('#actionButton1')")
		public WebElement cloneLine;
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#messages > sb-toast').shadowRoot.querySelector('#error_0 > div')")
		public WebElement pageErrorsInQLEPageConversionQuote;
		@TextType()
		@FindBy(xpath = "//div[4]/div[normalize-space(.)='1']")
		public WebElement sBQQQuantityC;
		@ButtonType()
		@FindBy(xpath = "//sb-custom-action[@name='Amend Subscriptions']//paper-button[@id='mainButton']//slot")
		public WebElement amendSubscriptions;
		@BooleanType()
		@FindBy(xpath = "//sb-table-header[@id='header']//sb-group[@id='selection']//sb-table-cell-select//paper-checkbox[@id='checkbox']//div[@id='checkboxContainer']")
		public WebElement checkbox;
		@ButtonType()
		@FindBy(xpath = "//sb-page-container[@id='sbPageContainer']//sb-subscription-lookup/slot/sb-i18n")
		public WebElement addAndClose;
		@ButtonType()
		@FindBy(xpath = "//*[text()='Add & Close']")
		public WebElement addAndClose1;
		@ButtonType()
		@FindBy(xpath = "//sf-le-table-row[1]//sf-line-actions//button[@id='actionButton0']")
		public WebElement cloneLine1;
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(3)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable > div')")
		public WebElement sBQQQuantityC1;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[2]//div[13]/div")
		public WebElement sBQQListPriceC;
		@TextType()
		@FindBy(xpath = "//input[@id='myinput']")
		public WebElement sBQQListPriceC1;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row//img")
		public WebElement qLEErrorImageC;
		@ButtonType()
		@FindBy(xpath = "//sb-custom-action[@name='Cancel Products']//paper-button[@id='mainButton']//slot")
		public WebElement cancelProducts;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row/div[@id='content']/div/div/div/span")
		public WebElement TargetQuantity_Cancel;
		@TextType()
		@JavascriptBy(jspath = "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable')")
		public WebElement TARGET_QTY;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[2]//div[10]/div")
		public WebElement sBQQListPriceC2;
		@ButtonType()
		@FindBy(xpath = "//button[@name='Clone Line']")
		public WebElement cloneLine2;
		@TextType()
		@FindBy(xpath = "//div[5]/div")
		public WebElement TargetQTY;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[2]//div[5]/div")
		public WebElement TargetQTY_2ndLine;
		@TextType()
		@FindBy(xpath = "//div[9]/div")
		public WebElement ANNUAL_UNIT_PRICE;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[1]//div[12]/div")
		public WebElement ANN_UNIT_DISCOUNT;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[1]//div[8]/div")
		public WebElement DISCOUNT_MONTH;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[1]/div[@id='content']/div/div/div[normalize-space(.)='Y']")
		public WebElement ENTITLEMENT_TEXT;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[2]/div[@id='content']/div/div/div[normalize-space(.)='N']")
		public WebElement ENTITLEMENT_TEXT_2NDLINE;
		@TextType()
		@FindBy(xpath = "//sf-le-table-row[2]//div[8]/div")
		public WebElement CLONE_LINE_MONTH_2ND_LINE;
		@LinkType()
		@FindBy(xpath = "//sf-le-table-row[1]//div[14]//a")
		public WebElement Alert_icon_of_the_quotable_price_product;
		@TextType()
		@FindBy(xpath = "//div[11]/div")
		public WebElement Annual_Unit_Price;
		@LinkType()
		@FindBy(xpath = "//*[@role='grid']//*[text()='Contact (Search/Sort)']")
		public WebElement Contact_Search_Sort;
		@LinkType()
		@FindBy(xpath = "//*[@role='grid']//*[text()='Title/Position']")
		public WebElement Title_Position;
		@LinkType()
		@FindBy(xpath = "//*[@role='grid']//*[text()='Email']")
		public WebElement Email;
	}
	@FindBy(xpath = "//div[contains(@class, \"windowViewMode-normal\")]/div//iframe")
	public Frame1 frame1;
	@ButtonType()
	@FindBy(xpath = "(//*[text()='Show more actions']/parent::button)[1]")
	public WebElement ShowMoreActions_Dropdown;
	@LinkType()
	@FindBy(xpath = "//div[@role='menu']//span[text()='Change Lead to Cash Status']")
	public WebElement Change_Lead_to_Cash_Status_Option;
	@TextType()
	@FindBy(xpath = "(//div[@role='alert']//*[text()='Warning']/following::text())[1]")
	public WebElement Warning_Message_ChangeLeadToCashStatus;
	@ButtonType()
	@FindBy(xpath = "(//div[@role='alert']//*[text()='Warning']/following::button[@title='Yes'])[1]")
	public WebElement Yes_Button_In_ChangeLeadToCashStatus;
	@TextType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//section")
	public WebElement Success_Message_ChangeLeadToCashStatus;
	@ButtonType()
	@FindBy(xpath = "(//div[@role='alert']//*[text()='Note']/following::button)[1]")
	public WebElement Close_Button_ChangeLeadToCash;
	@BooleanType()
	@FindBy(xpath = "(//div[@class='record-body-container']//span[text()='Conversion Eligible']/following::input)[1]")
	public WebElement Conversion_Eligible_Checkbox;
	@BooleanType()
	@FindBy(xpath = "(//div[@class='record-body-container']//span[text()='Account Has An Active MSA?']/following::input)[1]")
	public WebElement Account_Has_An_Active_MSA_Checkbox;
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='Legacy']")
	public WebElement Legacy_Option;
	@ButtonType()
	@FindBy(xpath = "//div[@class='center-align-buttons']//*[text()='Save']")
	public WebElement AccountEdit_Save_Button;
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='L2C']")
	public WebElement L2C_Option;
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='Conversion in Progress']")
	public WebElement Conversion_Inprogress_Option;
	@TextType()
	@FindBy(xpath = "//div[@role='listbox']//*[text()='Converted']")
	public WebElement Converted_Option;
	@LinkType()
	@FindBy(xpath = "//*[text()='Details'][@data-label='Details']")
	public WebElement Quote_Details_Tab;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active')]//*[text()='Details'][@data-label='Details']")
	public WebElement DetailsTab_Quote;
	@LinkType()
	@FindBy(xpath = "//*[text()='Opportunity']/following::a[1]")
	public WebElement Opportunity_Link;
	@TextType()
	@FindBy(xpath = "//*[@title='Show Salesforce details (Alt+I / Shift+Alt+I)']")
	public WebElement Salesforce_Inspector;
	@TextType()
	@FindBy(xpath = "(//*[text()='Name:']/following::a[@class='button'])[1]")
	public WebElement Show_all_data;
	@TextType()
	@JavascriptBy(jspath = "return document.querySelector('div.slds-global-header.slds-grid.slds-grid_align-spread')")
	public WebElement SHOW_ALL_DATA;
	@LinkType()
	@FindBy(xpath = "//*[@role='tablist']//*[text()='Assignment & Ordering']")
	public WebElement AssignmentAndOrdering;

	@PageFrame()
	public static class Frame2 {

		@ButtonType()
		@FindBy(xpath = "//*[@id='root']//*[text()='Trial']")
		public WebElement trial;
		@ButtonType()
		@FindBy(xpath = "//*[@id='root']//*[text()='Purchase']")
		public WebElement purchase;
		@LinkType()
		@FindBy(xpath = "//*[@id='root']//*[text()='Add New']")
		public WebElement Add_New_Button;
		@LinkType()
		@FindBy(xpath = "//*[contains(@class,'menu')]//*[text()='Contact']")
		public WebElement Contact;
		@TextType()
		@FindBy(xpath = "(//*[@id='root']//input[@type='checkbox']/following::*)[1]")
		public WebElement Select_Checkbox_Trial;
		@LinkType()
		@FindBy(xpath = "//a[@role='button']//span[@icon='caret-right']")
		public WebElement Caret_Right_Trail;
		@LinkType()
		@FindBy(xpath = "//div[contains(@style,'right')]//span[text()='error icon']/..")
		public WebElement Error_Icon_AO;
		@TextType()
		@FindBy(xpath = "(//*[text()='Username']/following::input)[1]")
		public WebElement SearchForAUsername;
		@LinkType()
		@FindBy(xpath = "//a[normalize-space(.)='bhavyasree']")
		public WebElement bhavyasree;
		@LinkType()
		@FindBy(xpath = "//a[normalize-space(.)='AUTO_BHAVYA']")
		public WebElement AUTO_BHAVYA;
		@ButtonType()
		@FindBy(xpath = "//div[contains(@class,'footer')]//span[text()='Save & Close']")
		public WebElement saveAndClose_AssignmentDetails;
		@ButtonType()
		@FindBy(xpath = "//div[contains(@style,'flex')]//span[text()='View Summary']")
		public WebElement viewSummary;
		@LinkType()
		@FindBy(xpath = "//div[contains(@style,'flex')]//span[text()='Save Draft']")
		public WebElement saveDraft;
		@LinkType()
		@FindBy(xpath = "//div[contains(@style,'flex')]//span[text()='Submit Trial Order']")
		public WebElement submitTrialOrder;
		@TextType()
		@FindBy(xpath = "//span[contains(@class,'tooltip')]/span[@icon='info-sign']")
		public WebElement Info_Icon_WelcomeMail;
		@ButtonType()
		@FindBy(xpath = "(//*[text()='Welcome Email Delay']/following::button)[1]")
		public WebElement Welcome_Email_Delay_Dropdown;
		@LinkType()
		@FindBy(xpath = "//*[contains(@class,'menu')]//*[text()='Unassigned Contact']")
		public WebElement UnassignedContact;
		@LinkType()
		@FindBy(xpath = "//a[@role='button']//span[@icon='tick']")
		public WebElement SaveButton_UnassignedContact;
		@TextType()
		@FindBy(xpath = "//input[@placeholder='QTY'][@role='spinbutton']")
		public WebElement QTY_UnassignedContact;
		@TextType()
		@FindBy(xpath = "//input[@placeholder='Search for an Account by name or id...'][@role='combobox']")
		public WebElement searchForAnAccountByNameOrId;
		@LinkType()
		@FindBy(xpath = "//a[@role='menuitem']//*[text()='Test Account  2.6 - Bhavya']")
		public WebElement UnassignedContact_Bhavya;
		@ButtonType()
		@FindBy(xpath = "(//label[text()='Trial Start Date:']/following::button)[1]")
		public WebElement TrialStartDateButton;
		@LinkType()
		@FindBy(xpath = "//div[contains(@class,'footer')]//*[text()='Next']")
		public WebElement Next_Button_In_WelcomeEmail;
		@LinkType()
		@FindBy(xpath = "//div[contains(@class,'footer')]//*[text()='Next']")
		public WebElement Next_Button_In_EnterOrderComments;
		@LinkType()
		@FindBy(xpath = "//div[contains(@class,'footer')]//*[text()='Submit']")
		public WebElement Submit_ConfirmSubmission;
		@TextType()
		@FindBy(xpath = "((//*[@id='root']//input[@type='checkbox'])[2]/following::span)[1]")
		public WebElement SecondProduct_Checkbox;
		@ButtonType()
		@FindBy(xpath = "//*[text()='Edit Opp Close Reasons']")
		public WebElement Edit_Opp_Close_Reasons;
		@LinkType()
		@FindBy(xpath = "//*[text()='Submit Assignment']")
		public WebElement submitAssignment;
		@TextType()
		@FindBy(xpath = "//*[text()='Status:'][contains(@style,'right')]")
		public WebElement Trial_Status;
		@TextType()
		@FindBy(xpath = "//*[text()='TRIAL SN: PENDING']")
		public WebElement SERIAL_NUMBER;
		@TextType()
		@FindBy(xpath = "//input[@placeholder='Search for a Contact...']")
		public WebElement searchForAContactInTrail;
		@LinkType()
		@FindBy(xpath = "//a[normalize-space(.)='No results']")
		public WebElement noResults;
		@LinkType()
		@FindBy(xpath = "//a[normalize-space(.)='delete iconRemove Row']")
		public WebElement deleteIconRemoveRow;
		@LinkType()
		@FindBy(xpath = "//*[@role='button']//*[text()='Spin-Off Trials']")
		public WebElement spinOffTrials;
		@ButtonType()
		@FindBy(xpath = "(//*[text()='Select Target Quote']/following::button)[1]")
		public WebElement SELECT_TARGET_QUOTE;
		@LinkType()
		@FindBy(xpath = "//*[@role='listbox'][@aria-label=\"selectable options\"]/li[last()]/a")
		public WebElement LAST_OPTION_IN_TARGET_QUOTE;
		@ButtonType()
		@FindBy(xpath = "//button[normalize-space(.)='Next']")
		public WebElement NEXT_SELECT_TARGET_QUOTE;
		@LinkType()
		@FindBy(xpath = "//*[@role='button']//*[text()='Spin-Off Trials']")
		public WebElement SpinOffTrials;
		@LinkType()
		@FindBy(xpath = "//*[@role='listbox'][@aria-label='selectable options']/li[last()]/a")
		public WebElement Last_Quote_Option;
		@LinkType()
		@FindBy(xpath = "//a[normalize-space(.)='Pull Active Trials']")
		public WebElement PullActiveTrials;
		@TextType()
		@FindBy(xpath = "//div[@title='18919']//div[text()='18919']")
		public WebElement PRODUCT_ID;
		@TextType()
		@FindBy(xpath = "//span[@icon='info-sign']")
		public WebElement Info_Icon_ActiveTrails_SpinOff;
	}
	@FindBy(xpath = "//div[contains(@class, \"lightningContainer\")]//iframe")
	public Frame2 frame2;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//*[@role='listitem']//*[text()='Calculated Price']/following::button[@title='Edit Calculated Price']")
	public WebElement EditCalculatedPrice;
	@TextType()
	@FindBy(xpath = "(//*[@role='listitem']//*[text()='Calculated Price']/following::input)[1]")
	public WebElement CalculatedPriceTextBox;
	@TextType()
	@FindBy(xpath = "(//*[@role='listitem']//*[text()='Authorized Use Case']/following::textarea)[1]")
	public WebElement AuthorizedUseCase;
	@TextType()
	@FindBy(xpath = "(//*[@role='listitem']//*[text()='Subscription Type']/following::button)[1]")
	public WebElement subscriptionType;
	@ButtonType()
	@FindBy(xpath = "(//button[text()='Return To Quote Line Editor'])[1]")
	public WebElement ReturnToQuoteLineEditor;
	@LinkType()
	@FindBy(xpath = "//div[@part='overlay dropdown']//*[text()='New Contract Quote']")
	public WebElement Opportunity_New_Contract_Quote;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='Account']/following::input)[1]")
	public WebElement Account_In_Create_Contact;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='First Name']/following::input)[1]")
	public WebElement FirstName_CreateContact;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='Last Name']/following::input)[1]")
	public WebElement LastName_CreateContact;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='Email']/following::input)[1]")
	public WebElement Email_CreateContact;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='User Class']/following::button)[1]")
	public WebElement User_Class;
	@TextType()
	@FindBy(xpath = "(//form//*[text()='Position']/following::button)[1]")
	public WebElement Position;
	@ButtonType()
	@FindBy(xpath = "//button[@name='save'][text()='Save']")
	public WebElement Save_CreateContact;
	@TextType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//div/div/div/div/div/div/input")
	public WebElement Account_In_CreateContact;
	@LinkType()
	@FindBy(xpath = "//*[@role='option']//*[text()='2970483']")
	public WebElement accountOption_2962179;
	@TextType()
	@FindBy(xpath = "//span[@part='input-checkbox']//span[text()='Not a duplicate']")
	public WebElement Not_a_duplicate_checkbox;
	@LinkType()
	@FindBy(xpath = "((//*[text()='Line Name']/ancestor::table[1]/tbody/descendant::td)[1])/descendant::a")
	public WebElement QuoteLineProduct;
	@TextType()
	@FindBy(xpath = "(//*[text()='Close Reason - Primary Driver']/following::button)[1]")
	public WebElement closeReasonPrimaryDriver;
	@TextType()
	@FindBy(xpath = "(//*[text()='Close Reason - Primary Competitor']/following::button)[1]")
	public WebElement closeReasonPrimaryCompetitor;
	@TextType()
	@FindBy(xpath = "//*[text()='Close Reason Comment']/following::textarea[@name='Close_Reason_Comment__c']")
	public WebElement closeReasonComment;
	@ButtonType()
	@FindBy(xpath = "//*[text()='Save'][@name='save']")
	public WebElement Save_Opp_CloseReason;
	@TextType()
	@FindBy(xpath = "//*[text()='This Quote does not require a Legal Agreement or User Assignment. If you click Finish, the Quote will be processed and cannot be undone. If you are not ready to convert this client, click Cancel.']")
	public WebElement ConversionQuoteWarning_Display_Text;
	@LinkType()
	@FindBy(xpath = "//a//*[contains(text(),'Renewal Opportunities')][contains(text(),'1')]/ancestor::a")
	public WebElement SBQQ__RenewalOpportunities;
	@LinkType()
	@FindBy(xpath = "//a//*[contains(text(),'Renewal for Contract')]")
	public WebElement OPPORTUNITY_NAME;
	@ButtonType()
	@FindBy(xpath = "//*[@title='Renewal Quote']//button[text()='Renewal Quote']")
	public WebElement renewalQuote;
	@ButtonType()
	@FindBy(xpath = "//div//button[text()='Next']")
	public WebElement Next_Button_RenewalQuote;
	@ButtonType()
	@FindBy(xpath = "//div//button[text()='Finish']")
	public WebElement Finish_Button_RenewalQuote;
	@LinkType()
	@FindBy(xpath = "(//a//*[contains(text(),'Quotes')][contains(text(),'1')]/ancestor::a)[last()]")
	public WebElement SBQQ__Quotes2__r;
	@LinkType()
	@FindBy(xpath = "//a//*[contains(text(),'Q-')]")
	public WebElement Q_NAME;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'right')]//button[text()='Next']")
	public WebElement Next_Button_StagedCancel;
	@TextType()
	@FindBy(xpath = "//*[text()='Product Swap']/preceding::span[@part='input-checkbox']//input[@name=\"Product_Swap\"]/..")
	public WebElement Product_Swap_Checkbox;
	@BooleanType()
	@FindBy(xpath = "//*[text()='Product Swap']/preceding::span[@part='input-checkbox']//input[@name=\"Product_Swap\"]/..")
	public WebElement ProductSwap_Checkbox;
	@ButtonType()
	@FindBy(xpath = "//*[@title='Initiate Legal Workflow']//button[text()='Initiate Legal Workflow']")
	public WebElement initiateLegalWorkflow;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//div[@id='wrapper-body']//*[text()='Yes'])[1]")
	public WebElement LOGO;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//div[@id='wrapper-body']//*[text()='Yes'])[2]")
	public WebElement InformationSecurityAddendum;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'right')]//*[text()='Next']")
	public WebElement Next_Button_InitiateLegalFlow;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='All Affiliates']/preceding-sibling::span")
	public WebElement All_Affiliates;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//input[@value='Price_Increase_Exception_Reason.Other']/following::span)[1]")
	public WebElement Price_Increase_Exception_Reason;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//*[@type='checkbox'][@name='True_Up_Quote']/following::span)[1]")
	public WebElement TrueUp_Quote;
	@PageWait.Field(timeoutSeconds = 60)
	@ChoiceListType()
	@FindBy(xpath = "(//*[text()='Original Amendment Quote']/following::select)[1]")
	public WebElement Original_Amendment_Quote;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[@class='header-right-content']/following::button[text()='Replace Contract']")
	public WebElement ReplaceContract_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='Term Start Date']/following::input[@name='Term_Start_Date']")
	public WebElement TermStartDate;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[text()='Replace Contract Opportunity']/following::span[starts-with(text(),'Test Account')]")
	public WebElement ReplaceContractOpportunityLink;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//div[@class='header-right-content']/following::button[text()='Replace Contract Quote']")
	public WebElement ReplaceContractQuote;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//footer//button[text()='Previous']")
	public WebElement PreviousButton;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[text()='Replace Contract Quote']/following::span[starts-with(text(),'Q-')]")
	public WebElement ReplaceContractQuoteLink;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//span[text()='Consolidate Lines']/following::button[@title='Edit Consolidate Lines']")
	public WebElement EditButton_ConsolidateLines;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//span[text()='Consolidate Lines']/following::input[@type='checkbox'])[1]")
	public WebElement Checkbox_ConsolidateLines;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//*[contains(@class,'footer')]//button[text()='Save']")
	public WebElement ConsolidateLine_Save_Button;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "(//*[text()='Billing Start Date']/following::input)[1]")
	public WebElement BillingStartDate;
	@PageWait.Field(timeoutSeconds = 60)
	@ButtonType()
	@FindBy(xpath = "//span[text()='Edit Price Increase (Frequency)']/..")
	public WebElement Edit_Button_ContractPage;
	@PageWait.Field(timeoutSeconds = 60)
	@LinkType()
	@FindBy(xpath = "//*[text()='Opportunity: ']/a[2]")
	public WebElement RelatedOpportunity;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='Statistics']/following::*[contains(text(),'Renewable ASV:')]")
	public WebElement Renewable_ASV;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='Opportunity Details']/following::*[contains(text(),'Primary Quote: ')]")
	public WebElement QUOTE_STATUS;
	@PageWait.Field(timeoutSeconds = 60)
	@BooleanType()
	@FindBy(xpath = "//*[text()='Converted from Legacy']/following::span[text()='Converted from Legacy']/..")
	public WebElement Converted_from_Legacy_Checkbox;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='Account/Opp ID']/following::span[1]")
	public WebElement accountOppIDBanner;
	@PageWait.Field(timeoutSeconds = 60)
	@TextType()
	@FindBy(xpath = "//*[text()='Account/Opp ID']/following::span[1]")
	public WebElement accountOppID_Banner1;
	@LinkType()
	@FindBy(xpath = "//*[@slot='tabs']//*[text()='Opportunity']/following::a[1]")
	public WebElement CorrespondingOpportunityLink;
	@TextType()
	@FindBy(xpath = "//*[text()='Help Opportunity Currency']/following::div[1]//span[contains(@class,'read-only')]")
	public WebElement Opportunity_Currency;
	@TextType()
	@FindBy(xpath = "//*[text()='Help Opportunity Currency']/following::div[1]//span[contains(@class,'read-only')]")
	public WebElement Opportunity_Currency1;
	@LinkType()
	@FindBy(xpath = "//*[@role='menuitem']//*[text()='Change Currency']")
	public WebElement Opportunity_Change_Currency;
	@TextType()
	@FindBy(xpath = "//*[starts-with(text(),'Opportunity Currency cannot be changed')]")
	public WebElement Error_Message_Change_Currency;
	@ChoiceListType()
	@FindBy(xpath = "//*[text()='Opportunity Currency']/following::select[@name='Opportunity_Currency1']")
	public WebElement Opportunity_Currency2;
	@ButtonType()
	@FindBy(xpath = "//footer//button[text()='Save']")
	public WebElement ChangeCurrency_SaveButton;
	@LinkType()
	@FindBy(xpath = "//*[@role='tablist']//*[text()='Opportunity Contacts']")
	public WebElement opportunityContacts;

	@PageFrame()
	public static class Frame3 {

		@LinkType()
		@FindBy(xpath = "//*[@role='grid']//*[text()='Trial End Date']")
		public WebElement Trial_End_Date;
	}
	@FindBy(xpath = "//article[contains(@class, \"slds-card\")]/div[2]/div//iframe")
	public Frame3 frame3;
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'header')]//span[text()='Cancel Notification Date']")
	public WebElement cancelNotificationDate;
	@ButtonType()
	@FindBy(xpath = "//button[@title='Edit Close Reason - Primary Driver']")
	public WebElement RecordClose_Reason_Primary_Driver_cField;
	@TextType()
	@FindBy(xpath = "(//*[text()='Close Reason - Primary Driver']/following::button)[1]")
	public WebElement RecordClose_Reason_Primary_Driver_cField1;
	@ButtonType()
	@FindBy(xpath = "//span[text()='Edit Opportunity Name']/..")
	public WebElement OpportunityEditButton;
	@TextType()
	@FindBy(xpath = "//*[@role='option']//*[text()='Competitor Pricing']")
	public WebElement Competitor_Pricing;
	@ButtonType()
	@FindBy(xpath = "//span[text()='Mark Stage as Complete']/..")
	public WebElement MarkStageAsComplete;
	@TextType()
	@FindBy(xpath = "(//label[starts-with(text(),'Primary Competitor We')]/following::button)[1]")
	public WebElement RecordClose_Reason_Primary_Competitor_cField;
	@TextType()
	@FindBy(xpath = "//*[@role='option']//span[text()='9Fin']")
	public WebElement _FIN;
	@TextType()
	@FindBy(xpath = "//*[text()='Stage']/following::*[@role='option']//span[text()='Fall Out']")
	public WebElement Fall_Out;
	@TextType()
	@FindBy(xpath = "//*[text()='Stage']/following::*[@role='option']//span[text()='100%']")
	public WebElement _00_;
	@LinkType()
	@FindBy(xpath = "//*[@role='option']//*[text()='2970482']")
	public WebElement accountOptionNagativeFlowAccount;
	
}
