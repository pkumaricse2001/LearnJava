package String;

import java.util.*;

public class StringsConcept {
	public static void main(String arg[]) {
		
//		concatenation();
//		length();
//		eachChar();
//		CompareStr();
//		SubString();

	}

//	Concatenation (Joining 2 strings)
	public static void concatenation() {
		String name = "Tony";
		String secname = "Stark";
		String fullname = name + " " + secname; // concatenation method
		System.out.println(fullname);
		System.out.println(name + secname); // general way
	}

//   Print length of a String (using length function)
	public static void length() {
		String name = "Tony";
		String secname = "Stark";
		String fullname = name + " " + secname;
		System.out.println(fullname.length());

	}

//	Access characters of a string
	public static void eachChar() {
		String name = "Tony";
		String secname = "Stark";
		String fullname = name + " " + secname;
		System.out.println("length:  " + fullname.length());

		for (int i = 0; i < fullname.length(); i++) {
			System.out.println(fullname.charAt(i)); // charAt fun
		}

	}

//	Compare 2 strings
//	1  s1 > s2 : +ve value
//	2 s1 == s2 :0
//	3  s3<s2: -ve value

	public static void CompareStr() {
		String name1 = "Tonyz";
		String name2 = "Tonyw";
	

		if (name1.compareTo(name2) == 0)
			System.out.println("both equal");

		else if (name1.compareTo(name2) <= 0)
			System.out.println("Tonyw : name2 is grater");

		else
			System.out.println("Tonyz : name1 is grater");
	}

	
	// Substring want to extract one string out of this whole.
	public static void SubString() {
		String name = "My Name is TonyStark";
		String nam = name.substring(3, 8);    //  Print everything from index 11
											  // to the end of the string.
		System.out.println(nam);

	}
	
}


