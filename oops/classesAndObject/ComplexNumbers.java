package classesAndObject;

public class ComplexNumbers {
	int real;
	int imaginary;
	
	public ComplexNumbers(int real, int imaginary) {
	 this.real= real;
	 this.imaginary = imaginary;
	}

	public void plus(ComplexNumbers c2) {
		this.real = this.real+ c2.real;
		this.imaginary = this.imaginary + c2.imaginary;
	}
	
   public void multiply(ComplexNumbers c2) {
	   int oldreal= this.real ;
	   int oldimaginary = this.imaginary;

		this.real = (oldreal*  c2.real) - (oldimaginary * c2.imaginary);
		this.imaginary = (oldreal * c2.imaginary) + (oldimaginary *  c2.real);
	
	}
   public void print() {
		System.out.println(real +","+imaginary);
	}  
}
