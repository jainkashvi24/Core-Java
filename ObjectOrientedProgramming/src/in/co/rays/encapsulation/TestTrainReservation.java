package in.co.rays.encapsulation;

public class TestTrainReservation {
	
	public static void main(String[] args) {
		
		TrainReservation tr = new TrainReservation();
		tr.setReservationId(1);
		tr.setPassengerName("Kashvi Jain");
		tr.setTrainNumber(12345);
		tr.setSeatNumber("30");
		tr.setTicketPrice(700);
		
		System.out.println(tr.getReservationId());
		System.out.println(tr.getPassangerName());
		System.out.println(tr.getTrainNumber());
		System.out.println(tr.getSeatNumber());
		System.out.println(tr.getTicketPrice());
	}

}
