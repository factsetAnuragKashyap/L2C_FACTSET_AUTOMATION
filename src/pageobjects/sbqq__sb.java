package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;
import com.provar.core.testapi.annotations.SteelBrickBy.Facet;

@SalesforcePage( title="Sbqq__sb"                                
               , summary=""
               , page="sb"
               , namespacePrefix="SBQQ"
               , object=""
               , connection="L2CUAT_SalesGen"
     )             
public class sbqq__sb {

	@PageRow()
	public static class Group1Lines {

		@ButtonType()
		@SteelBrickBy(pageGroupName = "Group1", customAction = "Clone Line")
		public WebElement cloneLine;
	}

	@SteelBrickBy(locatorType = "XPath", pageGroupName = "Group1", pageTableRow = "//sf-standard-table[@id=\"standardLines\"]")
	@PageTable(firstRowContainsHeaders = false, row = Group1Lines.class)
	public List<Group1Lines> group1Lines;
	
}
