package exception_handling;

public class Test_BankAccount {
	public static void main(String[] args) {
		BankAccount bankAccount = new BankAccount(10);
		try {
			bankAccount.withdraw(11);
		}catch(InsufficientFundException e) {
			System.out.println(e);
		}
	}

}
