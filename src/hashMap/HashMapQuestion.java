package hashMap;

import java.util.ArrayList;
import java.util.HashMap;

public class HashMapQuestion {

	public static ArrayList<Integer> removeduplicate(int []arr) {
		ArrayList<Integer>output = new ArrayList<>();
		HashMap<Integer,Boolean>map = new HashMap<>();
		
		for(int i = 0; i<arr.length ;i++) {
			if(map.containsKey(arr[i])) {
				continue;
			}
			output.add(arr[i]);
			map.put(arr[i], true);
		}
		return output;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []arr= {1,2,3,3,5,7,8,8,8,};
		ArrayList<Integer>output = removeduplicate(arr);
         System.out.println(output);
	}

}
