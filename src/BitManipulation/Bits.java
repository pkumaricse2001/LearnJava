package BitManipulation;

import java.util.*;

public class Bits {
	static Scanner sc = new Scanner(System.in);

	public static void main(String args[]) {
		int n = 5;
		boolean checkbit = getBit(n);
		if (checkbit == true) {
			System.out.println("bit is one");
		} else {
			System.out.println("bit is zero");
		}

		System.out.println(setBit(n)); // ====> setBit

		System.out.println(clearBit(n)); // ====> clearBit

		int updatedBit = (updateBit(n));
		System.out.println(updatedBit);

	}

	public static Boolean getBit(int n) {

		int pos = 2;
		int bitmask = 1 << pos;

		if ((bitmask & n) == 0) {
			return false;
		} else {
			return true;
		}

	}

	public static int setBit(int n) {

		int pos = 1;
		int bitmask = 1 << pos;

		int newnum = bitmask | n;

		return newnum;
	}

	public static int clearBit(int n) {
		int pos = 2;
		int bitMask = 1 << pos;
		int notBitmask = ~(bitMask);
		int newNum = notBitmask & n;
		return newNum;
	}

	public static int updateBit(int n) {
		int oper = sc.nextInt();

		int pos = 1;
		if (oper == 1) {
			int newbitMask = 1 << pos; // set bit
			int newNum1 = newbitMask | n;
			return newNum1;

		} else {
			int bitMask = 1 << pos;
			int notBitmask = ~(bitMask);
			int newNum2 = notBitmask & n;
			return newNum2;

		}

	}

}
