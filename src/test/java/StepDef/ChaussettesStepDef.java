package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.ChaussettesPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ChaussettesStepDef {
	
	@Given("user in the home page of Chaussettest")
	public void user_in_the_home_page_of_chaussettest() throws Exception {
	    Config.driver=new ChromeDriver();
	    Config.maximizeWindow();
	   Config.driver.get(Utils.getProperty("Chaussettes_link"));
	}
	@When("user click on the subsubmenuproduit {string}")
	public void user_click_on_the_subsubmenuproduit(String subsubmenuproduit) throws Exception {
	   ChaussettesPage v=new ChaussettesPage();
	   v.clickOnsubsubmenu(subsubmenuproduit);
	}
	@Then("user is in the page of subsubmenuproduit {string}")
	public void user_is_in_the_page_of_subsubmenuproduit(String subsubmenuproduit) {
		 ChaussettesPage v=new ChaussettesPage();
		 v.verifmessage(subsubmenuproduit);
	}

}
