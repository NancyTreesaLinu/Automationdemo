package testngpkg;
    import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;
	public class ActionsClassPgm {
	
		ChromeDriver driver;
		
		@BeforeTest
		public void setUp() {
			driver=new ChromeDriver();
			driver.get("https://demo.guru99.com/test/simple_context_menu.html");
			driver.manage().window().maximize();
		}
		
		@Test
		public void buttonPress() throws Exception {
			WebElement rightClick=driver.findElement(By.xpath("/html/body/span"));
			Actions act=new Actions(driver);
			act.contextClick(rightClick).perform();
			//Thread.sleep(2000);
			
			driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]")).click();
			
			Alert a=driver.switchTo().alert();
			Thread.sleep(2000);
			a.accept();
			
			WebElement dClick=driver.findElement(By.xpath("/html/body/button"));
			act=new Actions(driver);
			act.doubleClick(dClick).perform();
			Alert b=driver.switchTo().alert();
			String text=b.getText();
			Thread.sleep(2000);
			b.accept();
			
			System.out.println(text);
			
		}
		
		
		

	}