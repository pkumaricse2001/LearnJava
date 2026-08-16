package Sorting;

public class BubbleSort {
	public static void main(String[] args) {
		int arr[] = {9, 8, 7, 6, 5, 4, 3, 2, 1};

		bubbleSort(arr);
		print(arr);
	}

	public static int[] bubbleSort(int arr[]) {
		for (int i = 0; i < arr.length - 1; i++) {
			int flag =  0;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					flag = 1;
				}

			}
			if (flag == 0)
				break;
		}
		return arr;
	}

	public static void print(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
