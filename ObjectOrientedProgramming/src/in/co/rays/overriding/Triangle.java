package in.co.rays.overriding;

public class Triangle extends Shape {

	private int base;
	private int height;

	public Triangle() {
		System.out.println("This is triangle constructor");
	}

	public Triangle(int base) {
		this.base = base;
		System.out.println("base" + base);
	}

	public Triangle(int base, int height) {
		this(base);
		this.height = height;
		System.out.println("height" + height);
	}

	@Override
	public int getArea() {
		int area = (int) ((base * height) * 0.5);
		return area;
	}
}
