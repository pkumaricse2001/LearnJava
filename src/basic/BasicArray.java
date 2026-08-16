
//Taking an array as an input and printing its elements.
package basic;
import java.util.*;

//public class BasicArray {
//	public static void main(String arr[]) {
//		Scanner sc=new Scanner(System.in);
//		int size = sc.nextInt();
//		int input[]=new int [size];  //taking array size
//		
//		//int elements;
//		for(int i=0;i<size;i++) {
//			input[i] = sc.nextInt();  //taking elrements from user
//		}
//		
//		for(int i=0;i<size;i++) {
//			System.out.println("\n"+input[i]);
//		}
//	}
//
//}




//Take an array of names as input from the user and print them on the screen.

//public class BasicArray {
//	public static void main(String arr[]) {
//		Scanner sc=new Scanner(System.in);
//		int size = sc.nextInt();   //size in numbers only
//		String name[]=new String [size];
//		
//		for(int i=0;i<size;i++) {
//			name[i]=sc.next();
//			
//		}
//		for(int i=0;i<size;i++) {
//			System.out.println(name[i]);	
//		}
//	}
//}


//Find the maximum & minimum number in an array of integers. 


//public class BasicArray {
//	public static void main(String arr[]) {
//		Scanner sc=new Scanner(System.in);
//		int size=sc.nextInt();
//		int find[]=new int [size];
//		
//		for(int i=0;i<size;i++) {
//			find[i]=sc.nextInt();
//					
//		}
//		
//		int max=Integer.MIN_VALUE;
//		int min=Integer.MAX_VALUE;
//		
//		for(int i=0;i<size;i++) {
//			if(max < find[i]) {
//				max= find[i];
//			      }
//		     }
//		
//		for(int i=0;i<size;i++) {
//			if(min > find[i]) {
//				min= find[i];
//			      }
//		    }
//		
//		System.out.println("max  :"+max);
//		System.out.println("min  :"+min);
//		}
//	}


//Take an array of numbers as input and check if it is an array sorted in ascending order.


public class BasicArray {
	public static void main(String arr[]) {
		Scanner sc=new Scanner(System.in);
		int size=sc.nextInt();
		int asc[]=new int[size];
		
		for(int i=0;i<size;i++) {
			asc[i]=sc.nextInt();
		}
		
		int flag=1;
		for(int i=0;i<size-1;i++) {
			   flag=0;
			if(asc[i]<asc[i+1])  
				flag=1;
				 //isAscending=true;
		}
		if(flag==1)
			System.out.println("ascending");


		else
			System.out.println("not ascending");
		
	}
}
































