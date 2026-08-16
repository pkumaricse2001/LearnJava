package inheritance_temp;

public class Vehicle {

	private String color;
	int speed;
	
	public String getcolor() {
		return color;
	}
	public void setcolor(String color) {
		 this.color = color;
		  
	}
	
	public void print() {
		System.out.print("color : " + color +"speed  :"+ speed);
	}
}
