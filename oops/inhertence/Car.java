package inhertence;

public class Car extends Vehicle {
	int numdoors ;
	
	public boolean isMotorized() {
		return true;
}

	
	public void print() {
		System.out.print("color : " + getcolor() +"speed  :"+ speed +"numdoors "+numdoors);
	}

}
