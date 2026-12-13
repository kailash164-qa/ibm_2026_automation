package selenium;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Test {

	public static void main(String[] args) {
		String s = "Responsiioble";
		// output = Rpnbl

		Map<Character, Integer> map = new HashMap<>();

		char[] arr = s.toCharArray();

		

		for (char ch : arr) {
//
//			if (!rem.contains(ch + "")) {
//
//				rem = rem + ch;
//
//			}

			if (map.containsKey(ch)) {

				map.put(ch, map.get(ch) + 1);

			} else {
				map.put(ch, 1);
			}

			for (Entry<Character, Integer> entry : map.entrySet()) {

				if (entry.getValue()== 1) {

					System.out.println(entry.getKey() + ":" + entry.getValue());

				}

			}

		}

	}
}
