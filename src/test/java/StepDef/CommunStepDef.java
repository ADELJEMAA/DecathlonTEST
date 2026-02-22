package StepDef;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import Helper.Config;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class CommunStepDef {
	
	@After
	public void tearDown (Scenario sc) {
		if(sc.isFailed()) {
			File screenShotSource=((TakesScreenshot)Config.driver).getScreenshotAs(OutputType.FILE);
			String x =sc.getName().replace(" ", "_");
			File screenshotDestination=new File ("C:\\Users\\HP\\eclipse-workspace\\Adel-Decathlon\\Failures\\"+x+".png");
			try {
				FileUtils.copyFile(screenShotSource, screenshotDestination);
			}catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

}
