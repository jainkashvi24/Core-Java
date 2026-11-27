package in.co.rays.list;

import java.util.List;
import java.util.ArrayList;
public class TestList {
	
	public static void main(String[] args) {
		List<Object> list=new ArrayList<>();
		list.add("kashvi");
		list.add(24);
		list.add(24.5);
		
		System.out.println(list);
		System.out.println(list.get(1));
		System.out.println(list.size());
		System.out.println(list.remove(2));
		System.out.println(list);
		System.out.println(list.subList(0, 1));
	}

}
