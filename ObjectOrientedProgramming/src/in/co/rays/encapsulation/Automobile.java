package in.co.rays.encapsulation;

public class Automobile {
	
	private String color;
	private int speed;
	private String make;
	private int gear;
	
	public static final int GEARS=6;
	
	public void setColor(String color) {
		this.color=color;
	}
	
	public void setSpeed(int speed) {
		this.speed=speed;
	}
	
	public void setMake(String make) {
		this.make=make;
	}
	
	public void setGear(int gear) {
		this.gear=gear;
	}
	
	public String getColor() {
		return color;
	}
	
	public int getSpeed() {
		return speed;
	}
	
	public String getMake() {
		return make;
	}
	
	public int getGear() {
		return gear;
	}
	
	public void brake(int speed) {
		if(speed>=80) {
			speed=0;
		System.out.println("Brake applied");	
		}
		else if(speed==0) {
			System.out.println("Speed is on 0");
		}
	}
		
		public void changeGear(int gear) {
			if(gear>GEARS) {
				System.out.println("Already on last gear");
			}else
			   {
				gear=gear+1;
				System.out.println("Now your gear is change");
			   }		
	}
		
		public void accelerator(int speed) {
			if(speed>=100)
				System.out.println("Last stage on accelerator");
			else {
				speed=speed+30;
				System.out.println("Speed Accelerate");
			}
		}

}
