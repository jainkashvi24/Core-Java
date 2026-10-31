package in.co.rays.basics.book;

//1,1,2,3,5,8,13
public class Fibonnaci {
	public static void main(String[] args) {

		int a = 0;
		int b = 1;
		for (int i = 0; i <= 5; i++) {
			int c = a + b;
			System.out.println(a);
			a = b;
			b = c;
		}

	}

}
