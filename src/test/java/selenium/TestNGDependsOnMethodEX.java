package selenium;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestNGDependsOnMethodEX {
	
	
	@Test(dependsOnMethods = "registeration")
	public void login() {
		
		System.out.println("login");
	}

	
	
	@Test()
	public void registeration() {
		
		
		
		System.out.println("registeration");
	}

	
	@Test
	public void logout() {
		
		System.out.println("logout");
	}
	
	

@DataProvider(name = "data", parallel = false)
public Object[][] data() {
    return new Object[][] {
        {1}, {2}, {3}, {4}
    };
}

@Test(dataProvider = "data")
public void testParallel(int num) {
    System.out.println(num + " Thread: " + Thread.currentThread().getId());
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
