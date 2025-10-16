package baseclass_grorpexecution;

import java.io.IOException;
import java.sql.SQLException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.tekpyramid.vtiger.databaseutility.DatabaseUtility;
import com.tekpyramid.vtiger.fileutility.PropertiesUtility;
import com.vtigerpractive.ObjectRepository.HomePage;
import com.vtigerpractive.ObjectRepository.LoginPage;

public class BaseClass {
	public WebDriver driver=null;
	DatabaseUtility db = new DatabaseUtility();
	PropertiesUtility pu = new PropertiesUtility();
	public HomePage hp=null;
	
	@BeforeSuite(alwaysRun = true)
	public void connectToDB() throws IOException, SQLException {
		db.getConnectToDataBase();
	}
	
	@BeforeClass(alwaysRun = true)
	public void launchBrowser() throws IOException {
		String URL = pu.getDatafromProperties("url");
		String BROWSER = pu.getDatafromProperties("browser");
		if(BROWSER.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get(URL);
		hp=new HomePage(driver);
	}

	@BeforeMethod(alwaysRun = true)
	public void login() throws IOException {
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp();
	}
	
	@AfterMethod(alwaysRun = true)
	public void logout() throws InterruptedException {
		Thread.sleep(500);
		hp.getSignOutImg().click();
		hp.getSignOutBtn().click();
	}
	
	
	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
	}
	
	
	@AfterSuite(alwaysRun = true)
	public void closeConnWithBD() throws SQLException {
        db.closeDataBaseConnection();
	}
}
