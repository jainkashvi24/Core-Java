package in.co.rays.encapsulation;

public class VehicleRental {
	
	private int rentalId;
	private String vehicleName;
	private String vehicleNumber;
	private double rentPerDay;
	private int rentalDays;
	
	public void setRentalId(int rentalId) {
		this.rentalId=rentalId;
	}
	
	public void setVehicleName(String vehicleName) {
		this.vehicleName=vehicleName;
	}
	
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber=vehicleNumber;
	}
	
	public void setRentPerDay(double rentPerDay) {
		this.rentPerDay=rentPerDay;
	}
	
	public void setRentalDays(int rentalDays) {
		this.rentalDays=rentalDays;
	}
	
	public int getRentalId() {
		return rentalId;
	}
	
	public String getVehicleName() {
		return vehicleName;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}
	
	public double getRentPerDay() {
		return rentPerDay;
	}
	
	public int getRentalDays() {
		return rentalDays;
	}
}
