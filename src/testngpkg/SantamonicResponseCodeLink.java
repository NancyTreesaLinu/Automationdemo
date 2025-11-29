package testngpkg;
import java.net.HttpURLConnection;
	import java.net.URI;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;
public class SantamonicResponseCodeLink 
{
	ChromeDriver driver;
    String link="https://santamonicaedu.in/";
	@BeforeTest
	public void start(){
		driver=new ChromeDriver();
			driver.get("https://santamonicaedu.in/");
			driver.manage().window().maximize();}
		@Test
		public void linkCount()
		{
			List<WebElement> lu=driver.findElements(By.tagName("a"));
			int linkCnt=lu.size();
			System.out.println("Total number of Links: "+linkCnt);
			}
		
		@Test
		public void responseCode() throws Exception
		{
			URI ob2=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob2.toURL().openConnection();
			int responseCode=con.getResponseCode();
			System.out.println("Response code: "+responseCode);
			
			if(responseCode==404)
			{
				System.out.println("Broken link");
			}
			else
			{
				System.out.println("No Broken Links");
			}
		}
		@AfterTest
		public void end()
		{
			driver.close();
		}
		}



