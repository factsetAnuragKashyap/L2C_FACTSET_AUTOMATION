package pageobjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.provar.core.testapi.annotations.*;
import com.provar.core.testapi.annotations.SteelBrickBy.Facet;

@SalesforcePage( title="L 2 C_ Edit_ Quote Page"                                
               , summary=""
               , page="sb"
               , namespacePrefix="SBQQ"
               , object=""
               , connection="SystemAdmin_Dev"
     )             
public class L2C_Edit_QuotePage {

	@ButtonType()
	@SteelBrickBy(customAction = "Add Products")
	public WebElement addProducts;
	@TextType()
	@SteelBrickBy(fieldSetTableItem = "itemLabel")
	public WebElement searchProducts;
	@PageRow()
	public static class ProductSelectionLines {

		@BooleanType()
		@SteelBrickBy(fieldSetTableItem = "checkbox")
		public WebElement checkbox;
	}
	@SteelBrickBy(locatorType = "XPath", pageTableRow = "//sb-lookup-layout[@id=\"lookupLayout\"]")
	@PageTable(firstRowContainsHeaders = false, row = ProductSelectionLines.class)
	public List<ProductSelectionLines> productSelectionLines;
	@ButtonType()
	@SteelBrickBy(customAction = "plSelectMore")
	public WebElement add;
	@PageRow()
	public static class Group1Lines {
	}
	@SteelBrickBy(locatorType = "XPath", pageGroupName = "Group1", pageTableRow = "//sf-standard-table[@id=\"standardLines\"]")
	@PageTable(firstRowContainsHeaders = false, row = Group1Lines.class)
	public List<Group1Lines> group1Lines;
	@TextType()
	@FindBy(xpath = "//sb-product-alert[@id='productAlertModal']//sb-dialog[@id='dialog']//header[@id='header']")
	public WebElement Alert;
	
}
