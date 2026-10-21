package in.co.rays.overriding;

public class TestBank {

	public static void main(String[] args) {

		Bank b = new Bank();
		System.out.println(b.getBank());
		System.out.println(b.getInt());

		Bank b1 = new HDFC();
		HDFC h = (HDFC) b1;

		System.out.println(h.getBank());
		System.out.println(h.getInt());

		Bank b2 = new ICICI();
		ICICI i = (ICICI) b2;

		System.out.println(i.getBank());
		System.out.println(i.getInt());

		Bank b3 = new Axis();
		Axis a = (Axis) b3;
		System.out.println(a.getBank());
		System.out.println(a.getInt());
	}

}
