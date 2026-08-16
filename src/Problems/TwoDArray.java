package Problems;

import java.util.*;

public class TwoDArray {
	public static void main(String[] args) {

//		findIn2DArray();
//		System.out.println("After call");
//		findNumInArr();
//		matrix();
//		transpose();
		insertionsort();
//		System.out.println("===========");
//		bubbleSorting();

	}

	public static void insertionsort() {
		int A[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
		int steps = 0;
		 for (int i = 1; i < A.length; i++) {
	            int j = i - 1;
	            int temp = A[i];

	            while (j >= 0 && A[j] > temp) {
	            	//steps++;
	                A[j + 1] = A[j];
	                j--;
	            }
	            steps++;
	            A[j + 1] = temp;
	        }	    

		for (int i = 0; i < A.length; i++) {
			System.out.print(A[i] + " ");
		}
		System.out.print("steps" + steps);
	}
	
	

	public static void bubbleSorting() {
		int arr[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
		int steps = 0;

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {
				
				steps++;
				
				if (arr[j + 1] < arr[j]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
		System.out.print("steps" + steps);
	}

	public static void findNumInArr() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Size: ");
		int size = sc.nextInt();

		int arr[] = new int[size];
		System.out.println("Arr: ");
		for (int i = 0; i < size; i++) {
			System.out.println("i : " + i);
			arr[i] = sc.nextInt();
		}
		System.out.println("Which number you want to find: ");
		int x = sc.nextInt();
		int flag = 0;
		for (int i = 0; i < size; i++) {
			if (arr[i] == x)
				flag = 1;
			break;
		}
		if (flag == 1)
			System.out.println("yes");

	}

	public static void findIn2DArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Row: ");
		int rawZ = sc.nextInt();
		System.out.println("Col: ");
		int colZ = sc.nextInt();
		int matrix[][] = new int[rawZ][colZ];

		for (int i = 0; i < rawZ; i++) {
			for (int j = 0; j < colZ; j++) {

				matrix[i][j] = sc.nextInt();
			}
		}

		System.out.println("Which number you want to find: ");
		int x = sc.nextInt();
		int flag = 0;
		for (int i = 0; i < rawZ; i++) {
			for (int j = 0; j < colZ; j++) {
				if (matrix[i][j] == x)
					flag = 1;
				break;

			}
		}
		if (flag == 1)
			System.out.println("yes");
	}

	// Print the spiral order matrix as output for a given matrix of numbers.

	public static void matrix() {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int rowStart = 0, rowEnd = n - 1;
		int colStart = 0, colEnd = m - 1;

		int matrix[][] = new int[n][m];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				matrix[i][j] = sc.nextInt();
			}
		}

		while (rowStart <= rowEnd && colStart <= colEnd) {
			// RIGHT

			for (int j = colStart; j <= colEnd; j++) {
				System.out.print(matrix[rowStart][j] + " ");

			}
			rowStart++;

			// Down
			for (int i = rowStart; i <= rowEnd; i++) {
				System.out.print(matrix[i][colEnd] + " ");
			}
			colEnd--;

			// Left;

			if (rowStart <= rowEnd) {
				for (int j = colEnd; j >= colStart; j--) {
					System.out.print(matrix[rowEnd][j] + " ");
				}
				rowEnd--;
			}

			// Up
			if (colStart <= colEnd) {
				for (int i = rowEnd; i >= rowStart; i--) {
					System.out.print(matrix[i][colStart] + " ");

				}
				colStart++;
			}

		}
		return;

	}

	// Transpose

//	1 2 3
//	4 5 6
//	7 8 9

	public static void transpose() {

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		int transpose[][] = new int[n][m];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				transpose[i][j] = sc.nextInt();
			}
		}

		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {

				System.out.print(transpose[j][i] + " ");

			}
			System.out.println(" ");
		}
		// 2nd method
		int[][] ans = new int[n][m];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				ans[j][i] = transpose[i][j];

				return;

			}
		}
	}
}

/*
 * 2 3 2 5 8 4 0 -1
 * 
 * (1) rowStart < rowEnd [1,2,3]
 * 
 * [ [2,5,8] [4,0,-1] ]
 * 
 * 
 * (2) colStart < colEnd [1] [2] [3]
 * 
 * [ 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24
 * 
 * 1 2 3 4 8 12 16 20 24 23 22 21 17 13 9 5 6 7 11 15 19 18 10 14
 * 
 * 1 2 3 4 8 12 16 20 24 23 22 21 17 13 9 5 6 7 11 15 19 18 10 14
 * 
 * | 1 2 3 ->4 5 6<- |
 * 
 * 
 * | ->1 2 3 4 5 6 <- |
 * 
 * 
 */