package pageobjects;

import java.util.List;
import java.util.logging.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="Factset_Landing_Page"                                
     , summary=""
     , relativeUrl=""
     , connection="Dev"
     )             
public class Factset_Landing_Page 
{
	WebDriver driver;
	public static String currentURL;
	public static String currentQuoteLink;
	public static String currentOpportunityLink;
	
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_Landing_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	
	/**
	 * Navigate to corresponding billing account.
	 * @author Anurag Kashyap
	 * @param Address of the account
	 * @return
	 * @throws
	 */
	public void navigateToCorrespondingLegalAgreement(String URL) throws InterruptedException
	{
		driver.navigate().to(URL);
	}

	/**
	 * __________________________________________________________Locators__________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Accounts']")
	public WebElement ACCOUNTS;
	@LinkType()
	@FindBy(xpath = "//div[@class='slds-context-bar']//span[text()='Accounts']")
	public WebElement Accounts;
	@LinkType()
	@FindBy(xpath = "//div[@class='slds-context-bar']//span[text()='Opportunities']")
	public WebElement Opportunities;
	@LinkType()
	@FindBy(xpath = "//a[@title='Legal Agreements']")
	public WebElement legalAgreements;
			
}
