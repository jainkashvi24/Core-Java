package in.co.rays.polymorphism;

public class Triangle extends Shape {
	
	private int base;
	private int height;
	
	public void setBase(int base) {
		this.base=base;
	}
	
	public void setHeight(int height) {
		this.height=height;
	}	
	
	public int getBase() {
		return base;
	}
	
	public int getHeight() {
		return height;
	}
	
	public void area() {
		double area=0.5*base*height;
		System.out.println("Area of Triangle is: "+area);
	}

}
