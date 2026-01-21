package pageobjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L2C_Opportunity_Validations"                                
     , summary=""
     , relativeUrl=""
     , connection=""
     )             
public class L2C_Opportunity_Validations {
			WebDriver driver;
			
			/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
			
	public L2C_Opportunity_Validations(WebDriver driver)
	{
		this.driver=driver;
	}
	
		/**
	 * Click on add product button in QLI page.
	 * @author BhavyaSree
	 * @param 
	 * @return
	 * @throws
	 */
	
	//Locators for the quick links
	String oppty_quicklinks_path   = "//div[@class='slds-grid']//slot[contains(text(), '%s')]/parent::span";
	 
	// Locators for the buttons
    By initiateLegalWorkFlow_btn   = By.xpath("//runtime_platform_actions-action-renderer[@title='Initiate Legal Workflow']//lightning-button");
    By createChangeRequest_btn     = By.xpath("//runtime_platform_actions-action-renderer[@title='Generate Proposal']//lightning-button");
    By createNewSchedule_btn       = By.xpath("//runtime_platform_actions-action-renderer[@title='Create New Schedule']//lightning-button");
    By reInitiateLegalWorkflow_btn = By.xpath("//runtime_platform_actions-action-renderer[@title='Re-initiate Legal Workflow']//lightning-button");
    By generateProposal_btn        = By.xpath("//runtime_platform_actions-action-renderer[@title='Generate Proposal']//lightning-button");
    
    //  Locators for the tabs
    String oppty_tabs_path         = "//div[@class='slds-tabs_card']//a[@data-label='%s']";
    
   
	//Locator for the status ribbon.
	By statusRibbon_btn            = By.xpath("//div[@class='slds-grid slds-path__track']");

    //Locators for the sections in details tabs.
    String detail_sections         = "//span[@title='%s']";
    
    
    //Locator for the related list sections.
    String relatedList_sections    = "//span[@class='slds-truncate slds-m-right--xx-small' and contains(text(), '%s')]";
    
    //Locator for the columns in the opportunity contacts.
    String opportunityContacts_columns = "//th[@data-title='%s']";
    
    //Xpath for renewal opportunity in contract;
    By renewaloppty_count_xpath    = By.xpath("//slot[contains(text(), 'Renewal Opportunities')]/parent::span");
    String reop_xpath              = "//slot[contains(text(), 'Renewal Opportunities')]/parent::span";
    // Method to verify if an element is present and return a string ("true" or "false")
    
    By approvalXpath               = By.xpath("//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='flexipage_tab4__item' and normalize-space(.)='Approvals']");
    
    public String verifyElementIsPresent(By locator) {
        try {
            // Try to find the element by its locator
            WebElement element = driver.findElement(locator);
            return "true"; // If element is found, return "true"
        } catch (Exception e) {
            // If element is not found, return "false"
            return "false";
        }
    }

    // Method to verify the 'Initiate Legal Workflow' button and return a string ("true" or "false")
    public String verify_theInitiateLegalWorkFlowButton() {
        return verifyElementIsPresent(initiateLegalWorkFlow_btn);
    }

    // Method to verify the 'Create Change Request' button and return a string ("true" or "false")
    public String verify_theCreateChangeRequest() {
        return verifyElementIsPresent(createChangeRequest_btn);
    }
    
    // Method to verify the 'Create New Schedule' button and return a string ("true" or "false")
    public String verify_theCreateNewSchedule() {
        return verifyElementIsPresent(createNewSchedule_btn);
    }
    
    // Method to verify the 'Re-Initiate Legal Workflow' button and return a string ("true" or "false")
    public String verify_theReinitiateLegalWorkflow() {
        return verifyElementIsPresent(reInitiateLegalWorkflow_btn);
    }
    
    // Method to verify the 'Generate Proposal' button and return a string ("true" or "false")
    public String verify_theGenerateProposal() {
        return verifyElementIsPresent(generateProposal_btn);
    }
    
    public String verify_theStatusRibbon() {
        return verifyElementIsPresent(statusRibbon_btn);
    }
    
    
    public String verify_Opp_quicklinks(String linkName) {
    String finalXpathValue = String.format(oppty_quicklinks_path, linkName);
    By opptyFinalPath = By.xpath(finalXpathValue);
    return verifyElementIsPresent(opptyFinalPath);
    }
    
    public String verify_Opp_tabs(String tabName) {
    String tabXpathValue = String.format(oppty_tabs_path, tabName);
    By tabFinalPath = By.xpath(tabXpathValue);
    return verifyElementIsPresent(tabFinalPath);
    }
    
    public String verify_Detail_Sections(String SecName) {
    String sectionXpathValue = String.format(detail_sections, SecName);
    By sectionFinalPath = By.xpath(sectionXpathValue);
    return verifyElementIsPresent(sectionFinalPath);
    }
    
    public String verify_Related_list_Sections(String RLName) {
    String RLXpathValue = String.format(relatedList_sections, RLName);
    By RLFinalPath = By.xpath(RLXpathValue);
    return verifyElementIsPresent(RLFinalPath);
    }
    
    
    public String verify_Opptycontacts_clmn(String CLMName) {
	driver.switchTo().frame(0);
    String CLMNpathValue = String.format(opportunityContacts_columns, CLMName);
    By CLMNFinalPath = By.xpath(CLMNpathValue);
    return verifyElementIsPresent(CLMNFinalPath);
    }
    
