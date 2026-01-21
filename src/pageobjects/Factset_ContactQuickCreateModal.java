package pageobjects;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@SalesforcePage( title="Contact Quick Create Modal"                                
               , summary=""
               , connection="Dev"
               , auraComponent="ContactQuickCreateModal"
               , namespacePrefix=""
     )             
public class Factset_ContactQuickCreateModal 
{
	public static void call001() {
        // The input URL string
        String url = "https://factset--l2cuat.sandbox.lightning.force.com/lightning/r/SBQQ__Quote__c/a2dWe0000006LWPIA2/view";
        
        // Regular expression to match the Account ID pattern (16-character alphanumeric string)
        String regex = "([a-zA-Z0-9]{15,18})/view";
        
        // Compile the regex and create a matcher for the URL
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);
        
        // Check if the pattern is found and extract the Account ID
        if (matcher.find()) {
            String accountId = matcher.group(1); // Group 1 contains the Account ID
            System.out.println("Extracted Account ID: " + accountId);
        } else {
            System.out.println("Account ID not found.");
        }
    }
    
    public static void main(String[] args) 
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

        System.out.println("XPath for current date: " + currentDatePath);
        System.out.println("XPath for previous day: " + previousDayPath);
        System.out.println("XPath for last day of month: " + lastDayPath);
        System.out.println("XPath for next day after last date: " + nextDayPath);
        
        LocalDate currentDate1 = LocalDate.now();
        String actualDate = "5/24/2025";
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("M/d/yyyy");

        try {
            LocalDate parsedDate = LocalDate.parse(actualDate, formatter1);
            if (parsedDate.equals(currentDate1)) {
                System.out.println("The actual date matches the current date.");
            } else {
                System.out.println("The actual date does NOT match the current date.");
                System.out.println("Current date: " + currentDate1);
                System.out.println("Actual date: " + parsedDate);
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format: " + actualDate);
        }
    }

	/**
	 * __________________________________________________________Locators__________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	@TextType()
	@FindBy(xpath = "(//label[text()='First Name']/following::input)[1]")
	public WebElement First_Name;
	@TextType()
	@FindBy(xpath = "(//label[text()='Last Name']/following::input)[1]")
	public WebElement Last_Name;
	@TextType()
	@FindBy(xpath = "(//label[text()='Email']/following::input)[1]")
	public WebElement Email;
	@BooleanType()
	@FindBy(xpath = "(//span[text()='Add Domain to Account']/following::input)[1]")
	public WebElement Add_Domain_To_Account;
	@ButtonType()
	@FindBy(xpath = "//*[contains(@class,'footer')]//button[text()='Save']")
	public WebElement Save;
	
}
