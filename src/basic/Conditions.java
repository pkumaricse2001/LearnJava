package basic;

import java.util.*;

// Adult or Not.
public class Conditions {
	public static void main(String[] str) {
		
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		
         if(age > 18) {
          System.out.println("adult");	 
         }
         else {
         System.out.println("not adult");
         }	 
	}

}

// even or odd
class Conditions1 {
	public static void main(String[] str) {

		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();

		if (num % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
	}

}

//Greater or lesser or equal
class Conditions2{
	public static void main(String[] str) {
	
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		if(a==b) {
			System.out.println("Equal");
		}
		else if(a>b) {
			System.out.println("a is greater");
		}
		else {
			System.out.println("a is lesser");
		}
		
	}
		
}






















