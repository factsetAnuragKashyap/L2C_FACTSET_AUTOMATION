package pageobjects;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@Page( title="L 2 C_ QLE Page Objects"                                
     , summary=""
     , relativeUrl=""
     , connection="L2CDev_SalesGen"
     )             
public class L2C_QLEPageObjects {
			WebDriver driver;
			
			/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
			
	public L2C_QLEPageObjects(WebDriver driver)
	{
		this.driver=driver;
	}
	
		/**
	 * Click on add product button in QLI page.
	 * @author Anurag Kashyap
	 * @param 
	 * @return
	 * @throws
	 */
	
	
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
	
	public void enterAnnualUnitPrice_Product3(String value) throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(12)').shadowRoot.querySelector('#content > div > div:nth-child(9)').click();");
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(6)').click();");
		Thread.sleep(3000);
		
        String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
	}
	
	public void clickOnAddButton_selectProductPage() throws InterruptedException{
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-product-lookup').shadowRoot.querySelector('#plSelectMore').click();");
		Thread.sleep(3000);
	}
	public void clickOnAddProductButton() throws InterruptedException
	{
		JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#mainButton').click();");
		Thread.sleep(3000);
	}
	
	public void enterSusbcriptionMonths(String value) throws InterruptedException {
	
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(6)').click();");
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(6)').click();");
		Thread.sleep(3000);
		
        String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
       
    }
    public void url() {
        // URL where the ID changes
        String url = "https://factset--l2cdev.sandbox.lightning.force.com/lightning/r/SBQQ__Quote__c/a2ddl000000ozQ5AAI/view?uid=174192760121934780";
        
        // Regular expression pattern to capture the ID (14 alphanumeric characters after 'a2ddl')
        String pattern = "/a2ddl\\w{14}/";

        // Compile the regular expression
        Pattern r = Pattern.compile(pattern);

        // Create a matcher for the URL
        Matcher m = r.matcher(url);

        // Check if a match is found
        if (m.find()) {
            // Extract the record ID (remove the surrounding slashes)
            String recordId = m.group(0).substring(1, m.group(0).length() - 1);
            System.out.println("Extracted Record ID: " + recordId);
        } else {
            System.out.println("No match found");
        }
    }
  


    public void enterAnnualDiscountPrice(String value) throws InterruptedException{
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(3)').shadowRoot.querySelector('#content > div > div:nth-child(10)').click();");
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(3)').shadowRoot.querySelector('#content > div > div:nth-child(10)').click();");
		Thread.sleep(3000);
    String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-discount').shadowRoot.querySelector('#discount').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
     
    
    }
    public void expandQLE() throws InterruptedException{
     JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.td.sf-le-table-cell.focusable.drawerContainer.sf-le-table-row.tappable').click();");
		Thread.sleep(3000);
    }
    public void verifyTheErrorIcon_IsDisplayed() throws InterruptedException {
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(12) > div > div > img');");
		Thread.sleep(3000);
    
    }
    public void clickOnSave_QLEPage() throws InterruptedException {
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(12)').shadowRoot.querySelector('#mainButton').click();");
		Thread.sleep(3000);
    }
    public void verifyTheErrorReason() throws InterruptedException {
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > div.drawer > sb-le-drawer').shadowRoot.querySelector('sb-row-drawer').shadowRoot.querySelector('#firstColumn').shadowRoot.querySelector('#g > div > sb-le-table-cell:nth-child(6)').shadowRoot.querySelector('#field').shadowRoot.querySelector('#me').click();");
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > div.drawer > sb-le-drawer').shadowRoot.querySelector('sb-row-drawer').shadowRoot.querySelector('#firstColumn').shadowRoot.querySelector('#g > div > sb-le-table-cell:nth-child(6)').shadowRoot.querySelector('#field').shadowRoot.querySelector('#me').click();");
    }
    public void verifyThePopUpErrorMessage() throws InterruptedException {
     JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#messages > sb-toast').shadowRoot.querySelector('#error_0 > div > h2');");
	
    }
    
    public void cloneThefirstLine() throws InterruptedException {
     JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#swipe-menu > sf-line-actions').shadowRoot.querySelector('#actionButton2').click();");
    }
    public void enterSusbcriptionMonthsForProductLine2(String value) throws InterruptedException {
	
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(7)').shadowRoot.querySelector('#content > div > div:nth-child(6)').click();");
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(7)').shadowRoot.querySelector('#content > div > div:nth-child(6)').click();");
				
        String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(7)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
       
    }
    public void enterTargetQunatity(String value) throws InterruptedException {
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(4)').click();");
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(4)').click();");
		Thread.sleep(3000);
        String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
    
    }
    public String actualErrorMessage;
     public void verifyTheErrorMessagePopUp (String expectedErrorMessage) throws Exception {
        // JavaScript to get the error message text from the shadow DOM
        String script = 
            "var messageElement = document.querySelector('#sbPageContainer').shadowRoot" +
            ".querySelector('#content > sb-line-editor').shadowRoot" +
            ".querySelector('#messages > sb-toast').shadowRoot" +
            ".querySelector('#error_0 > div > h2');" +
            "return messageElement ? messageElement.textContent.trim() : 'Error message not found';";
        // Execute the script to get the error message from the shadow DOM
        actualErrorMessage = (String) ((JavascriptExecutor) driver).executeScript(script);
        if(!expectedErrorMessage.equals(actualErrorMessage)) {
            throw new Exception("Error message mismatch! Expected: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
        
        }
        }
        public void verifyTheErrorReasonWithMessage (String expectedErrorMessage) throws Exception {
        // JavaScript to get the error message text from the shadow DOM
        String script = 
            "var messageElement = document.querySelector('#sbPageContainer').shadowRoot" +
            ".querySelector('#content > sb-line-editor').shadowRoot" +
            ".querySelector('#groupLayout').shadowRoot" +
            ".querySelector('#Group_').shadowRoot" +
            ".querySelector('#standardLines').shadowRoot" +
            ".querySelector('#droppableStandardRows > div.drawer > sb-le-drawer').shadowRoot" +
            ".querySelector('sb-row-drawer').shadowRoot" +
            ".querySelector('#firstColumn').shadowRoot" +
            ".querySelector('#g > div > sb-le-table-cell:nth-child(6)').shadowRoot" +
            ".querySelector('#field').shadowRoot" +
            ".querySelector('#me');" +
            "return messageElement ? messageElement.textContent.trim() : 'Message not found';";  // Extract and trim the message


        // Execute the script to get the error message from the shadow DOM
         String actualErrorMessage = (String) ((JavascriptExecutor) driver).executeScript(script);
        if(!expectedErrorMessage.equals(actualErrorMessage)) {
            throw new Exception("Error message mismatch! Expected: " + expectedErrorMessage + ", but got: " + actualErrorMessage);
        
        }
        
    }
     public String verifyTheErrorReasonWithMessag_e () throws Exception {
        // JavaScript to get the error message text from the shadow DOM
        String script = 
            "var messageElement = document.querySelector('#sbPageContainer').shadowRoot" +
            ".querySelector('#content > sb-line-editor').shadowRoot" +
            ".querySelector('#groupLayout').shadowRoot" +
            ".querySelector('#Group_').shadowRoot" +
            ".querySelector('#standardLines').shadowRoot" +
            ".querySelector('#droppableStandardRows > div.drawer > sb-le-drawer').shadowRoot" +
            ".querySelector('sb-row-drawer').shadowRoot" +
            ".querySelector('#firstColumn').shadowRoot" +
            ".querySelector('#g > div > sb-le-table-cell:nth-child(6)').shadowRoot" +
            ".querySelector('#field').shadowRoot" +
            ".querySelector('#me');" +
            "return messageElement ? messageElement.textContent.trim() : 'Message not found';";  // Extract and trim the message


        // Execute the script to get the error message from the shadow DOM
         String actualErrorMessage = (String) ((JavascriptExecutor) driver).executeScript(script);
        
        return actualErrorMessage;
        
    }
    
    public void enterSubscriptionTermsMonths(String value) throws InterruptedException {
    Thread.sleep(3000);
     String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#quoteInformation > div > sb-field-set-table').shadowRoot.querySelector('#thirdColumn').shadowRoot.querySelector('#g > div > sb-field-set-table-item:nth-child(1)').shadowRoot.querySelector('#field').shadowRoot.querySelector('#f > sb-input').shadowRoot.querySelector('#myinput');";

        // Execute JavaScript to get the target element
        WebElement targetElement = (WebElement) ((JavascriptExecutor) driver).executeScript(script);

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement != null) {
     
            targetElement.clear();  // Clear the existing value if necessary
            targetElement.sendKeys(value);  // Enter the value
        }
    }
    public void updateTheEnteredValueIn_QLEPage() throws InterruptedException {
     JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#content > div > div:nth-child(4)').click();");
		Thread.sleep(3000);
    }
    
    public void save_QLE() throws InterruptedException {
     JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(12)').shadowRoot.querySelector('#mainButton').click();");
		Thread.sleep(3000);
    }
    
    public void enterProductQunatityUsingIndex(int productIndex, String quantity) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
    // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div:nth-child(4)')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    

    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    Thread.sleep(3000);
    // Click on the quantity bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    executor.executeScript(finalJspathToClick+".click();");
    
    String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";
    WebElement targetElement1 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement1 != null) {
        	targetElement1.clear();  // Clear the existing value if necessary
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
        }
        	executor.executeScript(finalJspathToClick+".click();");
            Thread.sleep(2000); // Wait for the interaction to complete
            executor.executeScript(finalJspathToClick+".click();");
            
            WebElement targetElement2 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));
            targetElement2.sendKeys(quantity);  // Enter the value
            Thread.sleep(2000); 
             //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
    }
    
    public void enterProductBillingMonthsUsingIndex(int productIndex, String billingMonths) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
   
     // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div:nth-child(6)')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    
    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    // Wait for the page elements to be ready (you can also optimize/remove this based on actual page load behavior)
    Thread.sleep(3000);
    
    // Click on the billingMonths bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    executor.executeScript(finalJspathToClick+".click();");
    
    String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";
    WebElement targetElement1 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement1 != null) {
        	// Clear the existing value if necessary
            targetElement1.clear(); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
        }
            executor.executeScript(finalJspathToClick+".click();");
            Thread.sleep(2000); // Wait for the interaction to complete
            executor.executeScript(finalJspathToClick+".click();");   

            // Set value if the element is an input field (or any other element you want to interact with)
            WebElement targetElement2 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));
         	targetElement2.sendKeys(billingMonths);  // Enter the value
            Thread.sleep(2000); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
         
        
    
    }    
    public void enterProductAnnualizedUnitDiscountUsingIndex(int productIndex, String discount) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
   
     // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div:nth-child(10)')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    
    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    // Wait for the page elements to be ready (you can also optimize/remove this based on actual page load behavior)
    Thread.sleep(3000);
    
    // Click on the billingMonths bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    executor.executeScript(finalJspathToClick+".click();");
    
    String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-discount').shadowRoot.querySelector('#discount').shadowRoot.querySelector('#myinput');";
    WebElement targetElement1 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement1 != null) {
        	// Clear the existing value if necessary
            targetElement1.clear(); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
        }
            executor.executeScript(finalJspathToClick+".click();");
            Thread.sleep(2000); // Wait for the interaction to complete
            executor.executeScript(finalJspathToClick+".click();");   

            // Set value if the element is an input field (or any other element you want to interact with)
            WebElement targetElement2 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));
         	targetElement2.sendKeys(discount);  // Enter the value
            Thread.sleep(2000); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
         
        
    
    }    
    
        public void enterProductAnnualizedUnitPriceUsingIndex(int productIndex, String price) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
   
     // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div:nth-child(9)')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    
    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    // Wait for the page elements to be ready (you can also optimize/remove this based on actual page load behavior)
    Thread.sleep(3000);
    
    // Click on the billingMonths bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    executor.executeScript(finalJspathToClick+".click();");
    
   String script = 
            "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div.container.td.sf-le-table-cell.sf-le-table-row.focusable.right.editable.sf-has-focus.editMode > div.w > div > sb-input').shadowRoot.querySelector('#myinput');";
   WebElement targetElement1 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));

        // Set value if the element is an input field (or any other element you want to interact with)
        if (targetElement1 != null) {
        	// Clear the existing value if necessary
            targetElement1.clear(); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
        }
            executor.executeScript(finalJspathToClick+".click();");
            Thread.sleep(2000); // Wait for the interaction to complete
            executor.executeScript(finalJspathToClick+".click();");   

            // Set value if the element is an input field (or any other element you want to interact with)
            WebElement targetElement2 = (WebElement) ((JavascriptExecutor) driver).executeScript(String.format(script, indexOutput));
         	targetElement2.sendKeys(price);  // Enter the value
            Thread.sleep(2000); 
            //Click on Add product drop down to update the entered value
            executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(1)').shadowRoot.querySelector('#menuButton > paper-button').click();");
            Thread.sleep(5000);
    }    
    public void clickOnCloneProductUsingIndex(int productIndex) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
   
     // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#swipe-menu > sf-line-actions').shadowRoot.querySelector('#actionButton2')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    
    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    // Wait for the page elements to be ready (you can also optimize/remove this based on actual page load behavior)
    Thread.sleep(3000);
    
    // Click on the billingMonths bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    }
    
    public void clickOnEpandQLE_UsingIndex(int productIndex) throws InterruptedException{
    int indexOutput = 3 + (productIndex - 1) * 4;
   
     // JavaScript path to click on the quantity bar (to activate the input field)
    String clickValue = "document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(%s)').shadowRoot.querySelector('#content > div > div.td.sf-le-table-cell.focusable.drawerContainer.sf-le-table-row.tappable')";
    String finalJspathToClick = String.format(clickValue, indexOutput);
    
    // JavascriptExecutor to execute the JavaScript code
    JavascriptExecutor executor = (JavascriptExecutor) driver;

    // Wait for the page elements to be ready (you can also optimize/remove this based on actual page load behavior)
    Thread.sleep(3000);
    
    // Click on the billingMonths bar to activate the input field
    executor.executeScript(finalJspathToClick+".click();");
    Thread.sleep(2000); // Wait for the interaction to complete
    }
    public void clickOnCreateExhiitRecordIcon() throws InterruptedException {
    JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(19)').shadowRoot.querySelector('#content > div > div:nth-child(12) > div > div > a').click();");
		Thread.sleep(3000);
    }
    public String getTheBillingMonthsUsingIndex(int index){
    JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        // JS path to reach the nested element inside the shadow DOMs
       String jsPath = 
        "return document.querySelector('#sbPageContainer').shadowRoot" +
        ".querySelector('#content > sb-line-editor').shadowRoot" +
        ".querySelector('#groupLayout').shadowRoot" +
        ".querySelector('#Group_').shadowRoot" +
        ".querySelector('#standardLines').shadowRoot" +
        ".querySelector('#droppableStandardRows > sf-le-table-row:nth-child(7)')" +  // Use dynamic index here
        ".shadowRoot.querySelector('#content > div > div:nth-child(6) > div');";
        // Execute the script and get the element's text or value
        WebElement element = (WebElement) jsExecutor.executeScript(jsPath);

        // If you want to get the text or value of the element
        String elementText = element.getText(); // or use element.getAttribute("value") for input elements
    return elementText; 
    }
    public String billingMonthVlaue;
    
    public void pageRefresh() {
	driver.navigate().refresh();
	}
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
	public void clickOnAmendSubscriptionButton() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#actions > sb-custom-action:nth-child(3)').shadowRoot.querySelector('#mainButton').click();");
		Thread.sleep(3000);
	}
    public void clickOnAllProductsCheckBox_SubcriptionSelectionPage() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-subscription-lookup').shadowRoot.querySelector('#lookupLayout').shadowRoot.querySelector('#header').shadowRoot.querySelector('#selection').shadowRoot.querySelector('#g > div > sb-table-cell-select').shadowRoot.querySelector('#checkbox').shadowRoot.querySelector('#checkboxContainer').click();");
		Thread.sleep(3000);
	}
	public void clickOnAddAndClose_SubcriptionSelectionPage() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-subscription-lookup').shadowRoot.querySelector('#plSelect').click();");
		Thread.sleep(3000);
	}
	public void cloneTheProductInAmendsubscription() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row').shadowRoot.querySelector('#swipe-menu > sf-line-actions').shadowRoot.querySelector('#actionButton0').click();");
		Thread.sleep(3000);
	}
	public String getTheFirstErrorMessageInQLE_Page () {
	JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        // JS path to reach the nested element inside the shadow DOMs
       String jsPath = 
        "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#messages > sb-toast').shadowRoot.querySelector('#error_0 > div > h2:nth-child(2)')";
        // Execute the script and get the element's text or value
        WebElement element = (WebElement) jsExecutor.executeScript(jsPath);

        // If you want to get the text or value of the element
        String elementText = element.getText(); // or use element.getAttribute("value") for input elements
    return elementText; 
	}
	public String getTheSecondErrorMessageInQLE_Page () {
	JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        // JS path to reach the nested element inside the shadow DOMs
       String jsPath = 
        "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#messages > sb-toast').shadowRoot.querySelector('#error_0 > div > h2:nth-child(5)')";
        // Execute the script and get the element's text or value
        WebElement element = (WebElement) jsExecutor.executeScript(jsPath);

        // If you want to get the text or value of the element
        String elementText = element.getText(); // or use element.getAttribute("value") for input elements
    return elementText; 
	}
	public String getTheErrorReason() {
	JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;

        // JS path to reach the nested element inside the shadow DOMs
       String jsPath = 
        "return document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > div.drawer > sb-le-drawer').shadowRoot.querySelector('sb-row-drawer').shadowRoot.querySelector('#firstColumn').shadowRoot.querySelector('#g > div > sb-le-table-cell:nth-child(6)').shadowRoot.querySelector('#field').shadowRoot.querySelector('#me')";
        // Execute the script and get the element's text or value
        WebElement element = (WebElement) jsExecutor.executeScript(jsPath);

        // If you want to get the text or value of the element
        String elementText = element.getText(); // or use element.getAttribute("value") for input elements
    return elementText; 
	}
	public void clickOnQuickSaveAndContinue_aleart() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#productAlertModal').shadowRoot.querySelector('#dialog').shadowRoot.querySelector('#footer > div > paper-button').click();");
		Thread.sleep(3000);
	}
	public void clickOnContinueBtn_Aleart() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#productAlertModal').shadowRoot.querySelector('#continue > sb-i18n').click();");
		Thread.sleep(3000);
	}
	public void clickONExhibitRecordIcon_Prod4() throws InterruptedException {
	JavascriptExecutor executor=(JavascriptExecutor) driver;
		Thread.sleep(3000);
		executor.executeScript("document.querySelector('#sbPageContainer').shadowRoot.querySelector('#content > sb-line-editor').shadowRoot.querySelector('#groupLayout').shadowRoot.querySelector('#Group_').shadowRoot.querySelector('#standardLines').shadowRoot.querySelector('#droppableStandardRows > sf-le-table-row:nth-child(15)').shadowRoot.querySelector('#content > div > div:nth-child(12) > div > div > a').click();");
		Thread.sleep(3000);
	}
	public void uploadFile(String filePath1) throws AWTException, InterruptedException {
	Robot robot = new Robot();
	String filePath = "C:\\path\\to\\your\\file.txt";
        for (char c : filePath.toCharArray()) {
            int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
            if (KeyEvent.CHAR_UNDEFINED == keyCode) {
                throw new RuntimeException("Key code not found for character: " + c);
            }
            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
        }

        // Press Enter
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);

        Thread.sleep(2000);
    }
    
	@TextType()
	@FindBy(xpath = "//span[text()='Edit Calculated Price']")
	public WebElement RecordCalculated_Price_cField;
	@TextType()
	@FindBy(xpath = "//input[@name='Calculated_Price__c']")
	public WebElement RecordCalculated_Price_cField1;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordDelivery_Platform_cField2']")
	public WebElement RecordDelivery_Platform_cField2;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordAuthorized_Users_Third_party_or_specifie_cField']//textarea")
	public WebElement RecordAuthorized_Users_Third_party_or_specifie_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordTarget_Application_Purpose_cField']//textarea")
	public WebElement RecordTarget_Application_Purpose_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_Storage_cField']//button[@role=\"combobox\"]")
	public WebElement RecordData_Storage_cField;
	@TextType()
	@FindBy(xpath = "//flexipage-field[@data-field-id='RecordData_Consumer_Workflow_cField']//button[@role='combobox']")
	public WebElement RecordData_Consumer_Workflow_cField;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='SaveEdit']")
	public WebElement SaveEdit;
	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='Product_Exhibit__c.Return_To_Quote_Line_Editor']")
	public WebElement Product_Exhibit__c_Return_To_Quote_Line_Editor;

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[@name='SBQQ__Quote__c.Submit_Quote_With_Open_License_Validation']")
	public WebElement submitQuote;

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[normalize-space(.)='Save']")
	public WebElement Save_button;

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class, 'active') and contains(@class, 'open') and (contains(@class, 'forceModal') or contains(@class, 'uiModal'))][last()]//button[normalize-space(.)='Finish']")
	public WebElement Finish_button;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[normalize-space(.)='Approvals']")
	public WebElement approvals;
	@LinkType()
	@FindBy(xpath = "//lightning-primitive-cell-factory[@data-label='Approval Rule Name']//span[@part='formatted-rich-text']")
	public WebElement sbaa__Approver__c;
	@LinkType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//a[@id='window']")
	public WebElement VerifyThe_OrderCreated;
    
}