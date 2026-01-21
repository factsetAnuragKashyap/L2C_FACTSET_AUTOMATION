package pageobjects;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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
public class Factset_TrailMethod_Page 
{
	WebDriver driver;
	public static String currentURL;
	private static final Logger logg=Logger.getLogger(Factset_Account_Page.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public Factset_TrailMethod_Page(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public static String firstDateOfCurrentMonth()
	{
		LocalDate today = LocalDate.now();
        LocalDate firstDay = today.withDayOfMonth(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
        String formattedDate = firstDay.format(formatter);
        return formattedDate;
	}
	
	public static String get_First_Date_Of_CurrentMonth_NextYear() 
	{
    LocalDate today = LocalDate.now();
    LocalDate nextYear = today.plusYears(1); // Move to next year
    LocalDate firstDay = nextYear.withDayOfMonth(1);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy");
    return firstDay.format(formatter);
    }
	
	public static void main(String[] args)
	{
        System.out.println("First date of current month: " + firstDateOfCurrentMonth());
		System.out.println("Hello to Provar");
		System.out.println(get_First_Date_Of_CurrentMonth_NextYear());
	}

}
