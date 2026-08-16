package inhertence;

public abstract class Vehicle {

	private String color;
	int speed;
	
	public Vehicle () {
		color = "red";
		System.out.println("Vehicle's constructor");
		speed = 60;
	}
	
	public Vehicle(int maxSpeed) {
		color ="red";
		System.out.println("Vehicle's constuctor");
		this.speed = maxSpeed;
	}
	
	public String getcolor() {
		return color;
	}
	public void setcolor(String color) {
		 this.color = color;
		  
	}
	
	public void print() {
		System.out.print("color : " + color +"speed  :"+ speed);
	}
	
	public abstract  boolean isMotorized();
	
	}
	

