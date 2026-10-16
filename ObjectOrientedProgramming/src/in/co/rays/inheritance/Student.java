package in.co.rays.inheritance;

public class Student extends Person {

	private String rollNo;
	private int marks;

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public String getRollNo() {
		return rollNo;
	}

	public int getMarks() {
		return marks;
	}
}
