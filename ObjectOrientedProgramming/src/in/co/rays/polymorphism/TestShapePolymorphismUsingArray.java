package in.co.rays.polymorphism;

public class TestShapePolymorphismUsingArray {

	public static void main(String[] args) {
		Shape[] s = new Shape[3];

		s[0] = new Circle();
		s[1] = new Triangle();
		s[2] = new Rectangle();

		Circle c = (Circle) s[0];
		Triangle t = (Triangle) s[1];
		Rectangle r = (Rectangle) s[2];
		
		c.setRadius(2);
		t.setBase(2);
		t.setHeight(3);
		r.setLength(4);
		r.setBreadth(3);

		for (int i = 0; i < s.length; i++) {
			s[i].area();
		}
	}

}
