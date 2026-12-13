package com.org.seismic_automation;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class DuplicateWords {

	public static void main(String[] args) {
		String str = "Ram need the chocolates. The chocolates packet is expired need to order the new chocolates.";
		Map<String, Integer> map = new HashMap<String, Integer>();
		String[] arr = str.split(" ");

		for (String ch : arr) {

			if (map.containsKey(ch)) {

				map.put(ch, map.get(ch) + 1);

			} else {
				map.put(ch, 1);

			}

		}
		System.out.println(map);

		for (Map.Entry<String, Integer> entry : map.entrySet()) {

			if (entry.getValue() > 1) {
				System.out.println(entry.getKey() + ":" + entry.getValue());
			}

		}
	}

}
