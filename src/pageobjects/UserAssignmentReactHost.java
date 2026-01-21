package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;

@SalesforcePage( title="UserAssignmentReactHost"                                
               , summary=""
               , connection="L2CUAT_salesOps"
               , auraComponent="UserAssignmentReactHost"
               , namespacePrefix=""
     )             
public class UserAssignmentReactHost {

	@PageFrame()
	public static class Frame {

		@TextType()
		@FindBy(xpath = "//input[@placeholder='Search for a Contact...']")
		public WebElement searchForAContactInTrail;
		@LinkType()
		@FindBy(xpath = "//*[@role='button']//*[text()='Spin-Off Trials']")
		public WebElement spinOffTrials;
		@ButtonType()
		@FindBy(xpath = "(//*[text()='Select Target Quote']/following::button)[1]")
		public WebElement SELECT_TARGET_QUOTE;
	}

	@FindBy(xpath = "//div[contains(@class, \"lightningContainer\")]//iframe")
	public Frame frame;
	
}
