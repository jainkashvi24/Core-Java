package in.co.rays.inheritance;

import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestPerson {

	public static void main(String[] args) throws ParseException {
		Businessman b = new Businessman();

		SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
		b.setName("Kashvi");
		b.setAddress("Indore");
		b.setDateOfBirth(sf.parse("2002-11-24"));
		b.setIncome(1000000);

		System.out.println(b.getIncome());
		System.out.println(b.getName());
		System.out.println(b.getAddress());
		System.out.println(b.getDateOfBirth());

		Doctor d = new Doctor();
		d.setName("Anjali");
		d.setAddress("Indore");
		d.setDateOfBirth(sf.parse("2000-11-29"));
		d.setRegistrationNo("12345");
		
		System.out.println(d.getName());
		System.out.println(d.getAddress());
		System.out.println(d.getRegistrationNo());
		System.out.println(d.getDateOfBirth());
		
		Student st = new Student();
		st.setName("Ayushi");
		st.setAddress("Indore");
		st.setDateOfBirth(sf.parse("2002-06-02"));
		st.setMarks(100);
		st.setRollNo("2411202");
		
		System.out.println(st.getName());
		System.out.println(st.getAddress());
		System.out.println(st.getMarks());
		System.out.println(st.getRollNo());
		System.out.println(st.getDateOfBirth());
	}

}
