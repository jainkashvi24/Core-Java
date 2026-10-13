package in.co.rays.encapsulation;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {
	
	public static void main(String[] args) throws ParseException {
		Person ps = new Person();
		SimpleDateFormat sf = new SimpleDateFormat("YYYY/MM/DD");
		ps.setName("Kashvi");
		ps.setDob(sf.parse("2002/11/24"));
		ps.setAddress("Indore");
		System.out.println(ps.getName());
		System.out.println(sf.format(ps.getDob()));
		System.out.println(ps.getAddress());
		  if(ps.getAge(20))
			  System.out.println("Eligible to vote");
		
		
		
	}

}
