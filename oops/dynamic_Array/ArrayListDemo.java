package dynamic_Array;
import java.util.ArrayList;
public class ArrayListDemo {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				ArrayList<Integer> arr = new ArrayList<>();
				//all build in fun
				arr.add(10);
				arr.add(20);
				arr.add(30);
				arr.add(1,80);
				System.out.println(arr.size());
				System.out.println(arr.get(1));
				
				//removeConsequtiveDigits
				int []a= {1,8,8,9,90,7,7,7,};
				ArrayList<Integer> ar =removeConsequtiveDigits(a);
				for(int i =0;i<ar.size();i++) {
					System.out.print(ar.get(i)+" ");
					
				}
				
			}
 
	 public static ArrayList<Integer> removeConsequtiveDigits(int arr[]){ //retrun type =>integer of Arraylist
		 
		 ArrayList<Integer> ar = new ArrayList<>();
		 ar.add(arr[0]); //fst ele no doubt there
		 for(int i =1;i<arr.length;i++) {
			 if(arr[i]!= arr[i-1])
				 ar.add(arr[i]);
		 }
		 return ar;
	 }
 

	}


