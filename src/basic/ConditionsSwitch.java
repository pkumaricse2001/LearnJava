package basic;
import java.util.*;

public class ConditionsSwitch {
	public static void main(String[] arg) {
		
		Scanner sc = new Scanner(System.in);
		int university = sc.nextInt();
		
		switch(university)
		{
		case 1:  System.out.println("KNU");
		break;
		case 2:  System.out.println("Oxford");
		break;
		case 3:  System.out.println("JNU");
		break;
		}
		
	}

}
