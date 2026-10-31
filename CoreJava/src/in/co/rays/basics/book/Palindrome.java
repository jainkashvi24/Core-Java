package in.co.rays.basics.book;

public class Palindrome {
	public static void main(String[] args) {
		int n = 131;
		int n2 = n;
		int rev = 0;
		while (n != 0) {
			int l = n % 10;
			rev = (rev * 10) + l;
			n = n / 10;
		}
		if (n2 == rev)
			System.out.println("Number is palindrome");
		else
			System.out.println("Number is not a palindrome");
	}

}
