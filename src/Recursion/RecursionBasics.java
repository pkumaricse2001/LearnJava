package Recursion;

public class RecursionBasics {
	public static void main(String[] args) {
		// print 1 2 3 4 5 6 7 8 9 take input 9 from user
		// print 9 8 7 6 5 4 3 2 1 take input 9 from user
		// print 5 6 7 8 9 take input 9 from user
		// print 5 4 3 2 1 take input 9 from user
		// print even number between 0 to n ie, if n = 10 then ans = 0 2 4 6 8 10
		// find sum of n natural number using recursion do not use n*(n+1)/2 - print in main
		// find product of n natural number using recursion - print in main
		// print all digits of a number. eg 123456789 -> print 9 8 7 6 5 4 3 2 1 - print in main
		// print all digits of a number. eg 123456789 -> print 1 2 3 4 5 6 7 8 9 - print in main
		// count all the digits of a number - print in main
		// add all the digits of a number - print in main
		// reverse all the digits of a number - print in main
		// print array element using recursion - print in main
		// search element in an array eg: {1,2,3,4,5,6,7,8,9} find index of 5 - print in main
		// find max in array - print in main
		// find min in an array - print in main
		// find max and min both in an array - print in main
		// reverse an array - print in main
		int n = 10;

		// print1To9(n); // space(); // // print9To1(n); // space(); // //
//		print5To9(n); // space(); // // print5To1(n); // space(); // // print1To5(n);
//
//		space();
//
//		print1_9_1(n);
//		space();
//
//		print1_5_1(n);
//		space();
//
//		pppp(1, n);
//		space();

		int i = 0;
		even0to10(n);
		space();

		sumofNaturalNo(i, n);
		space();

		productof_N_no(1, n);
		space();

		int x = 123456789;

		printdigits(x);
		space();

		printSamedigits(x);
		space();

		int count = 0;
		countdigits(x, count);
		space();

		adddigit(x, count);
		reverseDigits(x);
		space();

		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 11 };
		int size = arr.length;
		printArrayElement(arr, count, size);
		space();

		findArrayIndex(arr, 0, 0);

		int max = Integer.MIN_VALUE;
		maxElementInArray(arr, 0, size, max);// { 1, 2, 3, 4, 5, 6, 7, 8, 11 };

		int min = Integer.MAX_VALUE;
		minElementInArray(arr, 0, size, min);

		maxandmin(arr, 0, size, max, min);

		reversearray(arr, 0, size);
	}

	public static void space() {
		System.out.println(" ");

	}

	public static void print1To9(int n) {
		if (n == 0)
			return;
		print1To9(n - 1);
		if (n < 6)
			System.out.print(n + " ");

	}

	public static void print9To1(int n) {

		if (n == 0)
			return;
		if (n > 4)
			System.out.print(n + " ");
		print9To1(n - 1);

	}

	public static void print5To9(int n) {
		if (n == 4)

			return;
		print5To9(n - 1);
		System.out.print(n + " ");

	}

	public static void print5To1(int n) {
		if (n == 4)
			return;
		System.out.print(n - 4 + " ");
		print5To1(n - 1);

	}

	public static void print1To5(int n) {
		if (n == 0)
			return;
		print1To5(n - 1);

		if (n >= 6)
			return;
		System.out.print(n + " ");

	}

	public static void print1_9_1(int n) {
		if (n == 0)
			return;
		System.out.print(n + " ");
		print1_9_1(n - 1);
		System.out.print(n + " ");

	}

	public static void print1_5_1(int n) {
		if (n == 0)
			return;
		if (n < 6) {
			System.out.print(n + " ");
		}
		print1_5_1(n - 1);

		if (n < 6) {
			System.out.print(n + " ");
		}
	}

	public static void pppp(int i, int n) {
		if (i == n + 1)
			return;
		System.out.print(i + " ");
		pppp(i + 1, n);
		System.out.print(i + " ");
	}

	public static void even0to10(int n) {// 10 9 8 7 6 5
		if (n == -1)
			return;

		even0to10(n - 1); // 9 8 7 6 5
		if (n % 2 == 0)
			System.out.print(n+" ");

	}

	public static void sumofNaturalNo(int i, int n) {
		if (n == 0) {
			System.out.print(i + " ");
			return;
		}
		i = i + n;
		sumofNaturalNo(i, n - 1);
	}

	public static int sumofNaturalNoNew(int i, int n) {
		if (n == 0) {
			return 0;
		}
		int sum = sumofNaturalNoNew(i, n - 1);
		i = sum + n;
		return i;

	}

	public static void productof_N_no(int i, int n) {
		if (n == 0) {
			System.out.print(i + " ");
			return;
		}
		i = i * n;
		productof_N_no(i, n - 1);

	}

	public static void printdigits(int x) { // n= 123 12 1

		if (x == 0)
			return;

		int r = x % 10;
		x = x / 10;
		System.out.print(r + " ");
		printdigits(x);

	}

	public static void printSamedigits(int x) {
		if (x == 0)
			return;
		int r = x % 10;
		x = x / 10;
		printSamedigits(x);
		System.out.print(r + " ");

	}

	public static void countdigits(int x, int count) {

		if (x == 0) {
			System.out.println(count);
			return;
		}

		x = x / 10;
		count = count + 1;
		countdigits(x, count);

	}

	public static void adddigit(int x, int sum) {
		if (x == 0) {
			System.out.println(sum);
			return;
		}
		int r = x % 10;
		x = x / 10;
		sum = sum + r;

		adddigit(x, sum);

	}

	public static void reverseDigits(int x) {
		if (x == 0)
			return;

		int r = x % 10;
		x = x / 10;
		System.out.print(r + " ");
		reverseDigits(x);

	}

	public static void printArrayElement(int arr[], int index, int size) {
		if (index == size) {
			return;
		}
		System.out.print(arr[index] + " ");
		printArrayElement(arr, index + 1, size);

	}

	// {1,2,3,4,5,6,7,8,9} find index of 5
	public static void findArrayIndex(int arr[], int i, int getindex) {

		if (arr[i] == 5) {
			getindex = i;
			System.out.println(getindex);
			return;
		}
		findArrayIndex(arr, i + 1, getindex);

	}

	public static void maxElementInArray(int arr[], int i, int size, int max) {
//		Integer.MIN_VALUE
		if (i == size) {
			System.out.println(max);
			return;
		}

		if (arr[i] > max) {
			max = arr[i];

		}
		maxElementInArray(arr, i + 1, size, max);
	}

	public static void minElementInArray(int arr[], int i, int size, int min) {

		if (i == size) {
			System.out.println(min);
			return;
		}
		if (min > arr[i]) {
			min = arr[i];
		}
		minElementInArray(arr, i + 1, size, min);
	}

	public static void maxandmin(int arr[], int i, int size, int max, int min) {
		if (i == size) {
			System.out.println("max  : " + max);
			System.out.println("min : " + min);
			return;
		}
		if (arr[i] > max) {
			max = arr[i];
		}

		if (min > arr[i]) {

			min = arr[i];
		}

		maxandmin(arr, i + 1, size, max, min);
	}

	public static void reversearray(int arr[], int i, int size) {
		if (i == size)
			return;

		reversearray(arr, i + 1, size);
		System.out.print(arr[i]+" ");

	}
}
