package Problems;

//Print all even numbers till n.
//
//import java.util.*;
//public class Loop {
//	public static void main(String []str) {
//		Scanner sc = new Scanner(System.in);
//		int num = sc.nextInt();
//	for(int i=1;i<=num;i++) {
//		
//		
//		 if(i % 2 == 0)
//			System.out.println(i);
//	           
//	         }
//		
//	}
//
//}

//problem..........
//Make a menu driven program. The user can enter 2 numbers, either 1 or 0. 
//If the user enters 1 then keep taking input from the user for a student’s marks(out of 100).     ***At first marks input given then aasked by user 
//If they enter 0 then stop.                                                                            whether he wants to continue or not
//If he/ she scores :                                                                                      and then 0 or 1 come in picture*******
//Marks >=90 -> print “This is Good”
//89 >= Marks >= 60 -> print “This is also Good”
//59 >= Marks >= 0 -> print “This is Good as well”



//import java.util.*;
//public class Loop {
//	public static void main(String []str) {
//		Scanner sc = new Scanner(System.in);
//		int input;
//		
//		do {
//		
//			int marks = sc.nextInt();
//		
//			if(marks >= 90 && marks<=100) 
//				System.out.println("This is Good");
//				
//			                   
//			else if(89>= marks && marks>=60) 
//				System.out.println("This is also Good");
//				
//			                          
//			 else if(59>= marks && marks >=0) 
//				System.out.println("This is Good as well");
//				
//			 else
//					System.out.println("invalid");
//			
//			System.out.println("if want to continue press button (1) and want to stop, press button(0) ");
//			input = sc.nextInt();
//		          }
//		while(input==1);
//			
//		  }
//	  }
   
		
	
//*****Qs. Print if a number is prime or not
import java.util.*;
public class Loop {
	public static void main(String []str) {
		Scanner sc = new Scanner(System.in);
		int flag=1;
		int num = sc.nextInt();
		int i;
		
		  if(num<=1) {
			System.out.println("not prime number");
			return;             //***No code after it is executed
		            }
		   
		for(i=2;i < num; i++) {
			
			if(num % i == 0)
				flag=0;
			  break;
			 }
		
		    if(flag==1)
		     System.out.println("prime number");
		    else
		    	System.out.println("not prime number");
		}
		
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		