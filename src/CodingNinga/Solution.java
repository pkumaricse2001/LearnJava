package CodingNinga;

//class Integer {
//	static int val;
//	static int MAX_VALUE = 123456;
//	static int MIN_VALUE = -12345;
//	
//	static int byteValue() {
//		return 1234567890;
//	}
//	static int parseInt(String str) {
//		int val = 0;
//		for(int i = 0; i < str.length(); i++) {
//			val = val*10 + (str.charAt(i)-'0');
//		}
//		return val;
//	}
//}

class Calculater {
	static int max_val = 100;
	static int min_val = -100;
	
	static int add(int a, int b) {
		return a+b;
	}
	static int substract(int a, int b) {
		return a-b;
	}
	static int devide(int a, int b) {
		return a/b;
	}
}




public class Solution {
	public static void main(String[] args) {
		System.out.println(Integer.MAX_VALUE);
		System.out.println(Integer.MIN_VALUE);
		Integer val = 100;
		int valg = Integer.parseInt("123456890");
		System.out.println(valg);
		
		System.out.println(Calculater.add(1, 3));
		System.out.println(Calculater.substract(1, 3));
		System.out.println(Calculater.max_val);
	}
}
