package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger; //Log4j
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

//public static WebDriver driver; //for capture screenshot make it static other wise remove static
	public WebDriver driver;
	public Logger logger; // Log4j
	public Properties p;

	@BeforeClass()
	@Parameters({ "browser" })
	public void setup(String br) throws IOException {
		FileReader file = new FileReader(
				"C:\\Users\\Vigne\\eclipse-workspace\\SwagLabs\\src\\test\\resources\\config.properties");
		p = new Properties();
		p.load(file);
		switch (br) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("Invalid broswer");
		}
//		driver.manage().deleteAllCookies();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get(p.getProperty("appURL")); // reading url from properties file.
//		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}

//	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void tearDown() {
		driver.quit();
	}

	// Screenshot
	public File captureScreen(String tname) throws IOException {

	    String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File sourceFile = ts.getScreenshotAs(OutputType.FILE);

	    File targetFilePath = new File("C:\\Users\\Vigne\\eclipse-workspace\\SwagLabs\\screenshots\\"+timeStamp+".png");
	    		

//	    File targetFile = new File(targetFilePath);


	    // Copy file properly
	    FileUtils.copyFile(sourceFile, targetFilePath);

	    return targetFilePath;
	}
}