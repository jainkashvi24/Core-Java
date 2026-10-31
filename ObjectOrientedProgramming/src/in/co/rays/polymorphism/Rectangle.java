package in.co.rays.polymorphism;

public class Rectangle extends Shape{
	
	private int length;
	private int breadth;
	
	public void setLength(int length) {
		this.length=length;
	}
	
	public void setBreadth(int breadth) {
		this.breadth=breadth;
	}
	
	public int getLength() {
		return length;
	}
	
	public int getBreadth() {
		return breadth;
	}
	
	public void area() {
		int area=length*breadth;
		System.out.println("Area of Rectangle is: "+area);
	}

}
