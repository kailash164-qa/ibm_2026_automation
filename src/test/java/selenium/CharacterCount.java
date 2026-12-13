package selenium;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CharacterCount {

	public static void main(String[] args) {

		String str = "swiss";
		Map<Character, Integer> map = new LinkedHashMap<Character, Integer>();

		// most repeating character

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);

		}

		System.out.println(map);

		char maxChar = '\0';
		int maxCount = 0;

		Set<Character> keySet = map.keySet();
		for (char c : keySet) {
			if (map.get(c) > maxCount) {
				maxCount = map.get(c);
				maxChar = c;

			}

		}

		System.out.println(maxChar + "=" + maxCount);

		/*
		 * Set<Entry<Character, Integer>> entrySet = map.entrySet(); for
		 * (Map.Entry<Character, Integer> entry : entrySet) { // first no-repeating
		 * character
		 * 
		 * if (entry.getValue() == 1) { System.out.println(entry.getKey() + ":" +
		 * entry.getValue()); break; }
		 * 
		 * 
		 * //duplicate character occurence
		 * 
		 * 
		 * if (entry.getValue() > 1) { System.out.println(entry.getKey() + ":" +
		 * entry.getValue());
		 * 
		 * }
		 * 
		 * }
		 */

	}

}
