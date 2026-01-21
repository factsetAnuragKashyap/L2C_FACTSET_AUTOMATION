package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@SalesforcePage( title="record_flexipage__dynamicHighlights"                                
               , summary=""
               , connection="L2CDev_SalesGen"
               , object=""
     )             
public class record_flexipage__dynamicHighlights {

	@ButtonType()
	@FindBy(xpath = "//div[contains(@class,'active') and contains(@class,'oneContent')]//button[normalize-space(.)='Edit Quote Lines']")
	public WebElement editQuoteLines;
	
}
