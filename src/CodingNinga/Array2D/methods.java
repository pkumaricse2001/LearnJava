package CodingNinga.Array2D;

import java.util.*;

public class methods {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int A[][] = takeInput();

		print2D(A);
	}

	public static int[][] takeInput() {
		System.out.print("enter the no of row : ");
		int row = sc.nextInt();

		System.out.print("enter the no of cols : ");
		int col = sc.nextInt();
		int arr[][] = new int[row][col];

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print("input at :" + i + " and" + j + " ");
				arr[i][j] = sc.nextInt();
			}
		}
		return arr;
	}

	public static void print2D(int A[][]) {
		System.out.println("matrix");
		for (int i = 0; i < A.length; i++) {
			for (int j = 0; j < A[i].length; j++) {
				System.out.print(A[i][j] + " ");

			}
			System.out.println();
		}

	}

}
