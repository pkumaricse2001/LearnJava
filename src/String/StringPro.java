package String;

import java.util.Scanner;

public class StringPro {
	public static void main(String arg[]) {
//		// length();
//		//arrlength();
//		ReplaceChar();
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		String Em = deletingThePart(str);
		System.out.println(Em);

	}

	// length
	public static void length() {
		Scanner sc = new Scanner(System.in);

		System.out.println("enter name  : ");
		String name = sc.nextLine();

		System.out.println("college  : ");
		String college = sc.nextLine();

		System.out.println("enter sem :  ");
		String sem = sc.next();

		String combined = (name + college + sem);
		System.out.println("total length is " + combined.length()); // using length function hrte
		return;

	}

//	Take an array of Strings input from the user & find the cumulative (combined) length of all those strings
	public static void arrlength() {
		Scanner sc = new Scanner(System.in);
		int size = sc.nextInt(); // 3\n
		// sc.nextLine();
		String len[] = new String[size];
		int strLen = 0;

		for (int i = 0; i < size; i++) {

			len[i] = sc.next();

			strLen += len[i].length();

		}

		System.out.println(strLen);

	}

	// Input a string from the user. Create a new string called ‘result’ in which
	// you will replace the letter ‘e’ in the original string with letter ‘i’.
	public static void ReplaceChar() {
		Scanner sc = new Scanner(System.in);
		String name = sc.next();
		String result = "";

		for (int i = 0; i < name.length(); i++) {
			if (name.charAt(i) == 'u') {
				result = result + 'p';
			} else {
				result = result + name.charAt(i);
			}

		}
		System.out.println(result);

	}

//	Input an email from the user. 
//	You have to create a username from the email by
//	deleting the part that comes after ‘@’. Display that username to the user.
	public static String deletingThePart(String email) {
		String username = "";
		String no = "";

		for (int i = 0; i < email.length(); i++) {
			
			
			if (email.charAt(i) == '@') {
				break;
			} else {
				username += email.charAt(i);
			}

		}

		return username;
	}

}

/*
 * enter the 0th value : value of 0th is :
 * 
 * 
 * name = eclipse
 * 
 * "ecpipse".charAt(0) -> e "ecpipse".charAt(1) -> c "ecpipse".charAt(2) -> p i
 * = 0 ""+e = e
 * 
 * asn jam dgp "dfgh" + "w" = "dfghw" "sdfghj" + "efg" = "sdfghjefg"
 * 
 * String fName = "Puju" String lName = "Kumari"
 * 
 * String fullName = fName + lName; //PujuKumari String fullName; fullName =
 * fName; // fullName = "Puju" fullName = fullName + lName; //"Puju"+"Kumari" =
 * PujuKumari
 * 
 * String name = "puju"; name.charAt(0); -> p name.charAt(1); -> u
 * name.charAt(2); -> j name.charAt(3); -> u
 * 
 * String newName =""; newName = newName + name.charAt(0); //""+'P' = "P"
 * newName = newName + name.charAt(1); //"P"+'u' = "Pu" newName = newName +
 * name.charAt(2); //"Pu"+'j' = "Puj" newName = newName + name.charAt(3);
 * //"Puj"+'u' = "Puju"
 * 
 * name = "Puju" String newName =""; if(name.charAt(i) == 'u'){ newName =
 * newName + 'p'; } else { newName = newName + name.charAt(i); } i = 0: newName
 * = newName + name.charAt(i); //""+'P' -> "P" i = 1 ` newName = newName + 'p';
 * //"P"+'p' -> "Pp" i = 2 newName = newName + name.charAt(i); -> "Pp"+'j' ->
 * "Ppj" i = 3 newName = newName + 'p';// "Ppj"+'p' -> "Ppjp"
 * 
 * System.out.println(newName); -> Ppjp
 * 
 * 3\n size = 3 len[ , , ] strLen = 0 [ \n , , ] 0
 * 
 */
