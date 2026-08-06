package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class C_3_ReverseString {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		
		String input = sc.nextLine();
		
		List<Character> name = new ArrayList<>();
		
		for(char charachter : input.toCharArray()) {
			name.add(charachter);
		}
		System.out.println("Before Reverse: " + name);
		
		   Collections.reverse(name);
		   
		   System.out.println("After Reverse: " + name);
			
		   
		StringBuilder reverseString = new StringBuilder();

		for (char character : name) {
			reverseString.append(character);
	}
		 System.out.println("Reversed String: " + reverseString);

	        sc.close();
	}

}
