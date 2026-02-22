package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class ChaussettesPage {
	
	@FindBy (id="didomi-notice-agree-button")
	WebElement btnaccept;
	
		
	@FindBy (xpath="/html/body/main/div[1]/div/os-catalog-controller/div[2]/div/os-product-list/ul/li/os-product-card/article/div[2]/header/a/h2")
	List<WebElement> produits;
	
		
	@FindBy (xpath="/html/body/main/section/div[2]/section/div[1]/div/div[2]/div[1]/h1")
	WebElement verifproduit;
	
	public ChaussettesPage () {
		PageFactory.initElements(Config.driver, this);
	}
public void clickOnsubsubmenu (String Produitname) throws Exception{
	btnaccept.click();
	Config.attente(10);
	try {
		for(WebElement produit:produits) {
			((JavascriptExecutor) Config.driver).executeScript("arguments[0].scrollIntoView({block: 'center'});",produit); 
			System.out.println("test");
			Thread.sleep(3000);
			System.out.println(produit.getText());
			
			if(produit.getText().contains(Produitname)) {
				produit.click();
			}
		}
}catch (Exception e) {
	// TODO: handle exception
}
}
public void verifmessage (String subsubmenupro) {
	String ActualText=verifproduit.getText();
	Assert.assertEquals(subsubmenupro, ActualText);
}
}
