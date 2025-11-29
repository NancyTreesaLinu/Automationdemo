package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsFBLogin {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		}

	@Test
	public void loginFb()
	{
		driver.findElement(By.xpath("//*[contains(@id,'email')]")).sendKeys("abcd123@gmail.com");
		driver.findElement(By.xpath("//*[contains(@name,'pass')]")).sendKeys("abcd@1234");
		driver.findElement(By.xpath("//*[contains(@type,'submit')]")).click();
	}

}
