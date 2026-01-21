package pageobjects;

import java.util.List;
import java.util.logging.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="Factset_Quote_Details_Page"                                
     , summary=""
     , relativeUrl=""
     , connection="L2CUAT_salesOps"
     )             
public class Factset_Quote_Details_Page 
{

	WebDriver driver;
	public static String currentURL;
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_Quote_Details_Page(WebDriver driver)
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
	
	
	/**
     * Verified that the ASV Month 1 field is visible.
     */
    public void validateInQuoteDetailsPageAsvMonth1FieldIsVisibleCpq011() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='ASV Month 1']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Quote Total field is visible.
     */
    public void validateInQuoteDetailsPageQuoteTotalFieldIsVisibleCpq012() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Quote Total']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Subscription Term (Months) field is visible.
     */
    public void validateInQuoteDetailsPageSubscriptionTermMonthsFieldIsVisibleCpq013() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Subscription Term (Months)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Term End Date field is visible.
     */
    public void validateInQuoteDetailsPageTermEndDateFieldIsVisibleCpq014() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Term End Date']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Term Start Date field is visible.
     */
    public void validateInQuoteDetailsPageTermStartDateFieldIsVisibleCpq015() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Term Start Date']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Quote Total Discount (%) field is visible.
     */
    public void validateInQuoteDetailsPageQuoteTotalDiscountPercentageFieldIsVisibleCpq016() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Quote Total Discount (%)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Quote Total Discount ($) field is visible.
     */
    public void validateInQuoteDetailsPageQuoteTotalDiscountDollarFieldIsVisibleCpq017() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Quote Total Discount ($)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Allowable Discount ($) field is visible.
     */
    public void validateInQuoteDetailsPageAllowableDiscountDollarFieldIsVisibleCpq018() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Allowable Discount ($)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Amount Over Allowable Discount field is visible.
     */
    public void validateInQuoteDetailsPageAmountOverAllowableDiscountFieldIsVisibleCpq019() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Amount Over Allowable Discount']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Allowable Discount (%) field is visible.
     */
    public void validateInQuoteDetailsPageAllowableDiscountPercentageFieldIsVisibleCpq020() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Allowable Discount (%)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Deal Size (%) field is visible.
     */
    public void validateInQuoteDetailsPageDealSizePercentageFieldIsVisibleCpq021() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Deal Size (%)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Contract Length (%) field is visible.
     */
    public void validateInQuoteDetailsPageContractLengthPercentageFieldIsVisibleCpq022() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Contract Length (%)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Discretionary (%) field is visible.
     */
    public void validateInQuoteDetailsPageDiscretionaryPercentageFieldIsVisibleCpq023() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Discretionary (%)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Cancel Notice Period (Months) field is visible.
     */
    public void validateInQuoteDetailsPageCancelNoticePeriodMonthsFieldIsVisibleCpq024() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Cancel Notice Period (Months)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Opt-Out Date field is visible.
     */
    public void validateInQuoteDetailsPageOptOutDateFieldIsVisibleCpq025() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Opt-Out Date']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Opt-Out Notice Period (Months) field is visible.
     */
    public void validateInQuoteDetailsPageOptOutNoticePeriodMonthsFieldIsVisibleCpq026() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Opt-Out Notice Period (Months)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Automatic Renewal field is visible.
     */
    public void validateInQuoteDetailsPageAutomaticRenewalFieldIsVisibleCpq027() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Automatic Renewal']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Renewal Term field is visible.
     */
    public void validateInQuoteDetailsPageRenewalTermFieldIsVisibleCpq028() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Renewal Term']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Invoice Frequency field is visible.
     */
    public void validateInQuoteDetailsPageInvoiceFrequencyFieldIsVisibleCpq029() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Invoice Frequency']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Billing Type field is visible.
     */
    public void validateInQuoteDetailsPageBillingTypeFieldIsVisibleCpq030() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Billing Type']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Excluded from Schedule field is visible.
     */
    public void validateInQuoteDetailsPageExcludedFromScheduleFieldIsVisibleCpq031() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Excluded from Schedule']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the CTS Trial Agreement field is visible.
     */
    public void validateInQuoteDetailsPageCtsTrialAgreementFieldIsVisibleCpq032() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='CTS Trial Agreement']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Trial Agreement field is visible.
     */
    public void validateInQuoteDetailsPageTrialAgreementFieldIsVisibleCpq033() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Trial Agreement']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Price Increase (Percentage) field is visible.
     */
    public void validateInQuoteDetailsPagePriceIncreasePercentageFieldIsVisibleCpq034() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Price Increase (Percentage)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Price Increase (Index) field is visible.
     */
    public void validateInQuoteDetailsPagePriceIncreaseIndexFieldIsVisibleCpq035() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Price Increase (Index)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Price Increase Capped field is visible.
     */
    public void validateInQuoteDetailsPagePriceIncreaseCappedFieldIsVisibleCpq036() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Price Increase Capped']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Price Increase (Frequency) field is visible.
     */
    public void validateInQuoteDetailsPagePriceIncreaseFrequencyFieldIsVisibleCpq037() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Price Increase (Frequency)']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Last Price Increase Date field is visible.
     */
    public void validateInQuoteDetailsPageLastPriceIncreaseDateFieldIsVisibleCpq038() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Last Price Increase Date']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Next Price Increase Date field is visible.
     */
    public void validateInQuoteDetailsPageNextPriceIncreaseDateFieldIsVisibleCpq039() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Next Price Increase Date']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Created By field is visible.
     */
    public void validateInQuoteDetailsPageCreatedByFieldIsVisibleCpq040() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Created By']"));
        highlightTheElement(element);
    }

    /**
     * Verified that the Last Modified By field is visible.
     */
    public void validateInQuoteDetailsPageLastModifiedByFieldIsVisibleCpq041() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//*[@role='listitem']//*[text()='Last Modified By']"));
        highlightTheElement(element);
    }

	//_________________________________________________________________________________________________________________________________________//
	@TextType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//span[normalize-space(.)='Quote Name']")
	public WebElement RecordQuote_Name_cField;
			
}
