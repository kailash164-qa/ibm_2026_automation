package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectionSolution {
//	
//	List is an interface in the java.util package that extends the Collection interface.
//
//	It is used to store ordered collection of elements.
//	
//	Maintains insertion order
//
//	Allows duplicate elements
//
//	Allows multiple null values
//
//	Supports index-based access
//
//	Dynamic in size (can grow and shrink)
//	LinkedList → Fast for insert/delete
//	Common Implementations of List
//
//	ArrayList
//
//	LinkedList
//
//	Vector
//
//	Stack
	
//	Feature			ArrayList			LinkedList
//	Data Structure	Dynamic Array		Doubly Linked List
//	Access			Fast (O(1))			Slow (O(n))
//	Insert/Delete	Slow				Fast
//	Memory			Less				More
	
//	Fail-Fast Behavior
//
//	Most List implementations (like ArrayList) are Fail-Fast.
//
//	If collection is modified during iteration:
//
//	It throws ConcurrentModificationException
//
//	Because of internal modCount mechanism.	
	
	public static void main(String[] args) {

		// Create List
		List<Integer> numbers = new ArrayList<>();

		// Add 6 elements
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		numbers.add(11);
		numbers.add(10);
		
		numbers.add(null);
		numbers.add(10);
		//numbers.add(null);
		numbers.add(40);
		
		
		boolean empty = numbers.isEmpty();
		System.out.println(empty);
		
		
		//conver list into arr
		
		Object[] array = numbers.toArray();
		for(Object arr:array) {
			
			System.out.print(arr+"\t");
			
		}
		
		System.out.println();
		
		//remove ele based on index
		
		numbers.remove(8);
		
		//update the list 
		
		numbers.set(0, 100);  // Replace index 0 value with 100
		
		
		
		numbers.remove(Integer.valueOf(40));
		
		System.out.println("size of ele:"+numbers.size());
		
		System.out.println("exist ele:"+numbers.contains(30));
		
	
		
		

		// Print List
		System.out.println(numbers);
		// using stream
		numbers.forEach(System.out::println);

		System.out.println("*******using for loop**************");

		// using for loop
		for (int i = 0; i < numbers.size(); i++) {

			System.out.println(numbers.get(i));

		}

		System.out.println("************************");

		System.out.println("***********Reverse for loop print opposite*************");

		for (int i = numbers.size() - 1; i >= 0; i--) {

			System.out.print(numbers.get(i) + " ");
		}

		System.out.println();

		System.out.println("************************");

		System.out.println("***********Using for each loop***************");

		// using for each loop
		for (Integer i : numbers) {
			System.out.println(i);
		}
		System.out.println("************************");

		System.out.println("***********SUM*************");
		// sum of
		int sum = 0;
		for (Integer num : numbers) {
			sum += num;
		}
		System.out.println("Sum = " + sum);

		System.out.println("************************");

		System.out.println("***********EVEN*************");

		// using stream api i want to fileter even no

		numbers.stream().filter(x -> x % 2 == 0).forEach(System.out::println);

		System.out.println("***********ODD*************");
		// using stream api i want to fileter odd no
		numbers.stream().filter(x -> x % 2 == 1).forEach(System.out::println);

		System.out.println("***********SORT*************");

		numbers.stream().sorted().forEach(System.out::println);
		
	

		List<Integer> collect1 = numbers.stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());

		System.out.println(collect1);
		
	

		List<Integer> collect2 = numbers.stream().sorted((o1, o2) -> o1.compareTo(o2)).collect(Collectors.toList());

		System.out.println(collect2);

		System.out.println("**********SORT Reverse********");

		numbers.sort(java.util.Collections.reverseOrder());
		System.out.println(numbers);

		System.out.println();
		
		List<Integer> collect3 = numbers.stream().sorted((o1, o2) -> o2.compareTo(o1)).collect(Collectors.toList());

		System.out.println(collect3);
		
		List<Integer> collect4 = numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());

		System.out.println(collect4);
		
		
		List<Integer> newList = List.of(70, 80);
		numbers.addAll(newList);
		
		System.out.println(newList);
		System.out.println(numbers);
		
		//search ele
		
		int search = 30;
		boolean found = false;

		for (Integer num : numbers) {
		    if (num == search) {
		        found = true;
		        break;
		    }
		}

		System.out.println(found ? "Found" : "Not Found");
		
		
		
		//count occurence
		int count = 0;
		int value = 20;

		for (Integer num : numbers) {
		    if (num == value) {
		        count++;
		    }
		}

		System.out.println("Count = " + count);
		
		
		int max = numbers.get(0);
		int min = numbers.get(0);

		for (Integer num : numbers) {
		    if (num > max) max = num;
		    if (num < min) min = num;
		}

		System.out.println("Max = " + max);
		System.out.println("Min = " + min);
		
	
		
		java.util.Collections.sort(numbers);
		int secondLargest = numbers.get(numbers.size() - 2);
		System.out.println("Second Largest = " + secondLargest);
		
//		retainAll() is a method of the Collection interface.
//
//		👉 It keeps only the elements that are common between two collections.
//		👉 It removes all other elements from the original collection.
//
//		In simple words:
//
//		retainAll() = Keep common elements, remove rest
		numbers.retainAll(newList);
		
		numbers.removeAll(newList);


	}

}
