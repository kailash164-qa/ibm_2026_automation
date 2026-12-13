package coding;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import groovyjarjarantlr4.v4.parse.ANTLRParser.element_return;

public class Solutions {

	public static void main(String[] args) {

		Integer[] arr = { 4, -2, 0, 7, -2, 4, 0, 9, -5 };

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] > arr[j]) {

					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;

				}

			}
			System.out.print(arr[i] + " ");
		}

	}
}
