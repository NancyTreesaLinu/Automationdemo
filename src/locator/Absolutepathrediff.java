package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absolutepathrediff {

ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		}
   @Test
  public void loginrediffmail() {
	driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div[2]/div[2]/form/div[1]/div/input")).sendKeys("Ammu123@gmail.com");
	driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div[2]/div[2]/form/div[2]/div/input")).sendKeys("ammu@12");
	driver.findElement(By.xpath("/html/body/div[2]/div[1]/div/div[2]/div[2]/form/button")).click();
			
}

}
