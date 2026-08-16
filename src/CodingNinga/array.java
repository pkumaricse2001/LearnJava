package CodingNinga;
import java.util.*;

public class array {
	 public static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		 int cap = takeInput("enter the capacity");
		 int size = takeInput("enter the size");
		  
		 int arr[]= new int[cap];
		 
		 for(int i =0;i<size;i++) {
			 arr[i] = takeInput("enter element"+i);
		 }
		 int ele = takeInput("enter element to be inserted");
		 
		 int pos =  takeInput("enter position");
		 
		 size = insert(arr,pos,ele,size);
		  
		 for(int i = 0;i<size;i++) {
			 System.out.print(arr[i]);
		 }		 
		 
	}
	
	public static int takeInput(String str) {
		
		System.out.println(str);
		int input = sc.nextInt();
		return input ;
	}
	
	public static int insert(int arr[],int pos,int ele,int size) {
		for(int i = size;i>pos;i--) {
			arr[i] = arr[i-1];
		}
		arr[pos] = ele;
		size++;
		return size;   //value is returning inside the size
	}

}
