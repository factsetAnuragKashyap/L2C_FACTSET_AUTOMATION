package pageobjects;


import java.awt.AWTException;
import java.time.Duration;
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
public class CommonUtils {

	WebDriver driver;
	public static String currentURL;
	private static final Logger logg=Logger.getLogger(CommonUtils.class.getName());

	/**
	 * ____________________________________________________Utility Methods_________________________________________________________________________
	 * ____________________________________________________________________________________________________________________________________________
	 **/
	public CommonUtils(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void pageRefresh() {
	driver.navigate().refresh();
	}
	public String getTheCurrenltWindowurl() {
	String windowUrl = driver.getCurrentUrl();
	return windowUrl;
	}
	public String trimTheIdFromTheUrl() {
	String url = getTheCurrenltWindowurl();
		Pattern pattern = Pattern.compile("a2ddl\\w+");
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
	
	
}
