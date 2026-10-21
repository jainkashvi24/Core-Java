package in.co.rays.inheritance;

public class Shape {

	protected String color;
	protected int borderWidth;

	public Shape() {
		System.out.println("It is default constructor");
	}

	public void setColor(String color) {
		this.color = color;
	}

	public void setBorderWidth(int borderWidth) {
		this.borderWidth = borderWidth;
	}

	public String getColor() {
		return color;
	}

	public int getBorderWidth() {
		return borderWidth;
	}

}
