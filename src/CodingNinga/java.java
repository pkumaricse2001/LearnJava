package CodingNinga;

import java.util.*;

public class java {
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		// TypeCasting
		System.out.println(Math.sqrt(19));
		System.out.println(Integer.MAX_VALUE);
		System.out.println(Long.MAX_VALUE);
		System.out.println(Float.MAX_VALUE);
		System.out.println(Double.MAX_VALUE);
		System.out.println(Long.MAX_VALUE < Float.MAX_VALUE);

//		birthYear();
//		birthYer();
//		birthYar();
//		brthYar();
//		Concate();
//		Concat();
//		percentage();
//
//		// new method w/out using if condition
//		greatest();
//
//		// bitwise operator
//		bitwiseOp();
//		posOrNot();
//		// if_else
//
//		schloreligibility();
//		switchCase();
//		primeOrNot();
//		Fst4Even();
//		printdigits();
//		guess();
		// isPrime();
		// calcius();
		cal();

	}

	public static void birthYear() {
		short currentYear = 2030;
		byte age = 39;
		int bY = (currentYear - age); // internally it is saved as integer so that is why assign it in an integer
		System.out.println(bY);

	}

	public static void birthYr() {
		short currentYear = 2030;
		byte age = 39;
		short a1 = age;
		int bY = (currentYear - a1); // internally it is saved as integer so that is why assign it in an integer
		System.out.println(bY);

	}

	public static void birthYer() {
		short currentYear = 2030;
		byte age = 39;
		int bY = (currentYear - age);
		long By = bY;
		System.out.println(By);

	}

	public static void birthYar() {
		short currentYear = 2030;
		float age = 39.5f;
		float bY = (currentYear - age);

		System.out.println(bY);

	}

	public static void brthYar() {
		short currentYear = 2030;
		byte age = 39;
		short bY = (short) (currentYear - age);
		byte cY = (byte) currentYear;// explicitly changing to byte data loss

		System.out.println(bY);
		System.out.println(cY);

	}

	public static void Concate() {
		String fstName = "HELLO";
		String lstName = "world";
		String ful = fstName + " " + lstName;
		System.out.println(ful);

	}

	public static void Concat() {
		char a1 = 'a';
		char a2 = 'b';
		System.out.println(a1 + a2);// 195
		System.out.println(a2 + 1);

		// typeCasting
		char a3 = (char) (a2 + 1);
		System.out.println(a3);// changed to char 'C'

	}

	public static void percentage() {
		float total = 800f;
		int scored = 540;

		double percent = (scored / total) * 100;

		System.out.println(percent);
	}

	public static void greatest() {
		int a = 2;
		int b = 3;
		int c = 4;

		boolean bisNotgreatest = (b < a) || (b < c);
		/*
		 * boolean A = (a>b)&&(a>c); boolean B = (b>a)&&(b>c); boolean C = (c>b)&&(c>a);
		 */
		/*
		 * System.out.println(A); System.out.println(B); System.out.println(C);
		 */
		System.out.println(bisNotgreatest);

	}

	public static void bitwiseOp() {
		System.out.println(4 << 1);
		System.out.println(4 >> 1);
		System.out.println(4 >>> 1);
		System.out.println(-4 << 1);
		System.out.println(-4 >> 1);
		System.out.println(-4 >>> 1); // 2nd highest last is 6
		System.out.println(Integer.MAX_VALUE); // highest no
	}

	public static void posOrNot() {

		int a = sc.nextInt();
		if (a > 0) {
			System.out.println("no is postive");
		}

	}

	public static void schloreligibility() {
		int marks = sc.nextInt();

		if (marks >= 65) {
			float gpa = sc.nextFloat();
			int stars = sc.nextInt();
			if (gpa >= 3.5 || stars >= 3) {
				System.out.println("eligible");
			}
		} else
			System.out.println("not eligible");

	}

	public static void switchCase() {
		int dayNum = sc.nextInt();

		switch (dayNum) {
		case 1:
			System.out.println("Monday");
			break;

		case 2:
			System.out.println("tuesday");
			break;

		case 3:
			System.out.println("wednesday");
			break;

		case 4:
			System.out.println("thrusday");
			break;

		case 5:
			System.out.println("friday");
			break;

		case 6:
			System.out.println("saturday");
			break;

		case 7:
			System.out.println("sunday");
			break;

		default:
			System.out.println("put the valid number");
		}

	}

	public static void scu() {
		int x = sc.nextInt();
		int y = sc.nextInt();
		int z = sc.nextInt();

		int a = (x > y) ? (x > z ? x : z) : (y > z ? y : z);
	}

	public static void s() {

		/*
		 * if(Z < X+Y || Y < X+Z || X < Y+Z ){ if(Z != X+Y && Y != X+Z && X != Y+Z){ if
		 * (X!=Y && X != Z && Y!=Z){
		 * 
		 * 
		 * else if(X == Y || Y== Z || Z == X){ System.out.println("Isosceles Triangle");
		 * } else if (X!=Y && X != Z && Y!=Z){ System.out.println("Scalene Triangle"); }
		 * else if(X==Y && X == Z && Y== Z){ System.out.println("Equilateral Triangle");
		 * } } } else { System.out.println("Not a Triangle"); }
		 * 
		 * 
		 * else { System.out.println("Not a Triangle"); } }
		 * 
		 * 
		 * 
		 * else { System.out.println("Not a Triangle"); }
		 */

		int age = sc.nextInt();
		double income = sc.nextDouble();
		boolean loan = sc.nextBoolean();

		if (age >= 18 && income >= 187912.00 && loan != true) {
			System.out.println("You are eligible for the loan.");
		} else
			System.out.println("You are not eligible for the loan.");

		int salary = sc.nextInt();
		char grade = sc.next().charAt(0);
		int allow = 0;

		if (grade == 'A') {
			allow = 1700;
		} else if (grade == 'B') {
			allow = 1500;
		} else
			allow = 1300;

		double HRA = (1.0 * salary * 20) / 100;
		double DA = (1.0 * salary * 50) / 100;
		double PF = (1.0 * salary * 11) / 100;

		System.out.println(salary + HRA + DA + allow - PF);

	}

	public static void primeOrNot() {
		int n = sc.nextInt();
		int flag = 0;
		for (int i = 2; i < n; i++) {

			if (n % i == 0) {

				flag = 1;
				break;
			}
		}
		if (flag == 0) {
			System.out.println("prime");
		} else
			System.out.println("not prime");

	}

	public static void Fst4Even() {
		int n = sc.nextInt();
		int flag = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0) {
				flag--;
				System.out.println(i);
				if (flag == 0)
					break;
			}

		}
	}

	public static void printdigits() {
		int n = sc.nextInt();
		while (n != 0) {
			System.out.print(n % 10);
			n = n / 10;
		}
	}

	public static void guess() {
		int guessnum;
		int randomnum = 4; // not want
		do {
			System.out.println("enter numbers");
			guessnum = sc.nextInt();
		} while (guessnum != randomnum);
	}

	public static void isPrime() {
		int n = sc.nextInt();
		// boolean prime= true;
		for (int i = 2; i < n; i++) {
			boolean prime = true;

			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					prime = false;
					break;
				}

				if (prime) {
					System.out.println(i);

				}
			}
		}
	}

	public static void choice() {
		// Write your code here
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		char N = ' ', C = ' ';
		char choice = sc.next().charAt(0);
		int sum = 0, product = 1;

		if (x >= 1 && x <= 12) {
			for (int i = 1; i <= x; i++) {
				if (choice == N) {
					sum += i;
				} else {
					product *= C;
				}

			}
			if (sum > 1)
				System.out.println(sum);

			else if (product > 1)
				System.out.println(product);
		}

	}

	public static void calcius() {
		int S = sc.nextInt();
		int E = sc.nextInt();
		int W = sc.nextInt();
		int c = 0;

		for (int i = S; i < E; i = i + W) {
			c = (i - 32) * 5 / 9;
			// System.out.println(i);
			System.out.println(i + "  " + c);

		}
	}

	public static void cal() {
		// Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for (int i = 1; i <= n; i++) {
			// space
			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			// number
			for (int j = 1; j <= i; j++) {
				System.out.print(i + " ");
			}
			System.out.println();

		}
	}
}
