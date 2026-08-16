package Recursion;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Recursion_returnSomethng {
	public static void main(String[] args) {
		// find sum of n natural number using recursion do not use n*(n+1)/2 - print in
		// main
		// find product of n natural number using recursion - print in main
		// print all digits of a number. eg 123456789 -> print 9 8 7 6 5 4 3 2 1 - print
		// in main
		// count all the digits of a number - print in main
		// print all digits of a number. eg 123456789 -> print 1 2 3 4 5 6 7 8 9 - print
		// in main
		// add all the digits of a number - print in main
		// reverse all the digits of a number - print in main
		// main
		// find max in array - print in main
		// find min in an array - print in main
		// find max and min both in an array - print in main
		// reverse an array - print in main

		int i = 0;
		int n = 9;
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 11 };
		int size = arr.length;
		int num = 1234567899;
		String str = " ";
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;

		int a = sumofNaturalNo(i, n);
		System.out.println(a);

		int b = productof_N_no(1, n);
		System.out.println(b);

		System.out.println(printdigits(num, str));

		System.out.println(countdigits(num, 0));

		System.out.println(printSamedigits(num));

		System.out.println("==> " + adddigit(123, 0));

		System.out.println(reverseDigits(num, str));

		System.out.println(findArrayIndex(arr, i, 0));

		System.out.println(maxElementInArray(arr, i, size, max));

		System.out.println(minElementInArray(arr, i, size, min));

		int ans[] = maxandmin(arr, i, size, max, min);
		System.out.println(ans[0] + " " + ans[1]);

		reversearray(arr, size, 0, size - 1);

		for (int j = 0; j < size; j++) {
			System.out.print(arr[j] + " ");
		}
	}

	public static int sumofNaturalNo(int i, int n) {
		if (n == 0) {
			return i;
		}
		i = i + n;
		int sum = sumofNaturalNo(i, n - 1);// sum
		return sum;
	}

	public static int productof_N_no(int i, int n) {
		if (n == 0)
			return i;

		i = i * n;
		int product = productof_N_no(i, n - 1);
		return product;

	}

	public static String printdigits(int x, String str) { // 123456789 9 int[] arr = new int[10];
		if (x == 0) {
			return str;
		}

		int r = x % 10;
		str += r;
		x = x / 10;

		String digit = printdigits(x, str + " ");
		return digit;

	}

	public static String printSamedigits(int x) {// 1 2 3

		if (x == 0) {
			return " ";
		}
		int r = x % 10;
		x = x / 10;
		String a = printSamedigits(x);
		a = a + r;
		return a + " ";

	}

	public static int countdigits(int x, int count) {

		if (x == 0) {

			return count;
		}

		x = x / 10;
		count = count + 1;
		int co = countdigits(x, count);
		return co;

	}

	public static int adddigit(int x, int sum) {
		if (x == 0) {
			return sum;
		}
		int r = x % 10;
		x = x / 10;
		sum += r;
		int add = adddigit(x, sum);
		return add;

	}

	public static String reverseDigits(int x, String str) {
		if (x == 0) {
			return str;
		}

		int r = x % 10;
		x = x / 10;
		str += r + " ";
		String a = reverseDigits(x, str);
		return a;

	}

	// {1,2,3,4,5,6,7,8,9} find index of 5
	public static int findArrayIndex(int arr[], int i, int getindex) {

		if (arr[i] == 5) {
			getindex = i;
			return getindex;
		}
		int a = findArrayIndex(arr, i + 1, getindex);
		return a;

	}

	public static int maxElementInArray(int arr[], int i, int size, int max) {
//		Integer.MIN_VALUE
		if (i == size) {
			return max;
		}

		if (arr[i] > max) {
			max = arr[i];

		}
		int a = maxElementInArray(arr, i + 1, size, max);
		return a;
	}

	public static int minElementInArray(int arr[], int i, int size, int min) {

		if (i == size) {

			return min;
		}
		if (min > arr[i]) {
			min = arr[i];
		}
		int a = minElementInArray(arr, i + 1, size, min);
		return a;
	}

	public static int[] maxandmin(int arr[], int i, int size, int max, int min) {
		if (i == size) {
			int ans[] = { max, min };
			return ans;

		}
		if (arr[i] > max) {
			max = arr[i];
		}

		if (min > arr[i]) {
			min = arr[i];
		}

		int[] a = maxandmin(arr, i + 1, size, max, min);
		return a;
	}

	public static void reversearray(int[] arr, int size, int fst, int last) {
		// System.out.println("==>"+fst + " " + last);

		if (size / 2 == 0)
			return;
		int temp = arr[fst];
		arr[fst] = arr[last];
		arr[last] = temp;

		reversearray(arr, size - 1, fst + 1, last - 1);

	}
}
