package Problems;                        //   (1)

/******
 *****
 *****
 *****
 * 
 * public class Pattern { public static void main(String[] args) {
 * 
 * int i; int j; for(i=0; i < 4; i++) { for(j=0; j<5; j++) {
 * System.out.print("*"); } System.out.println(); }
 * 
 * } }
 */

//public class Pattern {   
//	public static void main(String[] args) {   
//    *
//    **
//    ***
//    ****
//	int n=4;
//	 
//	for(int i=0; i < n; i++) {
//		for(int j=0; j<=i; j++) {
//			System.out.print("*");
//		}
//		System.out.println();
//	}
//	  
//  }
//}

//
//public class Pattern {   
//	public static void main(String[] args) {   

//     ****
//     ***
//     **
//     *

//	int n=4;
//	 
//	for(int i=n; i > 0; i--) {
//		for(int j=0; j<i; j++) {
//			System.out.print("*");
//		}
//		System.out.println();
//	}
//	  
//  }
//}


//
//public class Pattern {
//	public static void main(String[] args) {
//		
//		    *
//		   **
//		  ***
//		 ****
//		int n = 4;
//
//		for (int i = 0; i < n; i++) {
//			for (int s = 0; s < n - i; s++) {
//				System.out.print(" ");
//			}
//			for (int j = 0; j <= i; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//
//	}
//}

//
//public class Pattern {
//	public static void main(String[] args) {
////		1
////		1 2
////		1 2 3
////		1 2 3 4
//		int n = 4;
//
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(j);
//				
//			}
//			System.out.println();
//		}
//
//	}
//}



//public class Pattern {
//	public static void main(String[] args) {
////		12345
////		1234
////		123
////		12
////		1
//		int n = 5;
//
//		for (int i = n; i >= 1; i--) {
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(j);
//				
//			}
//			System.out.println();
//		}
//
//	}
//}
///


//public class Pattern {
//	public static void main(String[] args) {
//		1
//		2 3
//		4 5 6
//		7 8 9 10
//		11 12 13 14
//		int n = 5;
//		int num = 1;
//
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(num+ " ");
//				num++;
//				
//			}
//			System.out.println();
//		}
//
//	}
//}


//public class Pattern {
//	public static void main(String[] args) {
////		1
////		2 3
////		4 5 6
////		7 8 9 10
////		11 12 13 14
//		int n = 5;
//		int num = 1;
//
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(num+ " ");
//				num++;
//				
//			}
//			System.out.println();
//		}
//} S
//	}





//1
//0 1
//1 0 1
//0 1 0 1
//1 0 1 0 1
public class Pattern {
	public static void main(String[] args) {


		  int n = 5;
        int sum = 0;    
		for (int i = 1; i <= n; i++) {
			
			for (int j = 1; j <= i; j++) {
				 
				     sum=i+j;
				if(sum % 2 == 0)
				   System.out.print(1+ " ");
				else
					System.out.print(0+ " ");
			}
			System.out.println();
		}

	}
}

 

                                               // ****ADVANCED******
//public class Pattern {
//	public static void main(String[] args) {
//
////		   *****
////		  *****
////		 *****
////		***** 
//		
//		int n = 5;
//		int m = 5;
//          for (int i = 1; i <= n; i++) {
//        	for(int s = 1; s <= n-i; s++){
//        	         System.out.print(" ");
//        	                 }
//			
//			for (int j = 1; j <= m; j++) {
//				
//					  System.out.print("*");
//					  
//			}
//			System.out.println();
//		}
//	
//	}
//}


///   1    
//   2 2 
//  3 3 3 
// 4 4 4 4 
//5 5 5 5 5 
//    

//public class Pattern {
//	public static void main(String[] args) {
//	 
//		int n = 5;
//	
//          for (int i = 1; i <= n; i++) {
//        	for(int s = 1; s <= n-i; s++){
//        	         System.out.print(" ");
//      	                 }
//			
//			for (int j = 1; j <= i; j++) {
//			
//					  System.out.print(i+" ");
//					  
//			}
//			System.out.println();
//		}
//	
//	}
//}




//        1
//      2 1 2
//    3 2 1 2 3
//  4 3 2 1 2 3 4
//5 4 3 2 1 2 3 4 5

//
//public class Pattern {
//	public static void main(String[] args) {
//	 
//		int n = 5;
//	
//        for (int i = 1; i <= n; i++) {
//        	
//      	for(int s = 1; s <= n-i; s++){
//      	         System.out.print("  ");
//    	                 }
//			
//			for (int j = i; j >= 1; j--) {
//			
//					  System.out.print(j+" ");
//					  }
//			
//			for (int g = 2; g <= i; g++) {
//				
//				  System.out.print(g+" ");
//				  }
//			System.out.println();
//		}
//	
//	}
//}




    




