package in.co.rays.encapsulation;

public class TestAutomobile {
	
	public static void main(String[] args) {
		Automobile am = new Automobile();
		am.setColor("Red");
		am.setSpeed(100);
		am.setMake("BMW");
		
		System.out.println(am.getColor());
		System.out.println(am.getSpeed());
		System.out.println(am.getMake());
	}

}
