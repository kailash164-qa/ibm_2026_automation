package coding;

public class BiggestWordFromString {

	public static void main(String[] args) {

		String str = "Hi my name is Kailash , i am from India";
		String biggest = "";

		String[] words = str.split(" ");

		for (String word : words) {

			if (word.length() > biggest.length()) {

				biggest = word;

			}

		}

		System.out.println("maximum length of word is :" + biggest);
	}

}
