package in.co.rays.overriding;

public class Circle extends Shape {

	private int radius;

	public Circle() {
		System.out.println("Circle class constructor");
	}

	public Circle(int radius) {
		//super();
		this.radius = radius;
		System.out.println("Circle class constructor with radius: " + radius);
	}

	@Override
	public int getArea() {
		int area = (int) (Math.PI * radius * radius);
		return area;
	}
}
