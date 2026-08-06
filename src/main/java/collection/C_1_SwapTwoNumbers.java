package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class C_1_SwapTwoNumbers {

	public static void main(String[] args) {

		/*
		 * List<Integer> numbers = new ArrayList<Integer>(); 
		 * numbers.add(10);
		 * numbers.add(20); 
		 * 
		 * System.out.println("Before Swapping " + numbers);
		 * 
		 * // Swap elements at index 0 and index 1 
		 * 
		 * Collections.swap(numbers, 0, 1);
		 * System.out.println("After Swapping " + numbers);
		 */

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter First Number : ");
		int first = scanner.nextInt();
		
		System.out.println("Enter Second Number : ");
		int second = scanner.nextInt();
		
		List<Integer> numbers = new ArrayList<Integer>();
		numbers.add(first);
		numbers.add(second);
		
		Collections.swap(numbers, 0, 1);
		
		System.out.println("After swapping:");
        System.out.println("First number: " + numbers.get(0));
        System.out.println("Second number: " + numbers.get(1));

        scanner.close();
	}

}
