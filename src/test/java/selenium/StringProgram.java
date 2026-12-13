package selenium;


import groovyjarjarantlr4.v4.parse.ANTLRParser.element_return;

public class StringProgram {

	public static void main(String[] args) {

		// reverse string

		String str = "sakshi";

		System.out.println("length of string:" + str.length());

		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			rev = rev + str.charAt(i);

		}

		System.out.println("rev of String :" + rev);

		System.out.println("using string buffer and builder:" + new StringBuilder("doctor sidhi").reverse());

		// print each character from a string

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			System.out.print(ch + " ");

		}

		String palim = "nitin";

		String reverse = "";

		for (int i = 0; i < palim.length(); i++) {

			reverse = palim.charAt(i) + reverse;

		}

		System.out.println();

		System.out.println(reverse);

		if (palim.equals(reverse)) {

			System.out.println("palimdrom string ");

		} else {

			System.out.println("not a palimdrome ");
		}

		String line = "automation is complex for Sakshi pallod";
		String finalOutput = "";
		String words[] = line.split(" ");
//				for(int i=words.length-1;i>=0;i--) {
//					
//			
//					System.out.print(words[i]+" ");
//				}
//		

		for (int i = 0; i < words.length; i++) {
			String revWOrds = "";
			String word = words[i];

			if (i % 2 == 0) {

				for (int j = word.length() - 1; j >= 0; j--) {

					revWOrds += word.charAt(i);

				}
				finalOutput = finalOutput + revWOrds + "  ";

			} else {

			}

			System.out.println(finalOutput);

		}

		// count only apphabets

		String complexString = "EPAM sakshi@ 2025!";
		int alphacount = 0;
		int digitCount = 0;
		int lowerCount = 0;
		int upperCount = 0;
		int spaceCount=0;
		int not_spaceCount=0;
		
		 int vowels = 0;
	        int consonants = 0;
	

		String upper = "";
		String lower = "";
		String digits = "";
		String spaces="";
		String not_spaces="";
		

		for (int i = 0; i < complexString.length(); i++) {

			char ch = complexString.charAt(i);
			
			if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
				
				vowels++;
				
				
			}else {
				consonants++;
			}
			

			if (Character.isAlphabetic(ch)) {
				alphacount++;

				if (Character.isLowerCase(ch)) {
					lowerCount++;
					
					lower=lower+ch;
				}

				else if (Character.isUpperCase(ch)) {
					upperCount++;
					upper+=ch;
				
				}

			} else if (Character.isDigit(ch)) {
				digitCount++;
				digits=digits+ch;
			}
			
			
			else if(Character.isWhitespace(ch)) {
				spaceCount++;
				spaces+=ch;
				
			}
			
			
			else if(!Character.isWhitespace(ch)) {
				not_spaceCount++;
				not_spaces+=ch;
				
			}

		}

		System.out.println("Albhabets are:" + alphacount);

		System.out.println("digitCount are:" + digitCount);

		System.out.println("lowerCount are:" + lowerCount);
		System.out.println("upperCount are:" + upperCount);
		System.out.println("space count:"+spaceCount);
		System.out.println("not space count:"+not_spaceCount);
		System.out.println("Uppercase: " + upper);
		System.out.println("Lowercase: " + lower);
		System.out.println("Digits: " + digits);
		System.out.println("Spaces: " + spaces);
		System.out.println("without space "+not_spaces);
		
		System.out.println("Vowels:"+vowels);
		System.out.println("consonant:"+consonants);

	}

}

