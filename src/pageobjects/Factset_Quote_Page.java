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
public class Factset_Quote_Page 
{
	WebDriver driver;
	public static String currentURL;
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_Quote_Page(WebDriver driver)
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
	 * Verified that the Quote Name field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_QuoteName_field_is_visible_CPQ_001() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Quote Name']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Quote Number field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_QuoteNumber_field_is_visible_CPQ_002() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Quote Number']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Opportunity field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_Opportunity_field_is_visible_CPQ_003() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Opportunity']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Main Account field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_MainAccount_field_is_visible_CPQ_004() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Main Account']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Main Account field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_PrimaryAccount_field_is_visible_CPQ_005() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Primary Account']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Primary field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_Primary_field_is_visible_CPQ_006() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Primary']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Status field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_Status_field_is_visible_CPQ_007() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("(//*[@role='listitem']//*[text()='Status'])[last()]"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Sales Contact field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_SalesContact_field_is_visible_CPQ_008() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Sales Contact']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Sales Comments field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_SalesComments_field_is_visible_CPQ_009() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Sales Comments']"));
		this.highlightTheElement(element);
	}
	
	/**
	 * Verified that the Currency field is visible.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void Validate_In_Quote_DetailsPage_Currency_field_is_visible_CPQ_010() throws InterruptedException
	{
		WebElement element=driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Currency']"));
		this.highlightTheElement(element);
	}
}
