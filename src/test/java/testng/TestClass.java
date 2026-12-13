package testng;

import java.sql.Driver;
import java.util.HashMap;

public class TestClass {

	// Expected: olleH sihT si elpmaS avaJ margorP

	public static void main(String[] args) {
		
		
		String str = "aaabbcddddd";

		int count = 1;

		for (int i = 0; i < str.length(); i++) {

			if (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) {

				count++;

			} else {
				System.out.print(str.charAt(i) + "" + count);
				count=1;
			}

			
		}

	}

}
