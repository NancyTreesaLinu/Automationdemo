package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsRediffMailLogin {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		}
   @Test
  public void loginrediffmail() {
	driver.findElement(By.xpath("//*[contains(@id,'login1')]")).sendKeys("Anju123@gmail.com");
	driver.findElement(By.xpath("//*[contains(@name,'passwd')]")).sendKeys("ammu@12");
	driver.findElement(By.xpath("//*[contains(@name,'proceed')]")).click();
			
}

}
