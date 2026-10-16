package in.co.rays.encapsulation;

public class TestAccount {

	public static void main(String[] args) {
		Account ac= new Account();
		ac.setNumber("9407390273");
		ac.setAccountType("Saving");
		ac.setBalance(500);
		
		System.out.println(ac.getNumber());
		System.out.println(ac.getAccountType());
		System.out.println(ac.getBalance());
		ac.deposit(500);
		ac.withdraw(500);
	}
}
