package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	

@Given("user in the home page of Decathlon")
public void user_in_the_home_page_of_decathlon() throws Exception {
	Config.driver=new ChromeDriver();
   Config.maximizeWindow();
  Config.driver.get(Utils.getProperty("Decathlon_link"));
   
}
@When("user click in menu {string} and click in submenu {string}")
public void user_click_in_menu_and_click_in_submenu(String menuname, String submenuname) {
    HomePage a=new HomePage();
    a.ClickOnMenu(menuname, submenuname);
}
@Then("user is in the page that containes messsage {string}")
public void user_is_in_the_page_that_containes_messsage(String messagesubmenu) {
   HomePage s=new HomePage();
   s.verif(messagesubmenu);
}


}
