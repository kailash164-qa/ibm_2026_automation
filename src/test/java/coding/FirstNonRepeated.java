package coding;

import java.util.*;

public class FirstNonRepeated {

	public static void main(String[] args) {
		int ns=0;
		String str="edd123fg44vvv33";
		String[] split = str.split("\\D");
		for(String str1:split) {
			if (!str1.isEmpty()) {
				ns=ns+Integer.parseInt(str1);
			}
			
			
		}
		System.out.println(ns);
	}
	

}