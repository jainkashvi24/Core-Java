package in.co.rays.basics.book;

import java.util.Scanner;

public class Armstrong {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		int num2 = num;
		int sum = 0;
		String numStr = Integer.toString(num);
		int count = numStr.length();
		while (num != 0) {
			int l = num % 10;
			sum = sum + (int) Math.pow(l, count);
			num = num / 10;
		}
		if (num2 == sum)
			System.out.println("armstrong");

		else
			System.out.println("not an armstrong");
		
		scan.close();
	}

}
