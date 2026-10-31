package in.co.rays.p01basics;

public class DivisionMethod {

	public static void main(String[] args) {
		if (args.length != 2) {
			System.out.println("Enter exactly two no");
			return;
		}

		try {
			int a = Integer.parseInt(args[0]);
			int b = Integer.parseInt(args[1]);
			double div = getDivision(a, b);
			System.out.println("Division is:" + div);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	public static double getDivision(int a, int b) {

		double div = (double) a / b;

		return div;
	}

}
