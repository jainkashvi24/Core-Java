package in.co.rays.overriding;

public class Shape {

	private int borderWidth;
	private String color;

	public Shape() {
		System.out.println("This is default constructor");
	}

	public Shape(int borderWidth) {
		//this();
		this.borderWidth = borderWidth;
		System.out.println("This is parameterized constructor with borderWidth: " + borderWidth);
	}

	public Shape(int borderWidth, String color) {
		this(borderWidth);
		this.color = color;
		System.out.println("This is parameterized constructor with borderWidth: " + borderWidth + " and color: " + color);
	}
	
	public void size() {
		System.out.println(borderWidth);
		System.out.println(color);
	}

	public int getArea() {
		return 0;
	}

}
