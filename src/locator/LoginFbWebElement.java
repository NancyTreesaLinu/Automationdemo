package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFbWebElement {


		ChromeDriver driver;
			
			@Before
			public void setUp() {
				driver=new ChromeDriver();
				driver.get("https://www.facebook.com/");
				driver.manage().window().maximize();
				}

			@Test
			public void loginFb(){
				WebElement userName=driver.findElement(By.xpath("//*[contains(@name,'email')]"));
				userName.sendKeys("nancytreesalinu@gmail.com");
				driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("abc@1234");
				driver.findElement(By.xpath("//button[@name='login']")).click();
			}

	}
