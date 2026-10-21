package in.co.rays.overriding;

public class HDFC extends Bank {

	@Override
	public String getBank() {
		return "HDFC";
	}

	@Override
	public int getInt() {
		return 9;
	}
}
