package Basic_Problems;

class EmployeeDetails {
	private String name;
	private int salary;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return this.name;
	}
	
	public void setsalary(int salary) {
		 this.salary = salary;
	}
	
	public int getsalary() {
		return this.salary;
	}
 }

class Cellphone{
	public void ringing() {
		System.out.println("Ringing...");
	}
	public void vibarting() {
		System.out.println("vibarting");
	}
}

class square {
	int side;
	public int area() {
		int a = side*side;
		return a;
	}
	public int perimeter() {
		return 2*(side+side);
	}
}

class rectangle{
	int len ;
	int bre;
	
	public int area() {
		return len*bre;
	}
	
	public int perimeter() {
		return 2*(len*bre);
	}
}


public class Employee {
	  public static void main(String [] args) {	
		  
		  //problem 1
		  EmployeeDetails e = new EmployeeDetails();
		  e.setName("puja");
		  e.setsalary(90000);	
		  System.out.println("name  :"+e.getName() + "  \n salary"+e.getsalary());
		  
		  //problem 2
		  Cellphone c = new Cellphone();
		  c.ringing();
		  c.vibarting();
		  
		  //problem 3
		  square s = new square();
		  s.side =32;
		  System.out.println("ares  :"+s.area()+" perimeter :"+s. perimeter());
		  
		  
		  //problem 4
		  rectangle r = new rectangle();
		  r.len = 4;
		  r.bre = 3;
		  System.out.println("area  :"+r.area()+"perimeter"+r.perimeter());
		  
	  }

}


