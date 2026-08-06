package collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class C_2_ReverseNumbers {

	public static void main(String[] args) {
		
		//Method-1

//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter Number:"); //1234
//        int number = sc.nextInt();
//
//        List<Integer> digits = new ArrayList<>();
//
//        int originalNumber = number; //Original Number: 1234
//
//        while (number > 0) {
//            int digit = number % 10;
//            digits.add(digit);
//            number = number / 10;
//        }
//
//        System.out.println("Original Number: " + originalNumber);
//        System.out.println("Reversed Digits: " + digits);
//
//        int reversedNumber = 0;
//
//        for (int digit : digits) {
//            reversedNumber = reversedNumber * 10 + digit;
//        }
//
//        System.out.println("Reversed Number: " + reversedNumber);
//
//        sc.close();
	
	
	//Method -2
		
		Scanner sc= new Scanner(System.in);
		 System.out.println("Enter Numbers : ");
		 
		 String numbers = sc.next();
		 
		 List<Character> digits = new ArrayList<>();
		 for(char digit : numbers.toCharArray()) {
			 digits.add(digit);
		 }
		 
		 Collections.reverse(digits);
		 StringBuilder reversedNumber = new StringBuilder();
		 
		 for(char digit:digits) {
			 reversedNumber.append(digit);
		 }
		 System.out.println("Reversed number: " + reversedNumber);
		 sc.close();
	}

}
