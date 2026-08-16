package classesAndObject;

public class Fraction {
	private int numerator;
	private int denominator;
	
	 Fraction(int num, int deno ) {
		numerator = num;
		denominator= deno;
		simplify();
	}
	 
	private void simplify() {
		int greComDiv=1;
		int min = (numerator < denominator ? numerator:denominator);
		for(int i = 2;i <= min;i++) {
			if(numerator % i ==0 && denominator % i ==0)
				greComDiv= i;
		}
		numerator = numerator / greComDiv;
		denominator = denominator / greComDiv;
	}
	
	public void print() {
		System.out.println(numerator+"/"+denominator);
	}
	
	public void increment() {//increment by one
		numerator = numerator + denominator;
		simplify() ;
			
	}
	
	//setters nad getters
	public void setnumerator(int numerator) {

		this.numerator = numerator;
		simplify();
		
	}
    public int getnumerator() {
		
		return numerator;
		
		
	}
    public void setdenominator(int denominator) {
    	if(denominator<=0) {
    		return ;
    	}
    	this.denominator = denominator;
    	simplify();
		
	}
     public int getdenominator() {
    	
    	 return denominator;
    	 
    	 	
	}
     public void add(Fraction f2) {
	   this.numerator = this.numerator*f2.denominator+this.denominator* f2.numerator;
	   this.denominator = this.denominator * f2.denominator;
	   simplify();
		
		
	}
}



