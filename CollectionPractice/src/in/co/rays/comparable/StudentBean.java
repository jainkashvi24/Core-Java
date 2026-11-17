package in.co.rays.comparable;

public class StudentBean implements Comparable<StudentBean> {

	private int id;
	private String name;
	private int phy;
	private int chem;
	private int maths;

	public StudentBean(int id, String name, int phy, int chem, int maths) {
		this.id = id;
		this.name = name;
		this.phy = phy;
		this.chem = chem;
		this.maths = maths;
	}

	@Override
	public int compareTo(StudentBean o) {
		return this.id - o.id;
	}
	
	@Override
	public String toString() {
		return (id+" "+name+" "+phy+" "+chem+" "+maths);
		
	}

}
