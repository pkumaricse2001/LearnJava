package Recursion;

public class Recursion_Advanced {

	public static int fst = -1;
	public static int last = -1;
	public static String s = " ";

	public static void main(String args[]) {
		int n = 3; // number of discs;
		int count = 0;
		int sour = 1, help = 2, dest = 3;
		// towerOfHanoi(n, sour, help, dest);

		String str = "abcdefghii";
		int size = str.length();
		System.out.println(reverseStr(str, 0, size));

		int ab[] = fstAndLastIndex(str, 0);
		System.out.println(ab[0] + " " + ab[1]);

		int[] num = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
		isArraySorted(num, 0);

		String strr = "wewewertyuiwop";
		int sZ = strr.length();
		int lastidx = sZ - 1;

		moveXToEnd(strr, sZ, 'w', 0, lastidx);

	}

	public static void towerOfHanoi(int n, int sour, int help, int dest) {
		if (n == 1) {
			System.out.println("moving " + n + "from" + sour + "  to  v " + dest);
			return;
		}
		towerOfHanoi(n - 1, sour, dest, help);

		System.out.println("moving" + n + "from" + sour + "to" + dest);

		towerOfHanoi(n - 1, help, sour, dest);

	}

	public static String reverseStr(String str, int i, int size) {
		if (i == size) {

			return " ";
		}

		String result = reverseStr(str, i + 1, size);
		return result + str.charAt(i);

	}

	public static int[] fstAndLastIndex(String alpha, int i) {
		if (i == alpha.length()) {
			int ar[] = { fst, last };
			return ar;
		}
		if (alpha.charAt(i) == 'i') {
			if (fst == -1) {
				fst = i;
			} else
				last = i;
		}
		int[] a = fstAndLastIndex(alpha, i + 1);
		return a;

	}

	public static void isArraySorted(int[] arr, int i) {
		/*
		 * if (i >= arr.length - 1) { System.out.println("arry  sorted"); return; }
		 */

		if (i == arr.length - 1) {
			System.out.println("arry sorted");
			return;
		}
		if (arr[i] > arr[i + 1]) {
			System.out.println("arry not sorted");
			return;
		}

		isArraySorted(arr, i + 1);

	}

	public static void moveXToEnd(String strr, int size, char element, int i, int lastidx) {
		if (i == size) { 
			return;
		}
		if (strr.charAt(i) == element) {
			char temp = strr.charAt(lastidx);
			lastidx = i;
		}

		String str = " ";
		str += str.charAt(i);

		moveXToEnd(strr, size, element, i + 1, lastidx - 1);
	}
}
