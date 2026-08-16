package dsaRecursion;

import java.util.ArrayList;

public class Recursion {
	public static void printsubset(int []input) {
		
		ArrayList <Integer>arr = new ArrayList<>();
		printsubsetHelper(input,0,arr);
	}
	

	public static void printsubsetHelper(int []input,int i, ArrayList<Integer>arr) {
		if(i == input.length){
			for(int k = 1; k<i; k++) {
				if( input[k] == input[k-1]) {
					continue;
					}
				System.out.println(k);
			}
			return; 
		}
		
		arr.add(input[i]);
		printsubsetHelper(input,i+1,arr);
		printsubsetHelper(input,i+1,arr);
	
		
		
		
		
	}
	
	public static void printCodeHelper(String input,String str,ArrayList<String>arr) {
		
		if(input.length() == 0) {
			for(String s : arr) {
				System.out.println(s);
			}
		}
		
		int dig = input.charAt(0) - '0';
		
		if(dig >= 1 && dig <= 9) {
			char fst = (char)('a'+ dig -1);
			str += fst;
			printCodeHelper(input.substring(1), str,arr);			
			arr.add(str);
		}	
		
      int num = Integer.parseInt(input.substring(0,2));
		
		if(dig >= 1 && dig <= 9) {
			char fst = (char)('a'+ dig -1);
			str += fst;
			printCodeHelper(input.substring(1), str,arr);			
			arr.add(str);
		}	
	}
	
	public static  String[] getCode(String input){ //1123
		// Write your code here
		
		if(input.length() == 0) {
			String[]str = {" "};
		}
		
		java.util.ArrayList<String> result = new java.util.ArrayList<>();
		int fst = input.charAt(0) - '0';
	
		
		if(fst<=1 && fst>=9) {
		   char ch = (char)('a'+ fst -1);
		   String[] s1 = getCode(input.substring(1));
		
		    for(String s: s1) {
			   result.add(ch+s);
		}
	}
		
		if(input.length() >=2) {
			int sec = Integer.parseInt(input.substring(0,2));
			
			if(sec>=10 && sec<=26) {
				char ch2 = (char)('a'+sec-1);
				String[] str2 = getCode(input.substring(2));
				
				for(String s2 : str2) {
					result.add(ch2+s2);
				}
			}
		}
		
	 
    return result.toArray(new String[result.size()]);		
	}

	// Return the subsequences saved in a string array

	public static void printKeypadHelper(int input, String str) {
		// Write your code here

		if (input == 0) {
			System.out.println(str);
			return;
		}

		int smalloutput = input / 10;
		int remain = input % 10;

		String getString = options(remain);

		// better

		for (int i = 0; i < getString.length(); i++) {
			printKeypadHelper(smalloutput,getString.charAt(i)+str);

		}

		// good
//		if (getString.length() == 3) {
//
//			printKeypadHelper(smalloutput, getString.charAt(0) + str);
//			printKeypadHelper(smalloutput, getString.charAt(1) + str);
//			printKeypadHelper(smalloutput, getString.charAt(2) + str);
//		}
//
//		if (getString.length() == 4) {
//
//			printKeypadHelper(smalloutput, getString.charAt(0) + str);
//			printKeypadHelper(smalloutput, getString.charAt(1) + str);
//			printKeypadHelper(smalloutput, getString.charAt(2) + str);
//			printKeypadHelper(smalloutput, getString.charAt(3) + str);
//		}
	}

	public static String options(int n) {

		switch (n) {
		case 2:
			return "abc";
		case 3:
			return "def";
		case 4:
			return "ghi";
		case 5:
			return "jkl";
		case 6:
			return "mno";
		case 7:
			return "pqrs";
		case 8:
			return "tuv";
		case 9:
			return "wxyz";
		}
		return " ";
	}

	public static void printKeypad(int input) {
		// Write your code here

		printKeypadHelper(input, "");

	}

	public static String[] keypad(int n) {
		// Write your code here

		if (n == 0) {
			String[] output = new String[1];
			output[0] = "";
			return output;
		}
		int smalloutput = n / 10; // last didgit will remove=>23
		int remeinDigit = n % 10; // 4 gave last digit

		String[] output = keypad(smalloutput);

		String option = getAlphabets(remeinDigit);

		String[] newoutput = new String[option.length() * output.length];

		int k = 0;

		for (int i = 0; i < output.length; i++) {
			for (int j = 0; j < option.length(); j++) {
				newoutput[k] = output[i] + option.charAt(j);
				k++;
			}
		}

		return newoutput;

	}

	public static String getAlphabets(int n) {

		String[] str = { " ", ".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };

		return str[n];
	}

	public static String[] subsequence(String input) {
		// Write your code here

		if (input.isEmpty()) {
			String[] str = new String[1];
			str[0] = "";
			return str;
		}
		String[] smallOutput = subsequence(input.substring(1));
		String[] output = new String[2 * smallOutput.length];

		for (int i = 0; i < smallOutput.length; i++) {

			output[i] = smallOutput[i];
		}

		for (int i = 0; i < smallOutput.length; i++) {

			output[i + smallOutput.length] = input.charAt(0) + smallOutput[i];
		}
		return output;

	}
}
