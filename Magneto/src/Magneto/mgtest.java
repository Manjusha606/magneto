package Magneto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class mgtest {
	
	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(" https://magento.softwaretestingboard.com/");
	}

	@Test
	public void createAccount() {
		driver.findElement(By.linkText("Create an Account")).click();
		
		driver.findElement(By.id("firstname")).sendKeys("TestFirst");
		driver.findElement(By.id("lastname")). sendKeys("testuser" + System.currentTimeMillis() + "@gmail.com");
		 driver.findElement(By.id("password")).sendKeys("Test@12345");
		 driver.findElement(By.id("password-confirmation")).sendKeys("Test@12345");
		 
		 driver.findElement(By.cssSelector("button[title='Create an Account']")).click();
    }
	
	@AfterClass
    public void tearDown() {
        driver.quit();
    }

		
		
	}

