import static org.testng.Assert.assertEquals;

import java.awt.Desktop.Action;
import java.nio.channels.Selector;
import java.sql.Driver;
import java.sql.DriverManager;
import java.time.Duration;
import java.util.Random;

import javax.print.DocFlavor.STRING;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriverCommandExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import net.bytebuddy.agent.builder.AgentBuilder.CircularityLock.Global;

public class MYTEST {
	WebDriver driver = new ChromeDriver();

	String mywebsite = "https://automationteststore.com/";
	String[] firstname = { "AHMED", "THAER", "ATHEER", "THAMER", "SARA", "MUNA", "SHAMS", "HEDAYA" };
	String[] lastname = { "FERAS", "AHMED", "NASER", "OMAR" };

	Random rand = new Random();
	String GlobalUserName = "";
	String GLOBELUserNameForTheLogin = "";
	String password = "ILOVEMOM";

	@BeforeTest
	public void mysetup() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get(mywebsite);

	}

	@Test(priority = 1)
	public void signup() throws InterruptedException {
		int RandomIndexForTheFirstName = rand.nextInt(firstname.length);
		int RandomIndexForTheLastName = rand.nextInt(lastname.length);
		String UserFirstName = firstname[RandomIndexForTheFirstName];
		String UserLastName = lastname[RandomIndexForTheLastName];
		int RandomNumberForTheEmail = rand.nextInt(23456789);
		String DomainName = "@gmail.com";
		String email = UserFirstName + UserLastName + RandomNumberForTheEmail + DomainName;
		WebElement login = driver.findElement(By.linkText("Login or register"));
		login.click();
		WebElement signupbutton = driver.findElement(By.xpath("//button[@title='Continue']"));
		signupbutton.click();
		Thread.sleep(2000);

		WebElement FirstNameInput = driver.findElement(By.id("AccountFrm_firstname"));
		FirstNameInput.sendKeys(UserFirstName);
		GlobalUserName=UserFirstName;
		WebElement LastNameInput = driver.findElement(By.id("AccountFrm_lastname"));
		LastNameInput.sendKeys(UserLastName);

		WebElement EmailInput = driver.findElement(By.id("AccountFrm_email"));
		EmailInput.sendKeys(email);

		WebElement AdressInput = driver.findElement(By.id("AccountFrm_address_1"));
		AdressInput.sendKeys("tlaa al ali");
		WebElement CityInput = driver.findElement(By.id("AccountFrm_city"));
		CityInput.sendKeys("Capital city");
		WebElement CountryInput = driver.findElement(By.id("AccountFrm_country_id"));

		Select selector1 = new Select(CountryInput);
		int randomcountry = rand.nextInt(1, 240);
		selector1.selectByIndex(randomcountry);
		Thread.sleep(3000);
		WebElement zoneidinput = driver.findElement(By.id("AccountFrm_zone_id"));
		Select selector2 = new Select(zoneidinput);
		int randomstate = rand.nextInt(1, 6);
		selector2.selectByIndex(randomstate);
		WebElement postalcodeinput = driver.findElement(By.id("AccountFrm_postcode"));
		postalcodeinput.sendKeys("13310");

		WebElement LoginNameInput = driver.findElement(By.id("AccountFrm_loginname"));
		String LocalUserName = UserFirstName + UserLastName + RandomNumberForTheEmail;
		LoginNameInput.sendKeys(LocalUserName);
		GLOBELUserNameForTheLogin=LocalUserName;
		WebElement PasswordInput = driver.findElement(By.id("AccountFrm_password"));
		PasswordInput.sendKeys(password);
		WebElement ConfirmPasswordInput = driver.findElement(By.id("AccountFrm_confirm"));
		ConfirmPasswordInput.sendKeys(password);
		WebElement Agreecheckbox = driver.findElement(By.id("AccountFrm_agree"));
		Agreecheckbox.click();
		WebElement continuebutton = driver.findElement(By.xpath("//button[@title='Continue']"));
		continuebutton.click();

		Thread.sleep(3000);

	}

	@Test(priority = 2)
	public void Logout() throws InterruptedException {

		WebElement UserNav = driver.findElement(By.id("customernav"));
		Actions action = new Actions(driver);
		action.moveToElement(UserNav).perform();

		Thread.sleep(2000);

	    driver.findElement(By.linkText("NOT "+GlobalUserName+"? Logoff")).click();
		Thread.sleep(3000);
		String LOGOUTURL="https://automationteststore.com/index.php?rt=account/logout";
		driver.get(LOGOUTURL);
		
	}

	@Test(priority = 3)
	public void Login() throws InterruptedException {
		driver.findElement(By.linkText("Login or register")).click();
		
		WebElement Logininput=driver.findElement(By.id("loginFrm_loginname"));
		Logininput.sendKeys(GLOBELUserNameForTheLogin);
		WebElement Passwordinput= driver.findElement(By.id("loginFrm_password"));
		Passwordinput.sendKeys(password);
		WebElement Loginbutton= driver.findElement(By.xpath("//button[@title='Login']"));
		Loginbutton.click();

	}
	
	@Test(priority=4)
	public void AddItemToTheCart() throws InterruptedException {
	
	String[] websiteForTheItem = {
		    "https://automationteststore.com/index.php?rt=product/category&path=68",
		    "https://automationteststore.com/index.php?rt=product/category&path=43",
		    "https://automationteststore.com/index.php?rt=product/category&path=49",
		    "https://automationteststore.com/index.php?rt=product/category&path=58",
		    "https://automationteststore.com/index.php?rt=product/category&path=52",
		    "https://automationteststore.com/index.php?rt=product/category&path=65",
		    "https://automationteststore.com/index.php?rt=product/category&path=36"
		};
		int randomindex=rand.nextInt(websiteForTheItem.length);
		driver.get(websiteForTheItem[randomindex]);
		WebElement ListofItem=driver.findElement(By.cssSelector(".thumbnails.row"));
		int totalnumberofitem =ListofItem.findElements(By.tagName("li")).size();
		int RandomIndexForTheItem=rand.nextInt(totalnumberofitem);
		Thread.sleep(2000);
		ListofItem.findElements(By.tagName("li")).get(RandomIndexForTheItem).click();
		WebElement container =driver.findElement(By.cssSelector(".thumbnails.grid.row.list-inline"));
		int numberofproducts=container.findElements(By.cssSelector(".col-md-3.col-sm-6.col-xs-12")).size();
		int randimindexfortheproduct=rand.nextInt(numberofproducts);
		container.findElements(By.cssSelector(".col-md-3.col-sm-6.col-xs-12")).get(randimindexfortheproduct).click();
		WebElement ullist=driver.findElement(By.className("productpagecart"));
		int liitem=ullist.findElements(By.tagName("li")).get(0).findElements(By.tagName("span")).size();
		if(liitem>0) {
			
			driver.get(mywebsite);
			System.out.println("sorry the item out of the stock");
			String Expectedresuilt="https://automationteststore.com/";
			String actualresuilt=driver.getCurrentUrl();
			Assert.assertEquals(actualresuilt, Expectedresuilt, "soso");

		}
		else {
			driver.findElement(By.className("cart")).click();
			Thread.sleep(2000);
			String actualresuilt=driver.findElement(By.className("heading1")).getText();
			String Expectedresuilt="shopping cart";
			Assert.assertEquals(actualresuilt, Expectedresuilt.toUpperCase());
			boolean exptectedvalueforcheckout=false;
			boolean actualvalueforcheckout=driver.findElement(By.id("cart_checkout1")).isDisplayed();
			assertEquals(actualvalueforcheckout, exptectedvalueforcheckout, "soso hi");
			
			
			
		}		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