    public String verify_Allocation_clmn(String ALCName) {
	driver.switchTo().frame(1);  
    String ALCpathValue = String.format(opportunityContacts_columns, ALCName);
    By ALCFinalPath = By.xpath(ALCpathValue);
    return verifyElementIsPresent(ALCFinalPath);
    }
    
    public String verify_ContactsNotOnOpps_clmn(String CNOName) {
	driver.switchTo().frame(1);  
    String CNOpathValue = String.format(opportunityContacts_columns, CNOName);
    By CNOFinalPath = By.xpath(CNOpathValue);
    return verifyElementIsPresent(CNOFinalPath);
    }
    

	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='flexipage_tab__item']")
	public WebElement relatedLists;
	
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='customTab3__item']")
	public WebElement opportunityContacts;
	
	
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

	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='customTab5__item']")
	public WebElement allocations;

	@LinkType()
	@FindBy(xpath = "//a[normalize-space(.)='Contacts Not On Opp']")
	public WebElement contactsNotOnOpp;

	@LinkType()
	@FindBy(xpath = "//a[@data-label='Contacts not on Opp']")
	public WebElement contactsNotOnOpp1;
	
	// to locate the renewal opportunity on contract
	/*WebElement e1 = driver.findElement(By.id("//slot[contains(text(), 'Renewal Opportunities')]/parent::span")); // Use the appropriate locator

        // Get the text inside the element
        String renewaloppty_text = e1.getText();
        //System.out.println("Text on the page: " + text);*/
        
       
        
    public String verifyTheRenewalOppty(){    
    	String renewalOptyValue = driver.findElement(By.xpath("//flexipage-component2[@data-component-id='force_relatedListQuickLinksContainer']//span/slot[contains(text(),'Renewal Opportunities')]")).getText();
    	return renewalOptyValue;
    
    }
    
    public String trimTheIdFromTheUrlForContractID() {
 
// Perform the click operation that opens new window
 
// Switch to new window opened
for(String winHandle : driver.getWindowHandles()){
    driver.switchTo().window(winHandle);
    }
	String url = driver.getCurrentUrl();
		String regex = "Contract/([a-zA-Z0-9]{18})";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        java.util.regex.Matcher matcher = pattern.matcher(url);
 
        if (matcher.find()) {
            return matcher.group(1);  // Return the matched contract ID
        }
 
        return null;
	}

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[normalize-space(.)='Next']")
	public WebElement next;

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='APXT_Redlining__Contract_Agreement__c.ContractOptions']")
	public WebElement APXT_Redlining__Contract_Agreement__c_ContractOptions;

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[@name='expandall']")
	public WebElement expandAll;

	@BooleanType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//lightning-input[@id='licenseeLogoId']//label/span[1]")
	public WebElement pleaseCheckToIncludeLicenseeLogoAndUsageAddendum;

	@BooleanType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//lightning-input[@id='informationAddendumId']//label/span[1]")
	public WebElement pleaseCheckToIncludeInformationSecurityAddendum;

	@BooleanType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//label[normalize-space(.)='All Affiliates']/span[1]")
	public WebElement allAffiliates;

	@TextType()
	@FindBy(xpath = "//input[@name='Authorized Business Units']")
	public WebElement authorizedBusinessUnitsValue;

	@ButtonType()
	@FindBy(xpath = "//button[@name='Manual Add']")
	public WebElement add;

	@TextType()
	@FindBy(xpath = "//div[@class='slds-rich-text-editor__textarea slds-grid ql-container']")
	public WebElement font;

	@ButtonType()
	@FindBy(xpath = "//button[@name='saveandclose']")
	public WebElement saveAndClose;
	
	public String getTheCurrenltWindowurl() {
	String windowUrl = driver.getCurrentUrl();
	return windowUrl;
	}
	
	
	
	 public String trimTheIdFromTheUrlForContractAgreement() {
    	/*for(String winHandle : driver.getWindowHandles()){
    		driver.switchTo().window(winHandle);
    	}*/
    	
	String url = driver.getCurrentUrl();
		String regex = "APXT_Redlining__Contract_Agreement__c/([a-zA-Z0-9]{18})";
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
        java.util.regex.Matcher matcher = pattern.matcher(url);
     
        System.out.println(regex);
        
        if (matcher.find()) {
            return matcher.group(1);  // Return the matched contract agreement ID
        }
 
        return null;
        }
        
        // To trim the text
        
        public String trimtext(String value){
        
        String expectedvalue = value.trim();
        
        return expectedvalue;
        
        }
        
        public void Approvaltab() {
              WebElement tabElement = driver.findElement(approvalXpath);
              tabElement.click();
       }
       
      
       
    public String ApprovalCount() {
    try {
        
        WebElement approveElement = driver.findElement(By.xpath("//span[@title='Approvals']"));
        String approveText = approveElement.getText();
        String approval = "true";
        return approval;

    }
    catch (Exception e) {
    String approval_f = "false";    
        return approval_f;
    }
    }
    
    String recallButton = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Recall Approval']";
    
    public void recall_button(){
    
     WebElement recall_Approval_Button = driver.findElement(By.xpath(recallButton));
     recall_Approval_Button.click();
    
    }
    }
 	
	
	
	
	
	

	 
	 
	 
