package generics;

public class Student implements PrintInterfaces {
  
	int rollnum;
	
	public Student(int rollnum) {
	
		this.rollnum=rollnum;
	}
	
	public void print() {
		System.out.println(rollnum);
	}
}
