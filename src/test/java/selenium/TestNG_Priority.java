package selenium;


import org.testng.annotations.Test;

public class TestNG_Priority {
	
	 @Test(priority = 0)
	    public void login() {

	        System.out.println("Login");
	    }

	    @Test(priority = -1)
	    public void searchProduct() {

	        System.out.println("Search Product");
	    }

	    @Test(priority = -3)
	    public void addToCart() {

	        System.out.println("Add To Cart");
	    }

	    @Test(priority = 0)
	    public void payment() {

	        System.out.println("Payment");
	    }

	    @Test(priority = 5)
	    public void logout() {

	        System.out.println("Logout");
	    }

}
