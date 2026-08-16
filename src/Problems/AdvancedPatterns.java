package Problems;


//*        *
//**      **
//***    ***
//****  ****
//**********
//**********
//****  ****
//***    ***
//**      **
//*        *

//public class AdvancedPatterns {
//	public static void main(String[] args) {
//	
//	int n = 4;


       ////upper part

//	for (int i = 1; i <= n; i++) {
//		
//		for (int j = 1; j <= i; j++) {
//			 
//			System.out.print("*");
//		}
            ////spaces
//		for (int k = 1; k <= 2*(n-i); k++) {
//			 
//			System.out.print(" ");
//		}
//		
//		for (int j = 1; j <= i; j++) {
//			 
//			System.out.print("*");
//		}
//		
//		System.out.println();
//	}
//
//	            ////lower part

//   for (int i = n; i >= 1; i--) {
//	   
//	   for (int j = i; j >= 1; j--) {
//			 
//			System.out.print("*");
//		}
//	   
//	   for (int k = 2*(n-i); k >=1; k--) {
//			 
//			System.out.print(" ");
//		}
//	   
//	   for (int j = i; j >= 1; j--) {
//			 
//			System.out.print("*");
//		}
//		
//		
//		System.out.println();
//	}
//
//  }
//}



//    *****
//   *****
//  *****
// *****
//*****
//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 5;
//          
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= (n-i); j++) {
//				System.out.print(" ");
//			}
//			
//			for (int j = 1; j <= n; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//
//	}
//}


//    1
//   2 2
//  3 3 3
// 4 4 4 4
//5 5 5 5 5       

//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 5;
//          
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print(" ");
//		  } 
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(i+" ");
//			}
//			System.out.println();
//		}
//
//	}
//}
//
//
//        1
//      2 1 2
//    3 2 1 2 3
//  4 3 2 1 2 3 4
//5 4 3 2 1 2 3 4 5

//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 5;
//          
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print("  ");
//		  }
//			
//			for (int j = i; j > 1; j--) {
//				System.out.print(j+" ");
//			}
//			
//			for (int j = 1; j <= i; j++) {
//				System.out.print(j+" ");
//			}
//			System.out.println();
//		}
//
//	}
//}


//    *
//   ***
//  *****
// *******
//*********
// *******
//  *****
//   ***
//    *
//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 5;
//          
//		for (int i = 1; i <= n; i++) {
//			
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print(" ");
//		  }
//			
//			for (int j = 1; j <= 2*i-1; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
//		
//		
//          for (int i = n-1; i >= 1; i--) {
//			
//			for (int j = 1; j <= n-i; j++) {
//				System.out.print(" ");
//		  }
//			
//			for (int j = 1; j <= 2*i-1; j++) {
//				System.out.print("*");
//			}
//			
//			
//			System.out.println();
//		}
//		
//
//	}
//}



// print this Print a hollow Butterfly.
//*        *
//**      **
//* *    * *
//*  *  *  *
//*   **   *
//*   **   *
//*  *  *  *
//* *    * *
//**      **
//*        *
public class AdvancedPatterns {
	public static void main(String[] args) {

		  int n = 5;
                    //left part
		for (int i = 1; i <=n ; i++) {
					        
			for (int j = 1; j <= i; j++) {
				if(j==1 || j==i) 
					System.out.print("*");
				else
					System.out.print(" ");
			}	  
			           //space		
			for (int s = 1; s <= 2*(n-i); s++) {
			System.out.print(" ");
			}
		
			           //Right
			for (int j = 1; j <= i; j++) {
				
				if(j==1 || j==i) 
					System.out.print("*");
				else
					System.out.print(" ");
					
		  }
			
			System.out.println();
		}
		
		       //lower part
		
		for (int i = n; i >=1 ; i--) {
		
		for (int j = 1; j <= i; j++) {
			if(j==1 || j==i) 
				System.out.print("*");
			else
				System.out.print(" ");
		}	
	  
		           //space
			
		for (int s = 2*(n-i); s >=1; s--) {
		System.out.print(" ");
		}

              //right part

		for (int j = 1; j <= i; j++) {
			if(j==1 || j==i) 
				System.out.print("*");
			else
				System.out.print(" ");
				
	     }
		
		System.out.println();
	    }

	}
}




//    *****
//   *   *
//  *   *
// *   *
//*****
//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 5;
//          int m=5;          
//		for (int i = 1; i <=n ; i++) {
//			
//			    for (int s = 1; s <= n-i; s++) {
//                     System.out.print(" ");
//                  }    
//			for (int j = 1; j <= m; j++) {
//				if(j==1 || i==1 || i==n || j==m) 
//					System.out.print("*");
//				else
//					System.out.print(" ");
//			}	
//		  
//			
//			System.out.println();
//		}
//		
//	}
//}


//    1
//   1 2
//  1 2 3
// 1 2 3 4
//1 2 3 4 5

//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 4;
//                   
//		for (int i = 1; i <=n ; i++) {
//			
//			    for (int s = 1; s <= n-i; s++) {
//                     System.out.print(" ");
//                  }    
//			for (int j = 1; j <= i; j++) {
//
//					System.out.print(j+" ");
//		
//		  
//			}
//			System.out.println();
//		}
//		
//}
//}


// 1 1 1 1
//  2 2 2
//   3 3
//    4

//public class AdvancedPatterns {
//	public static void main(String[] args) {
//
//
//		  int n = 4;
//                   
//		for (int i = 1; i <=n ; i++) {
//			
//			    for (int s = 1; s <= i; s++) {
//                     System.out.print(" ");
//                  }    
//			for (int j = n; j >= i; j--) {
//
//					System.out.print(i+" ");
//		
//		  
//			}
//			System.out.println();
//		}
//		
//}
//}


//    1
//   1 1
//  1 2 1
// 1 3 3 1
//1 4 6 4 1











