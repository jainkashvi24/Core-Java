package in.co.rays.p01basics;

public class Hello {
	public static void main(String[] args) {
		if (args.length != 1) {
			System.out.println("Enter one name");
			return;
		}
		System.out.println("Hello" + args[0]);
		String name = args[0];
		System.out.println("Hello" + name);

		int i = 0;
		while (i < 5) {
			System.out.println(i + "Hello" + name);
			i++;
		}
	}
}
