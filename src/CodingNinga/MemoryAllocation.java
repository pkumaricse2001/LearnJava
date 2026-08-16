package CodingNinga;

public class MemoryAllocation {
	public static void sstr() {
		String s1 = "Java"; //addess @i01
		String s2 = "java";  // differ addess
		String s3 = "Java"; //same as s1=> @i01
		  
		//all will have difefr address
		String str1 = new String("Java"); 
		String str2 = new String("Java");
		String str3 = new String("java");
		
		System.out.println(s1 == s3); //holding reference value
		System.out.println(s1 == s2);
		
		System.out.println(str1 == str2);
		System.out.println(str1 == s1);
		System.out.println(str3 == s2);
		
	}

	public static void main(String [] args) {
		//can have same addess
		sstr();
	}

}
