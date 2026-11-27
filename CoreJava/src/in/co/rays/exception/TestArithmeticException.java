package in.co.rays.exception;

public class TestArithmeticException {

	public static void main(String[] args) {
		try {
			int a = 20;
			int b = 0;
			int c = a / b;
			System.out.println("ans:" + c);
		} catch (ArithmeticException e) {
			System.out.println(e);
		}
	}

}
