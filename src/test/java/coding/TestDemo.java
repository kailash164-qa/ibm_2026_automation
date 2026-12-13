package coding;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestDemo {

	public static void main(String[] args) {

		Integer[] arr = { 10, 20, 30, 10, 0, 40, 50, 30, 0 };
		
		//convert array into list
		List<Integer> asList = Arrays.asList(arr);

		// moving zeros right side
		List<Integer> collect = Stream.concat(asList.stream().filter(x -> x != 0),
				asList.stream().filter(x -> x == 0)).collect(Collectors.toList());
		
		System.out.println(collect);
		
		// find length
		int length = arr.length;
		System.out.println(length);
		// print ele
		for (int i = 0; i < length; i++) {

			System.out.print(arr[i] + " ");
		}
		System.out.println();

		for (int num : arr) {

			System.out.println("using for-each loop:" + num);
		}

		System.out.println();

		System.out.println("more optimise version:" + Arrays.toString(arr));
		System.out.println();
		// print reversed ele

		for (int i = length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");

		}
		System.out.println();

		// find sum of arry ele
		int sum = 0;

		for (int i = 0; i < length; i++) {

			sum = sum + arr[i];

		}
		System.out.println();
		System.out.println("sum:" + sum);

		// avg of array ele
		double avg = sum / length;
		System.out.println("AVG:" + avg);

		System.out.println();

		// find duplicate

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {
					System.out.println(arr[i]);
					break;
				}
			}
		}
		System.out.println();

		// remove duplicate

		LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();

		for (int numbers : arr) {

			linkedHashSet.add(numbers);

		}

		System.out.println("After removing Duplicats :");

		for (int numbers : linkedHashSet) {

			System.out.print(numbers + " ");

		}

		System.out.println();
		// frequency of ele

		HashMap<Integer, Integer> map = new HashMap<>();
		for (int x : arr) {

			map.put(x, map.getOrDefault(x, 0) + 1);
		}

		for (Integer keys : map.keySet()) {

			System.out.println(keys + "->" + map.get(keys) + " times");
		}

		// max || MIN number in array:

		int max = arr[0];
		int min = arr[0];
		for (int i = 1; i < length; i++) {
			if (arr[i] > max) {

				max = arr[i];

			} else if (arr[i] < min) {
				min = arr[i];
			}

		}

		System.out.println("MAX ELE:" + max);
		System.out.println("MIN ELE:" + min);

		// more cleaner code

		int max2 = arr[0];
		int min2 = arr[0];

		for (int n : arr) {
			if (n > max2) {

				max2 = n;

			} else if (n < min2) {
				min2 = n;
			}

		}
		System.out.println("max :" + max2);
		System.out.println("min" + min2);

		int fmax = 0, smax = 0, tmax = 0;

		for (int num : arr) {

			if (num > fmax) {

				tmax = smax;
				smax = fmax;
				fmax = num;

			} else if (num > smax) {

				tmax = fmax;
				fmax = num;

			}

			else if (num > tmax) {

				tmax = num;

			}

		}

		System.out.println("fmax:" + fmax + "smax:" + smax + "tmax:" + tmax);

		// sorting ASC DSC
		int temp = 0;
		for (int i = 0; i < length; i++) {

			for (int j = i + 1; j < length; j++) {

				if (arr[i] > arr[j]) {

					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}
			System.out.println(arr[i]);
		}

	}

}
