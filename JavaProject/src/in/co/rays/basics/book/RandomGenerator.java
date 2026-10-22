package in.co.rays.basics.book;

import java.util.Random;

public class RandomGenerator {

	public static void main(String[] args) {

		Random r = new Random();
		for (int i = 0; i < 5; i++) {
			int n = r.nextInt(100) + 1;
			System.out.println("The no is:" + n);
		}

	}

}
