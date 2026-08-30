package dynamic_Programming;

import java.util.*;

public class Dynamic_Programming {
	static ArrayList<Integer> arr;

	public static void febonacci(int num) {
		arr = new ArrayList<>();

		for (int i = 0; i <= num; i++) {
			arr.add(-1);
		}
              
		// memoization
		//int ans = febonacciHelper(num);
		
		int ans = febonacciHelper2(num);

		for (int i = 0; i < arr.size(); i++) {
			System.out.println(arr.get(i));
		}
	}

	// memoization
	public static int febonacciHelper(int num) {

		if (num == 0) {
			arr.set(0, 0);
			return 0;
		} turn 1;
		}

		if (arr.get(num) != -1) {
			return arr.get(num);
		}

		int temp = febonacciHelper(num - 1) + febonacciHelper(num - 2);
		arr.set(num, temp); // set() means replace the value at an existing index.
		return temp;
	}

	// Tabulation
	public static int febonacciHelper2(int n) {

		arr.set(0, 0);
		arr.set(1, 1);

		for (int i = 2; i <= n; i++) {
            arr.set(i, arr.get(i-1)+arr.get(i-2));
		}
		return arr.get(n);

		
	}

}
