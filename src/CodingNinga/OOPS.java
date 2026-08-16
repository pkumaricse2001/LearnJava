package CodingNinga;

class Person{
	String name;
	int age;
	
	static int noOfEyes;
	static int noOfNose;
	static String getEyeAndNose() {
		return Person.noOfEyes + " " + Person.noOfNose;
	}
}

public class OOPS {
	public static void main(String[] args) {
		Person.noOfEyes = 2;
		Person.noOfNose = 1;
		
		System.out.println(Person.noOfEyes);
		System.out.println(Person.noOfNose);
		System.out.println(Person.getEyeAndNose());
		
		
		Person per1 = new Person();
		per1.name = "Puja";
		per1.age = 16;
		
		Person per2 = new Person();
		per1.name = "Monu";
		per1.age = 50;
		
		
		System.out.println(per1.name);
		System.out.println(per1.age);
		
		System.out.println(per2.name);
		System.out.println(per2.age);
		
	}
}
