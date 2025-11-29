package locator;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffProgram {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
@Test
         public void linkCountRediff () {
         List<WebElement> lin=driver.findElements(By.tagName("a"));
		 int linkCountRediff=lin.size();
		  System.out.println("Total Number of Links Present="+linkCountRediff);
}
}
