package CodingNinga.advString;

public class advProblems {

	public static void main(String[] args) {
		System.out.println(highestOccuringChar());
		System.out.println(isPermutation());
		System.out.println(getCompressedString());

	}

	public static char highestOccuringChar() {
		String str = " pujjjaaaa";
		int max = -1;
		int arr[] = new int[256];
		char c = ' ';

		for (int i = 0; i < str.length(); i++) {
			arr[str.charAt(i)] += 1;
		}

		for (int i = 0; i < str.length(); i++) {
			if (max < arr[str.charAt(i)]) {
				max = arr[str.charAt(i)];
				c = str.charAt(i);
			}
		}
		return c;
	}

	public static boolean isPermutation() {
		// Your code goes here
		String str1 = "pppjjaaauu";
		String str2 = "jjaaauuppp";
		if (str1.length() != (str2.length())) {
			return false;
		}
		int arr[] = new int[256];
		for (int i = 0; i < str1.length(); i++) {
			arr[str1.charAt(i)] += 1;
			arr[str2.charAt(i)] -= 1;
		}

		// boolean yes = true;
		// boolean flag=false;
		// int flag =0;
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0)
				return false;
		}
		return true;

	}

	public static String getCompressedString() {
		// Write your code here.
		String str = "aaabbccdddda";
		int count = 1;
		String ans = "";
		char ch = str.charAt(0);
		for (int i = 1; i < str.length(); i++) {
			if (ch == str.charAt(i)) {
				count++;
			}

			else {
				ans += ch;
				if (count > 1) {
					ans += count;
				}
				count = 1;
				ch = str.charAt(i);
			}

			if (i == str.length() - 1) {
				ans += ch;
				if (count > 1) {
					ans += count;
					count = 1;
				}
			}
		}
		return ans;
	}
}
