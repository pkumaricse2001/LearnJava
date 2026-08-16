package exception_handling;

public class InsufficientFundException extends Exception{
	
	private double amount;
	
	public InsufficientFundException(double amount) {
		super("whst do you want? you don't have money");
			this.amount = amount;
	}
	public double getAmount() {
		return amount;
	}

}
