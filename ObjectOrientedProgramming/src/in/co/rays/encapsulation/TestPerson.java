package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	
	public static void main(String[] args) throws ParseException {
		Person ps = new Person();
		SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
		ps.setName("Kashvi");
		ps.setDob(sf.parse("2002-11-24"));
		ps.setAddress("Indore");
		System.out.println(ps.getName());
		System.out.println(sf.format(ps.getDob()));
		System.out.println(ps.getAddress());
		int age=ps.getAge(ps.getDob());
		  if(age>=Person.AGE)
			  System.out.println("Eligible to vote");
		  else 
			  System.out.println("Not Eligible to vote");
		  
		
		
		
	}

}
