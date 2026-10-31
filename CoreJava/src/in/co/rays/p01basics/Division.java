package in.co.rays.p01basics;

public class Division {

	public static void main(String[] args) {
		if (args.length != 2) {
			System.out.println("Enter exactly two no.");
			return;
		}

		try {
			int a = Integer.parseInt(args[0]);
			int b = Integer.parseInt(args[1]);

			double div = a / b;

			System.out.println("Division is:" + div);
		} catch (Exception e) {
			System.out.println("Enter a valid input "+ e.getMessage());
		}

	}

}
