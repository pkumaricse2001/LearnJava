

// Enter 3 numbers from the user & make a function to print their average.
//Write a function to print the sum of all odd numbers from 1 to n.
//Write a function which takes in 2 numbers and returns the greater of those two.
//Write a function that takes in the radius as input and returns the circumference of a circle.
//Write a function that takes in age as input and returns if that person is eligible to vote or not. A person of age > 18 is eligible to vote

package Problems;
import java.util.*;

public class AdvFunction {
	public static void main(String arg [] ) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
//circumference
		int rad=sc.nextInt();
		System.out.println(circumference(rad));
	
		
	//Average(a,b,c);
		System.out.println(Average(a,b,c));
	
	//AllOdd(a);
	
	//Greatest
	          System.out.println(Greatest(a,b));
	 
	//Voters          
	          System.out.println(voters(a));
	}


	
	public static int Average(int a, int b,int c) {
		int s =(a+b+c)/3;
		
		return s;
   }
	
	
	
	public static void AllOdd(int a) {
        if(a==0) {
        System.out.println("invalid");
        return;
        }
        int sum=0;
        	for(int i=1;i<=a;i++) {
        		if(i%2!=0)
        			sum=sum+i;
        			
        	}
		System.out.println("sum of odd:"+sum);
		return;
   }
	
	public static int Greatest(int a,int b) {
		
		if(a>b) 
		return a;
		
	
		else 
		return b;
			
	}    
	
	public static double 	circumference(int radius) {
		
	double c= 2 * Math.PI * radius;
	return c;
	}
	
	public static  boolean voters(int a) {
		if(a>=18){
			return true;
		}
		else
			return false;
	}
	
}