package CodingNinga.advString;

public class string_methods {
	public static void main(String[] args) {
		String str = "coding is good";

		/* methods of string */
//		length();
		System.out.println(str.length());
		
//		charAt();
//		toLowerCase(), toUpperCase();
		System.out.println(str.toUpperCase());
		
//		trim(); the extra space
		System.out.println(str.trim());
		
//		substring();
		System.out.println(str.substring(5));
		
//		replace();
		System.out.println(str.replace('o', '@'));
		
//		indexOf();  finding index from fst to reach o
		int index = str.indexOf('o',5); //after 5th index stated searching
		int id = str.indexOf("is");
		System.out.println(id);
		System.out.println(index);
		
//		lastIndexOf();   finding from last index to rech g
		int lastIndex = str.lastIndexOf('g');
		System.out.println(lastIndex);
		
//		equals();
		String s1 ="Hello";
		String s2 ="hello";
		System.out.println(s1.equals(s2));
		
//		compareTo();returns the gap b/w these 2 ascii value	of fst letter	
		String s11 ="Hello";
		String s12 ="hello";
		System.out.println(s11.compareTo(s12));

	}

}
