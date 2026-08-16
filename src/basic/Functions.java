package basic;
import java.util.*;

public class Functions {
	public static void main(String arg [] ) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b=sc.nextInt();
		
                Multiply(a,b); 
        
                 factorial(a);
        
                  product(a,b);
        
                   prime(b);
        
                   table(a);
		
		
	}
	
	public static void prime(int b) {
		int flag=1;
		
		if (b <= 1) {
		    System.out.println("invalid");
		    return;
		}
	
	
			
		for(int i=2;i<b;i++) {

			 if(b%i==0) {
			  flag=0; 
			break;}
		}
		if(flag==1)
		  System.out.println("yes prime no");
		else
			System.out.println("not prime no");
		//return;
		
 }
	
	public static void product(int a, int b) {
		int pro = a*b;
		System.out.println("product:"+ pro);
		return;
	}
	
	
	public static void Multiply(int a,int b) {
		int mul= a*b;
		System.out.println("multiply:"+ mul);
		return;
	}
	
	public static void factorial(int a) {
		if(a < 0) {
	           System.out.println("Invalid Number");
	           return ;
	       }

		int fac=1;
		  for(int i=a;i>=1; i--) {
			  fac=fac*i;
		  }
		  System.out.println("factorial:"+ fac);
		  return;
	}


public static void table(int a) 
{
	int tab=1;
	for(int i=1;i<=10;i++) {
		tab=a*i;
	System.out.println("table:"+tab);
    
        }
}
}
