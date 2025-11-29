package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginrediff {
	
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		}

   @Test
   public void loginrediffmail() {
		driver.findElement(By.id("login1")).sendKeys("abc@minil.com");
		driver.findElement(By.name("passwd")).sendKeys("abc@123");
		driver.findElement(By.name("proceed")).click();
	}

}
