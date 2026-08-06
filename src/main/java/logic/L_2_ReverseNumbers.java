package logic;

import java.util.Scanner;

public class L_2_ReverseNumbers {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Numbers :");
		
		int num = sc.nextInt(); // 1234
		
//		Using algorithm
		int rev =0;
		while(num!=0) {
			rev=rev*10 + num%10; 
			//0*10 + 1234%10=4   rev=4
			//4*10 + 123%10=3  rev =3
			//3*10 + 12%10=2 rev=2
			//2*10 + 1%10=1 rev=1
			//1*10 + 0%10=0rev=0
			
			num=num/10; 
			//1234/10=123
			//123/10=12
			//12/10=1
//			1/10=0
			
		}
		System.out.println("Reverse Number Is : " + rev);
	}

}
