package in.co.rays.enumeration;

import java.util.Enumeration;
import java.util.Vector;

public class TestEnumeration {
	public static void main(String[] args) {
		Vector<String> v = new Vector<>();
		v.add("apple");
		v.add("banana");
		v.add("mango");
		v.add("guvava");
		v.add("Dragon Fruit");
		v.add("Kiwi");
		v.add("langoon");
		v.add("litchi");
		
		Enumeration<String> fruits=v.elements();
		v.remove("Kiwi");
		v.add("orange");
		
		while(fruits.hasMoreElements())
			System.out.println(fruits.nextElement());
	}

}
