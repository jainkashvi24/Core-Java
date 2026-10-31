package in.co.rays.polymorphism;

public class Shape {
	
	private int borderWidth;
	private String color;
	
	public void setBorderWidth(int borderWidth) {
		this.borderWidth=borderWidth;
	}
	
	public void setColor(String color) {
		this.color=color;
	}
	
	public int getBorderWidth() {
		return borderWidth;
	}
	
	public String getColor() {
		return color;
	}
	
	public void area() {
		System.out.println("Area of Shape");
	};

}
