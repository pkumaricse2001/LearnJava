package CodingNinga;

import java.util.*;

public class array2 {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int cap = takeInput("enter capacity");
		int size = takeInput("enter size");

		int arr[] = new int[cap];
		for (int i = 0; i < size; i++) {
			arr[i] = takeInput("enter inputs :" + i);
		}

		// int ele = takeInput("updating element");
		// int newele = takeInput("enter new element ");

		// updatedArray(arr,ele, newele,size);

		// reverseArray(arr,size);

		zeros(arr, size);
		for (int i = 0; i < size; i++) {
			System.out.print(arr[i] + " ");
		}

	}

	public static int takeInput(String str) {
		System.out.println(str);
		int input = sc.nextInt();
		return input;

	}

	public static void updatedArray(int arr[], int ele, int newele, int size) {
		for (int i = 0; i < size; i++) {
			if (arr[i] == ele) {
				arr[i] = newele;
				return;
			}

		}
		System.out.print("element is not found");
	}

	public static void reverseArray(int arr[], int size) {
		int i = 0;
		int j = size - 1;
		for (i = 0; i < j; i++, j--) {

			if (i != j) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}

		}
	}

	public static void zeros(int arr[], int size) {
		int j = 0, i = 0;
		
			for (i = 0; i < size ; i++) {
				if (arr[i] != 0) {

				int tmp = arr[i];
				arr[i] = arr[j]; //here 0 is assigning to arr[i]
				arr[j] = tmp;    //here nums ia assiging to arr[j];
				j++;
			}
			
		} 
			
		

	}

}
