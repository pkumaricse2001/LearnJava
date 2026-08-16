package String;

import java.util.*;

public class StringBld {
	static Scanner scan = new Scanner(System.in);

	public static void main(String args[]) {

//		declr();
//		getChar();
//		changechar();
//		insert();
//		delete();
//		appnd();// + length also here
//		reverseStrN();
		reverseStr();

		// TSRS // Scanner scan = new Scanner(System.in); // StringBuilder sb = new
		//new StringBuilder(scan.next()); // System.out.println(replacingchar(sb));

//		StringBuilder sb = new StringBuilder(scan.next());
//		System.out.println(displyUsername(sb));

//		int input = scan.nextInt();
//		int result = combinedLength(input);
//		System.out.println(result);
	}
	
	
	 

	// declaration
	public static void declr() {
		StringBuilder sb = new StringBuilder("HelloWorld");
		System.out.println(sb);
	}

	// get a character from name
	public static void getChar() {
		StringBuilder sb = new StringBuilder("Tony");
		System.out.println(sb.charAt(3));
	}

//	change a Character at Name
	public static void changechar() {
		StringBuilder sb = new StringBuilder("Tony");
		sb.setCharAt(0, 'P');
		System.out.println(sb);

	}

//	Insert a Character at Some Index
	public static void insert() {
		StringBuilder sb = new StringBuilder("Tony");
		sb.insert(0, 'S');
		System.out.println(sb);

	}

//	Delete char at some Index
	public static void delete() {
		StringBuilder sb = new StringBuilder("Tony");
		sb.insert(0, 'S');// insering
		System.out.println(sb);
		sb.delete(0, 1); // deleting
		System.out.println(sb);

	}

//	Append a char

	public static void appnd() {
		StringBuilder sb = new StringBuilder("Tony");
		sb.append("Stark");
		System.out.println(sb);

		// length
		System.out.println(sb.length());

	}

//	Reverse a String (using normal)
	public static void reverseStrN() {
		StringBuilder sb = new StringBuilder("Tony");
		String revers = "";

		for (int i = sb.length() - 1; i >= 0; i--) {
			revers += sb.charAt(i);

		}
		System.out.println(revers);

	}

//	Reverse a String (StringBuilderr)
	public static void reverseStr() {
		StringBuilder sb = new StringBuilder("STony");

		for (int i = 0; i < sb.length() / 2; i++) {
			int front = i;
			int back = sb.length() - 1 - i;

			char fstchr = sb.charAt(front);
			char lstchr = sb.charAt(back);

			sb.setCharAt(front, lstchr);
			sb.setCharAt(back, fstchr);

		}
		System.out.println(sb);

	}

//	Take an array of Strings input from the user & find the cumulative (combined) 
//	length of all those strings.
	public static int combinedLength(int size) {
		StringBuilder nameArr[] = new StringBuilder[size];
		Scanner scan = new Scanner(System.in);
		int length = 0;

		for (int i = 0; i < size; i++) {
			nameArr[i] = new StringBuilder(scan.next());
			length += nameArr[i].length();

		}

		return length;

	}

//	Input a string from the user.
//	in which you will replace the letter ‘e’ in the original string 
//	with letter ‘i’.	
	public static StringBuilder replacingchar(StringBuilder sb) {
		for (int i = 0; i < sb.length(); i++) {

			if (sb.charAt(i) == 'e') {
				sb.delete(i, i + 2);
				sb.insert(i, "i");
			}

		}

		return sb;
	}

//	Input an email from the user.You have to create a username from the 
//	email by deleting the part that comes after ‘@’.Display that username 
//	to the user.
	public static StringBuilder displyUsername(StringBuilder email) {
	
		for (int i = 0; i < email.length(); i++) {
			if (email.charAt(i) == '@') {
				email.delete(i, email.length());

			}
		}
		return email;
	}

	public static void learnArr() {
		Scanner sc = new Scanner(System.in);
		int intArr[] = new int[3]; // [ , , ] -> int eg- 1, 37654,32, 6
		intArr[0] = 1234;
		intArr[1] = 2345;
		intArr[2] = 1234;

		char charArr[] = new char[3]; // [ , , ] -> char eg- 'd' , 't'
		charArr[0] = 's';
		charArr[1] = 'f';
		charArr[2] = 'g';

		String strArr[] = new String[3]; // [ "sdfgh" , , ] -> String eg- new String("sdf")
		strArr[0] = "sdfg";
		strArr[1] = "asdfg";
		strArr[2] = "dfgh";

		StringBuilder sbArr[] = new StringBuilder[3]; // [ "sdfg" , , ] -> StringBuilder eg- new StringBuilder("Tony"),
														// new
														// StringBuilder("Cruse")
		sbArr[0] = new StringBuilder("Tony");
		sbArr[1] = new StringBuilder("Cruse");
		sbArr[2] = new StringBuilder("fghjk");

		String word = sc.next(); // "abc"
		sbArr[0] = new StringBuilder(word); // abc

		sbArr[1] = new StringBuilder(sc.next()); // "def"
		sbArr[2] = new StringBuilder(sc.next()); // "ghi"

		// ["abc", "def", "ghi"]

		System.out.println(sbArr[0]); // "abc"
		System.out.println(sbArr[1]); // "def"
		System.out.println(sbArr[2]); // "ghi"

		StringBuilder sb1 = sbArr[0]; // "abc"

	}

}
/*
 * 
 * int intArr[] = new int[3] // [(int)1, 2, 3]
 * 
 * 
 */
