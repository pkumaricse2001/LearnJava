package CodingNinga.Array2D;

public class Concepts2D {
	public static void main(String[] args) {
		// concepts();
		// concept();
		// accessing_Elements();
		//nullPointerException();
		//jaggedArray(); differ lengthof column
		//print2dArray();
//		printByFOrEachLoop();
//		Largestcolumn();
//		LargestRowOrColumn();
	
	}

	public static void concepts() {
		int A[][] = new int[3][4];
		int B[][] = new int[3][4];
		int[] C[] = new int[6][4];
		int[] D, E, F; // all single array

		E = new int[5];
		int[] p, q, r[];// r is 2d array

	}

	public static void concept() {
		int A[][] = new int[3][4];
		System.out.println(A);// 2d
		System.out.println(A[0]);// single dim

	}

	public static void accessing_Elements() {
		int A[][] = new int[3][4];
		int B[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		System.out.println(B);// address giving

		// also address of index 0 of raw
		System.out.println(B[0]);

		// give data
		System.out.println(B[0][1]);

//		System.out.println(A);
//		System.out.println(A[1]);
//		System.out.println(A[2]);

	}

	public static void print2dArray() {
		int A[][] = new int[3][4];
		int B[][] = { { 1, 2,3 }, { 4, 5, 6 }, { 7, 8, 9 } };
		System.out.println("======="+B.length); //give the raw length
		System.out.println("======="+B[0].length); //lenth of colums of 0th raw
		
		
		for (int i = 0; i < 3; i++) {// raws
			for (int j = 0; j < 4; j++) {// columns
				System.out.print(A[i][j]+" ");
			}
			System.out.println();
		}

	}
	//no need of length
	public static void printByFOrEachLoop() {
		int B[][] = { { 1, 2,3 }, { 4, 5, 6 }}; //,{ 7, 8, 9 } };
		for (int i []:B) {// raws
			for (int j:i) {// columns
				System.out.print(j+" ");
			}
			System.out.println();
		}
		System.out.println("---------- ");

	}
	
	public static void Largestcolumn() {
		int B[][] = {{ 1, 2,3 }, { 4, 5, 6 }};
		int sum = 0, max = 0,c=0;
		
		for(int i =0;i<3;i++) {
			sum=0; c=0;
			for(int j =0;j<2;j++) {
				sum+=B[j][i];
				c=i;
				
				
			}
			if(sum>max) {
				c=i;
				max= sum;
			}
		}
		System.out.println(max);
		System.out.println(c);
		
	}
	
	public static void LargestRowOrColumn() {
		int B[][] = {{ 1, 2,3 }, { 4, 5, 6 }};
		int sum = 0, maxrow = 0,c=0,maxcol = 0;
		
		
	}
	
	public static void nullPointerException() {
		int A[][] = new int[3][];//no cloumn exist not even 0
		System.out.println(A);
		
		for(int i=0;i<A.length;i++) {
			System.out.println(A[i]);
			//output
//			null ----
//			null ----
//			null ----
		}
		System.out.print(A[0][0]); // java.lang.NullPointerException:
		
		
	}
	
	public static void jaggedArray() {
		int A[][] = new int[3][];
		A[0]=new int[4];
		A[1] = new int[5];
		A[2] = new int[10];
		
		for(int i=0;i<A.length;i++) {
			for(int j=0;j<A[i].length;j++) {
			System.out.print(A[i][j]+" ");
			}
			System.out.println();
		}
		
	}
}
