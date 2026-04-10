package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {
	
    public static WebDriver driver;
    public Logger logger;
    public Properties p;
	
	@BeforeClass
	@Parameters({"os", "browser"})
	public void setup(@Optional("windows") String os, @Optional("chrome") String br) throws IOException {
		
		FileReader file = new FileReader("src/test/resources/config.properties");
		p = new Properties();
		p.load(file);
		
		logger=LogManager.getLogger(this.getClass());
		
		//remote
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN11);
				
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}
			else {
				System.out.println("No matching OS");
			}
			
			//browser
			
			switch(br.toLowerCase())
			{
			case "chrome":capabilities.setBrowserName("chrome");break;
			case "edge" : capabilities.setBrowserName("MicrosoftEdge"); break;
			default:System.out.println("No Matching Browser");
			}
			
			driver=new RemoteWebDriver(new URL(p.getProperty("gridURL")), capabilities);;

		}
		
		//Local Execution
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase()) 
			{
			case "chrome":
			driver = new ChromeDriver();
			break;
			case "edge":
			driver =new EdgeDriver();
			break;
			default:System.out.println("Invalid browser name");
			break;
			}
			
		}
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//driver.get("https://tutorialsninja.com/demo/");
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
