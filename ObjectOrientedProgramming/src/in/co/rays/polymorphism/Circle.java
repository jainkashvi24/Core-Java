package in.co.rays.polymorphism;

public class Circle extends Shape {

	private int radius;
	public static final double PI=3.14;
	
	public void setRadius(int radius) {
		this.radius=radius;
	}
	
	public int getRadius() {
		return radius;
	}
	
	@Override
	public void area() {
		double area=PI*radius*radius;
		System.out.println("Area of Circle is: "+area);
	}
	
	
}
