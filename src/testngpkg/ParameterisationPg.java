package testngpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationPg {

	@Parameters("n")
	@Test
	public void testMethod(String n) {
		System.out.println("value= "+n);
	}
}
