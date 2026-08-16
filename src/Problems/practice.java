package Problems;

import java.util.*;

public class practice {

	public static void main(String args[]) {
       String str ="i ama mot on moon"  ;
	String finalstr=" ";
	String strr[]= str.split(" ");
	for(int i=0;i<strr.length;i++ ){
		String word = strr[i];
		String getRevWord=revword(word);
	    finalstr = finalstr +getRevWord;

	}
}


	public static String revword(String word){
		String ss = " ";
		for(int i =0;i<word.length();i++){
		    ss = word.charAt(i)+ss;
		}
		return ss;
	}

	
	

}
