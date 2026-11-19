package in.co.rays.Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestSalaryStream {
	
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		list.add(35000);
		list.add(45000);
		list.add(25000);
		list.add(55000);
		list.add(60000);
		list.add(75000);
		list.add(15000);
		list.add(5000);
		list.add(35000);
		list.add(85000);
		
		System.out.println("Ascending");
		list.stream().sorted().forEach(System.out::println);
		
		System.out.println("Descending");
		list.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);
		
		System.out.println("Remove Duplicate");
		list.stream().distinct().forEach(System.out::println);
		
		System.out.println("Maximum Salary");
		list.stream().distinct().sorted(Collections.reverseOrder()).limit(1).forEach(System.out::println);
		
		System.out.println("Minimum Salary");
		list.stream().distinct().sorted().limit(1).forEach(System.out::println);
		
		System.out.println("Second Highest Salary");
		list.stream().distinct().sorted(Collections.reverseOrder()).skip(1).limit(1).forEach(System.out::println);
		
	}

}
