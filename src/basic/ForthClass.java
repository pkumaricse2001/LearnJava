package basic;

import java.util.*;   // (package that import scanner class)

public class ForthClass {
	public static void main(String str[]) {
		//input
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();   //for entire token (all words) ....here taking input by next function
		
		 //nextInt() =  take input of integer type
		//nextFloat() = take input of float type
	    System.out.println(name);  //and that input printed in here
	}

}

//public class ForthClass {
//	public static void main(String[]str ) {
//		Scanner sc = new Scanner(System.in);
//		int a = sc.nextInt();
//		int b = sc.nextInt();
//		int sum = a+b;
//		System.out.println(sum);
//	
//	}
//}