package in.co.rays.p01basics;

public class TestArithmeticOperator {
	public static void main(String[] args) {
		int a = 17;
		int b = 5;

		System.out.println("a : " + a);
		System.out.println("b : " + b);

		int val = a + b;// Addition
		System.out.println("Addition is:(a+b) = " + val);

		val = a - b;// Subtraction
		System.out.println("Subtraction is:(a-b) = " + val);

		val = a * b;// Multiplication
		System.out.println("Multiplication is: (a*b) = " + val);

		val = a / b;// Division
		System.out.println("Division is:(a/b) = " + val);

		val = a % b;// Modulo
		System.out.println("Modulo is:(a%b) = " + val);

		// Unary Operator

		val = ++a;// Increment by 1
		System.out.println("++a =" + val);

		val = --b;// Decrement by 1
		System.out.println("--b = " + val);

	}

}
