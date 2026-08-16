package heap;
import java.util.ArrayList;

public class heapUse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 2, 5, 7, 9, 0, 1, 2 };

		priorityqueue pq = new priorityqueue();
		arr = pq.inplaceHeapSort(arr);

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]);
		}
		
             
	}

}
