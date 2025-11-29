package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPg {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/Nancy/OneDrive/Desktop/alert.html");
		driver.manage().window().maximize();
		}
@Test
public void alterHandling() throws Exception {
   WebElement displayButton=driver.findElement(By.xpath("/html/body/input[1]"));
   displayButton.click();
   Thread.sleep(3000);
   Alert a=driver.switchTo().alert();
   String altertext=a.getText();
   System.out.println(altertext);
   a.accept();// accept(), dismiss()
   WebElement firstName=driver.findElement(By.xpath("/html/body/input[2]"));
  firstName.sendKeys("Nancy Treesa");
  WebElement lastName=driver.findElement(By.xpath("/html/body/input[3]"));
  lastName.sendKeys("Linu");
}

}
