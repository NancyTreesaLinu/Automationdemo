package locator;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.Test;

public class ResponseCodePg {
	
	String link="https://www.facebook.com";
@Test
public void responseCode() throws Exception{
URI ob=new URI(link);
 HttpURLConnection Con=(HttpURLConnection)ob.toURL().openConnection();
 int responsecode=Con.getResponseCode();
  System.out.println(responsecode);
  if(responsecode==200) 
  {
	  System.out.println(link+"----------> is a successful link");
  }
  else if(responsecode==404) 
  {
	  System.out.println("Broken Link");
  }
  else {
	  System.out.println("Other Link");
  }
}}