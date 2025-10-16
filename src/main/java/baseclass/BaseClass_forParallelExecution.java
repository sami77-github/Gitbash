package baseclass;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.tekpyramid.vtiger.databaseutility.DatabaseUtility;
import com.tekpyramid.vtiger.fileutility.PropertiesUtility;
import com.vtigerpractive.ObjectRepository.HomePage;
import com.vtigerpractive.ObjectRepository.LoginPage;

public class BaseClass_forParallelExecution {
	public WebDriver driver=null;
	DatabaseUtility db = new DatabaseUtility();
	PropertiesUtility pu = new PropertiesUtility();
	public HomePage hp=null;
	
	@BeforeSuite
	public void connectToDB() throws IOException, SQLException {
		db.getConnectToDataBase();
	}
	
	@Parameters("BROWSER")
	@BeforeClass
	public void launchBrowser(String browser) throws IOException {
		String URL = pu.getDatafromProperties("url");
//		String BROWSER = pu.getDatafromProperties("browser");
		
		String BROWSER = browser;
		if(BROWSER.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}
		
		else if(BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(URL);
		hp=new HomePage(driver);
	}

	@BeforeMethod
	public void login() throws IOException {
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp();
	}
	
	@AfterMethod
	public void logout() throws InterruptedException {
		Thread.sleep(500);
		hp.getSignOutImg().click();
		hp.getSignOutBtn().click();
	}
	
	
	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
	
	
	@AfterSuite
	public void closeConnWithBD() throws SQLException {
        db.closeDataBaseConnection();
	}
}
