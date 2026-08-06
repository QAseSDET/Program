package logic;

public class L_1_SwapTwoNumbers {

	public static void main(String[] args) {

		int a = 20;
		int b = 30;

		System.out.println("Before Swapping " + a + " " + b);
	// Logic-1 Using third variable

		/*
		 * int t = a; 
		 * a = b; 
		 * b = t;
		 */

	//Logic -2 Using - & +   -  W/O using third variable
		/*
		 * a=a+b; //20+30=50 a=50 
		 * b=a-b; // 50-30 =20 b=20 
		 * a=a-b; //50-20=30 a=30
		 */		
		
		//Logic -3 Using * & / - W/O using third variable
		
		a=a*b; //20*30=600
		b=a/b; //600/30 =20
		a=a/b; //600/20 =30
		System.out.println("After Swapping " + a + " " + b);

	}

}
