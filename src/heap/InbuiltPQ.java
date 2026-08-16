package heap;
import java.util.PriorityQueue;
import java.util.ArrayList;

public class InbuiltPQ {
	
	
	
	public static ArrayList<Integer> kLargest(int input[], int k) {

		PriorityQueue<Integer> heap= new PriorityQueue<>();
		 ArrayList<Integer>arr = new ArrayList<>();

		 if( k == 1){
			 arr.add(input[0]);
			 return arr;
		 }

			for (int i = 0; i < k; i++) {

			heap.add(input[i]);		 
			}
			
			for(int i = k ;i< input.length ;i++){
				 if(heap.peek() < input[i]){
					 heap.poll();
					 heap.add(input[i]);			
				 }          
			}

			while(! heap.isEmpty()){
				arr.add(heap.poll());

			}
	    
			return arr;
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {4,3,7,8,9,10,1,2};
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		for(int i=0;i<arr.length;i++) {
			
			pq.add(arr[i]);	
			System.out.print(pq.peek()+" ");
		}
		while(!pq.isEmpty()) {
		System.out.print("  "+pq.peek()+" ");
		pq.poll();
		}
	}
}
