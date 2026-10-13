package in.co.rays.encapsulation;

public class TestVehicleRental {

	public static void main(String[] args) {
		VehicleRental vr = new VehicleRental();
		
		vr.setRentalId(1);
		vr.setVehicleName("Activa");
		vr.setVehicleNumber("MP09 SZ9033");
		vr.setRentPerDay(700);
		vr.setRentalDays(2);
		
		System.out.println(vr.getRentalId());
		System.out.println(vr.getVehicleName());
		System.out.println(vr.getVehicleNumber());
		System.out.println(vr.getRentPerDay());
		System.out.println(vr.getRentalDays());
	}

}
