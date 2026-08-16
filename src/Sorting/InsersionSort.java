package Sorting;

import java.util.Arrays;

public class InsersionSort {
	public static void main(String[] args) {

//
//		int arr[] = {1, 2, 3, 5, 6, 7, 4};
//		int size = arr.length;
//		
//		for(int i = 1; i < size; i++) {
//			int temp = arr[i]; // 4
//			
//			int j = i-1; 
//			while(j >= 0) {
//				if(arr[j] > temp) {// j = 6
//					arr[j+1] = arr[j];
//				} else {
//					break;
//				}
//				j--;
//			}
//			arr[j+1] = temp;
//		} 
//		
//		for(int i = 0; i < size; i++) {
//			System.out.print(arr[i] + " ");
//		}

		int ar[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
		//address is passing so same array is getting change
		insertionSorting(ar);
		print(ar);
	}


	public static int[] insertionSorting(int ar[]) {
		for (int i = 1; i < ar.length; i++) {
			int temp = ar[i];
			int j = i - 1;
			while (j >= 0) {
				if (ar[j] > temp) {
					ar[j + 1] = ar[j];
				} else
					break;

				j--;
			}
			ar[j + 1] = temp;

		}

		return ar; // [j+1]
	}

	public static void print(int ar[]) {
		for (int i = 0; i < ar.length; i++) {
			System.out.print(ar[i] + " ");
		}
		return;
	}
}
