package in.co.rays.overriding;

public class Rectangle extends Shape {

	private int length;
	private int width;

	public Rectangle(int length, int width) {
		this.width = width;
		this.length = length;
	}

	public int getArea() {
		int area = length * width;

		return area;
	}

}
