package in.co.rays.inheritance;

public class TestShape {

	public static void main(String[] args) {
		Circle c = new Circle();
		c.setColor("red");
		c.setBorderWidth(10);
		c.setRadius(5);

		System.out.println(c.getColor());
		System.out.println(c.getBorderWidth());
		System.out.println(c.getRadius());
		c.area(Circle.PIE, c.getRadius());

		Rectangle r = new Rectangle();
		r.setColor("Yellow");
		r.setBorderWidth(5);
		r.setLength(2);
		r.setWidth(3);

		System.out.println(r.getColor());
		System.out.println(r.getBorderWidth());
		System.out.println(r.getLength());
		System.out.println(r.getWidth());

		r.area(r.getLength(), r.getWidth());

		Triangle t = new Triangle();
		
		t.setColor("Blue");
		t.setBorderWidth(5);
		t.setBase(3);
		t.setHeight(2);
		
		System.out.println(t.getColor());
		System.out.println(t.getBase());
		System.out.println(t.getBorderWidth());
		System.out.println(t.getHeight());
		
		t.area(t.getBase(), t.getHeight());

	}

}
