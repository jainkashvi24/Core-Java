package in.co.rays.abstraction;

public class Dog implements Animal {

	@Override
	public void sound() {

		System.out.println("bark");
	}

	@Override
	public void food() {

		System.out.println("Milk");

	}

}
