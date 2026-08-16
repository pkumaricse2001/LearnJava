package Recursion;

public class Recursion {

	public static int fst = -1;
	public static int last = -1;

	
	

	public static void main(String[] args) {
		int n = 5;
		int i = 2;
//		printnumber(n);
//		printnumber2(1);
		int sum = 0;
//		printsum(1,5, 0);

		int fac = 1;
//		printfactorial(1, n, fac);

		int a = 0;
		int b = 1;
//		printfebonacci(n, a, b, sum);

//		int ans = square(i, n);
//		System.out.println(ans);

//		System.out.println(powerP(i, n));

//		String name = "hello";
//		int size= name.length();
//		reverseStr(name,size);

		String myword = "qwertyuiwwwww";
		int siz = myword.length();
		int[] v =findIndex( myword,siz, 0);
		System.out.println(v[0]+"  "+v[1]);
		
		
		
		

	}

	public static void printfebo(int n, int a, int b, int sum) {

		printfebonacci(n, a, b, sum);

	}

	// Print numbers from 5 to 1.
	public static void printnumber(int n) {
		if (n == 0) { // base case
			return;
		}
		System.out.println(n);
		printnumber(n - 1);

	}

	// Q2. Print numbers from 1 to 5.
	public static void printnumber2(int n) {
		if (n == 6)
			return;

		System.out.println(n);
		printnumber2(n + 1);

	}

	// Print the sum of first n natural numbers.
	public static void printsum(int i, int n, int sum) {
		if (i == n) {
			sum += i;
			System.out.println(sum);
			return;

		}
		sum += i;
		printsum(i + 1, n, sum);

	}

	// Print factorial of a number n.
	public static void printfactorial(int i, int n, int fac) {
		if (i == n) {
			fac *= i;
			System.out.println(fac);
			return;
		}
		fac *= i;
		printfactorial(i + 1, n, fac);

	}

// 	Q5. Print the fibonacci sequence till nth term.
	public static void printfebonacci(int n, int a, int b, int sum) {
		if (n <= 0) {
			return;
		}
		sum = b + a;
		b = a;
		a = sum;
		System.out.println("===> " + sum);
		printfebonacci(--n, a, b, sum);
	}

	// Print x^n (with stack height = n)
	public static int power(int x, int n) {
		// base case1
		if (n == 0) {
			return 1;
		}
		// base case2
		if (x == 0) {
			return 0;
		}

		int xn = power(x, n - 1);
		xn = xn * x; // returning values 1,2,3,4,5;
		return xn;

	}

//	Q7. Print x^n (with stack height = logn) 
	public static int powerP(int x, int n) {
		if (n == 0)
			return 1;
		if (n % 2 == 0) {
			return powerP(x, n / 2) * powerP(x, n / 2);
		} else {
			return x * powerP(x, n / 2) * powerP(x, n / 2);
		}
	}

	public static void reverseStr(String name, int size) {

		if (size == 0) {
			return;

		}
		System.out.println(name.charAt(size - 1));
		reverseStr(name, size - 1);

	}

	public static int [] findIndex(String name, int size, int index) {

		if (index == size) {
			int [] b = {fst,last};
//			int[] b = new int[2];
//			b[0] = fst;
//			b[1] = last;
			return b;
		}
		char element = 'w';
		if (name.charAt(index) == 'w') {
			if (fst == -1) {
				fst = index;
			}
				
				else {
					last =index;
				}
			
		}

		int []a=findIndex(name, size, index + 1);
		return a;

	}
}
