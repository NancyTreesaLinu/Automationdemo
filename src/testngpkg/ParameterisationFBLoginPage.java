package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationFBLoginPage {
	

		ChromeDriver driver;
		
		@BeforeTest
		public void setUp() {
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			}

		@Parameters({"username","passwd"})
		
		@Test
		public void loginFb(String username,String passwd) {
			driver.findElement(By.name("email")).sendKeys("username");
			driver.findElement(By.name("pass")).sendKeys("psswd");
			driver.findElement(By.name("login")).click();
		}
	}


