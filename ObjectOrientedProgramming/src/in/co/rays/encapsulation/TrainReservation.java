package in.co.rays.encapsulation;

public class TrainReservation {
	
	private int reservationId;
	private String passengerName;
	private int trainNumber;
	private String seatNumber;
	private double ticketPrice;
	
	public void setReservationId(int reservationId) {
		this.reservationId=reservationId;
	}
	
	public void setPassengerName(String passangerName) {
		this.passengerName=passangerName;
	}	
	
	public void setTrainNumber(int trainNumber) {
		this.trainNumber=trainNumber;
	}
	
	public void setSeatNumber(String seatNumber) {
		this.seatNumber=seatNumber;
	}	
	
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice=ticketPrice;
	}	
	
	public int getReservationId() {
		return reservationId;
	}	
	
	public String getPassangerName() {
		return passengerName;
	}	
	
	public int getTrainNumber() {
		return trainNumber;
	}	
	
	public String getSeatNumber() {
		return seatNumber;
	}	
	
	public double getTicketPrice() {
		return ticketPrice;
	}

}
