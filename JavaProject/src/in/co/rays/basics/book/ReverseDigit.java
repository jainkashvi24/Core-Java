package in.co.rays.basics.book;

public class ReverseDigit {

	public static void main(String[] args) {
		int n = 151;
		while (n != 0) {
			int r = n % 10;
			System.out.print(r);
			n = n / 10;
		}
	}

}
