package CodingNinga.advString;
import java.util.Scanner;

public class string {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = new String("coding");
		
	//	2. passing character array
		char ch[] = {'n','i','n','g','a'};
		String str2 = new String(ch);
		
	//  3. passing Byte Array
		byte b[]= {97,98,99,100,101};
		String str3 = new String(b);
		
		System.out.println(str);
		System.out.println(str2);
		System.out.println(str3);
		
	//   4. runtimeInput
		//String str1 =sc.nextLine();
		//System.out.println(str1);
		
	//	5.next(); taking only one word		
		//i am coder puja ==> INPUT
		String str4 =sc.next();
		String str5 =sc.next();
		String str6 =sc.nextLine();
		System.out.println(str4); //"i" goes here
		System.out.println(str5); //"am" goes here
		System.out.println(str6); //"coder puja" goes here
		
		
		
		
		
		 
		
		
	}

}
