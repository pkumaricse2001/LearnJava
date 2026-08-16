package Sorting;

import java.util.Arrays;

public class selectionSort {
	public static void main(String[] args) {
		int array[] = { 9, 2, 3, 6, 3, 1, 4 };
		selectionSorting(array);
		
		String str = Arrays.toString(array);
		System.out.println(str);
		
		//print(array);
	}

	public static void selectionSorting(int array[]) {
		for (int i = 0; i < array.length; i++) {
			int min = i;
			for (int j = i + 1; j < array.length; j++) {
				if (array[j] < array[min]) {
					min = j;
				}

			}
			int temp = array[i];
			array[i] = array[min];
			array[min] = temp;

		}
		return;
	}

	public static void print(int array[]) {
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " ");
		}
	}
}
