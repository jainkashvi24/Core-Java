package in.co.rays.comparator;

import java.util.Comparator;

public class ProductBean  {
	
	public int id;
	public String category;
	public String name;
	public ProductBean(int id, String category, String name) {
		
		this.id = id;
		this.category = category;
		this.name = name;
	}
	
	public String toString() {
		return (id+" "+category+" "+name);
	}
	
}
