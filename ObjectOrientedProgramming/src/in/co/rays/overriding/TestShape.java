package in.co.rays.overriding;

public class TestShape {

	public static void main(String[] args) {

		//Shape s = new Circle(5);

		//Circle c = (Circle) s;
		//System.out.println(c.getArea());
		
		Circle c = new Circle(5);
		System.out.println("Area of circle is: " + c.getArea());

		//Shape s1 = new Triangle(3, 5);

		//Triangle t = (Triangle) s1;
		//System.out.println("Area of triangle is: " + t.getArea());

		//Shape s3 = new Rectangle(2, 3);
		//Rectangle r = (Rectangle) s3;
		//System.out.println(r.getArea());

	}

}
