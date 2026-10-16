package in.co.rays.encapsulation;

public class TestAutomobile {
	
	public static void main(String[] args) {
		Automobile am = new Automobile();
		am.setColor("Red");
		am.setSpeed(0);
		am.setMake("BMW");
		am.setGear(6);
		
		System.out.println(am.getColor());
		System.out.println(am.getSpeed());
		System.out.println(am.getMake());
		
		am.brake(am.getSpeed());
		am.changeGear(am.getGear());
		am.accelerator(am.getSpeed());
	}

}
