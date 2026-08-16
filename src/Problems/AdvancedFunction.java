
//Write a function that takes in the radius as input and returns the circumference of a circle.
//Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote
//Write an infinite loop using do while condition.
//Write a program to enter the numbers till the user wants and at the end it should display the count of positive, negative and zeros entered. 
//Two numbers are entered by the user, x and n. Write a function to find the value of one number raised to the power of another i.e. xn.
//Write a function that calculates the Greatest Common Divisor of 2 numbers. (BONUS)
//Write a program to print Fibonacci series of n terms where n is input by user :0 1 1 2 3 5 8 13 21 ..... 
//In the Fibonacci series, a number is the sum of the previous 2 numbers that came before it.
//(BONUS)


package Problems;

import java.util.*;

public class AdvancedFunction {
	
		public static void main(String arg [] ) {
			Scanner sc = new Scanner(System.in);

		
			
//circumference of a circle.
			int rad = sc.nextInt();
			System.out.println(circumference(rad));
		
			   
 //eligible to vote or not.
//			int a = sc.nextInt();
//			System.out.println(voters(a));
//		     
//			     
//infinite loop.		     
			     //infiniteLoop();
			     
//display the count of positive, negative and zeros entered.
//			int x = sc.nextInt();
//			Display(x);
			
//power of another		
			//System.out.println("power "+power());
			

//Greatest Common Divisor.
//		int x=sc.nextInt();	
//		int y=sc.nextInt();	
//		
//		int z=GreDivisor(x,y);
//		System.out.println("greatest divisor "+z );
//    
//Fibonacci series
		
		int f=sc.nextInt(); 
		Fibonacci(f);
				
		}	
		
		
		
		
		public static double 	circumference(int radius) {
			
			double c= 2 * Math.PI * radius;
			return c;
			}
		
		
		public static  int voters(int a) {
				if(a>=18)
					return 1;
				
				else
					return 0;
			}
			
		public static void infiniteLoop() {
			
				do
					System.out.println("infiniteloop");
					
				while(true);   //here instaed to writing 1 we use true taht never be wrong
						
			}
			
		
		
		public static void Display(int x) {
			
			int pos=0;
			int zeros=0;
			int neg=0;
		
			for(int i=1;i<=x;i++)
			//while(x==1)
			{
				
			System.out.println("enter numbers");
			
			Scanner sc = new Scanner(System.in);
			int n=sc.nextInt();
			
			if(n>0)
				pos++;

			
			else if(n==0)
				zeros++;
			
			else
				neg++;
				
		}
		System.out.println("positives "+pos);
			System.out.println("Negatives "+neg);
		System.out.println("zeros "+zeros);
			
			return;
 }
		
		

		public static int power() {
			Scanner sc = new Scanner(System.in);
			int x=sc.nextInt();	
			int n=sc.nextInt();	
			int pow=1;
			
			for(int i=1;i<=n;i++) {
				
				 pow=pow*x;
			}
			return pow;
   }
		
		
		public static int GreDivisor(int a, int b) {
			int divisor=1;
			int c=(a<b ?a : b);
			for(int i=1;i<=c;i++) {
				if(a%i==0 && b%i==0)
					 divisor=i;
			}
			return divisor;
		
		}

		
		public static void Fibonacci(int x) {
			
			int a=0;
			int b=1;
			int c=0;
			
			for(int i=1;i<=x;i++){
				c=b+a;
				
				System.out.println(c);
				
				b=a;
				a=c;
				
			
				
			}
			return;
		}
}

































