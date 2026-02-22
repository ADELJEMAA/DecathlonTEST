package Helper;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

public class Config {
	public static WebDriver driver;
	
	public static void maximizeWindow() {
		Config.driver.manage().window().maximize();
	}
	public static void attente (int s) {
	Config.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(s));
}
}
