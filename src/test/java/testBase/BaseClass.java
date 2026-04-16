package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@Parameters({"browser","os"})
	@BeforeClass(groups= {"sanity","regression","master","DataDriven"})
	public void setUp(String br,String os) throws IOException, URISyntaxException {
		FileReader fs=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(fs);
		logger=LogManager.getLogger(this.getClass());//log4j2 loads here
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities=new DesiredCapabilities();
			
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			}else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}else {
				System.out.println("Invalid OS");
			}
			
			switch(br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			default:
				System.out.println("No Matching Browser Name");
				return;
			}
			
			driver=new RemoteWebDriver(new URI("http://10.200.186.115:4444/wd/hub").toURL(),capabilities);
		}
		
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			
	
			switch(br.toLowerCase()){
			case "chrome":
				driver=new ChromeDriver();
				break;
			case "edge":
				driver=new EdgeDriver();
				break;
			case "firefox":
				driver=new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid Browser Name");
				return;
			}
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(p.getProperty("appURL"));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"sanity","regression","master","DataDriven"})
	public void tearDown() {
		driver.quit();
	}
	
	public String randomString() {
		String generatedString=RandomStringUtils.secure().nextAlphabetic(5);
		return generatedString;
	}
	
	public String randomNumber() {
		String generatedNumber=RandomStringUtils.secure().nextNumeric(3);
		return generatedNumber;
	}
	
	public String randomAlphaNumeric() {
		String generatedString=RandomStringUtils.secure().nextAlphabetic(5);
		String generatedNumber=RandomStringUtils.secure().nextNumeric(3);
		return generatedString+"#"+generatedNumber;
	}

	public String capturScreenshot(String tname) {
		String timestamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot) driver;
		File sourcePath=ts.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timestamp+".png";
		File targetFile=new File(targetFilePath);
		sourcePath.renameTo(targetFile);
		return targetFilePath;
	}
}
