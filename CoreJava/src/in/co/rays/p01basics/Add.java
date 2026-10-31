package in.co.rays.p01basics;

public class Add {
	public static void main(String[] args) {

		if (args.length != 2) {
			System.out.println("Please provide exactly two integers arguments");
			return;
		}

		try {

			int a = Integer.parseInt(args[0]);
			int b = Integer.parseInt(args[1]);

			int sum = a + b;

			System.out.println("Sum is" + sum);

		} catch (NumberFormatException e) {
			System.out.println("Invalid input. Please enter valid integers.");
		}
	}
}
