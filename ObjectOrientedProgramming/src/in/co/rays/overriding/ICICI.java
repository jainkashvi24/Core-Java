package in.co.rays.overriding;

public class ICICI extends Bank {

	@Override
	public String getBank() {
		return "ICICI";
	}

	@Override
	public int getInt() {
		return 8;
	}

}
