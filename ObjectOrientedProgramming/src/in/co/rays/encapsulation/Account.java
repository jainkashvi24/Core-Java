package in.co.rays.encapsulation;

public class Account {

	private String number;
	private String accountType;
	private double balance;

	public void setNumber(String number) {
		this.number = number;
	}

	public String getNumber() {
		return number;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getBalance() {
		return balance;
	}

	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("After Deposit:" + balance);
	}

	public void withdraw(double amount) {
		if (amount > balance) {
			System.out.println("Balance is insufficient");
		} else if (balance <= 1000) {
			System.out.println("Minimum is balance should be 1000 ");
		} else {
			balance = balance - amount;
			System.out.println("After Withdraw:" + balance);
		}

	}

	public void fundTransfer(double amount) {
		if (amount > balance) {
			System.out.println("Balance is insufficient");
		} else if (balance <= 1000) {
			System.out.println("Minimum is balance should be 1000 ");
		} else {
			balance = balance - amount;

			System.out.println("After Withdraw:" + balance);

		}

	}
}
