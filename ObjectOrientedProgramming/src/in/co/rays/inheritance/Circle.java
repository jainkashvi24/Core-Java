package in.co.rays.inheritance;

public class Circle extends Shape{
	
	private int radius;
	public static final double PIE=3.14;
	
	public void setRadius(int radius) {
		this.radius=radius;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public void area(double PIE, int radius) {
		
		double area = PIE*(radius*radius);
		System.out.println("Area of circle is :" +area);
	}

}
