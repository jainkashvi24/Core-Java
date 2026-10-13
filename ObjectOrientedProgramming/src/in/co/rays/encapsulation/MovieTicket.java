package in.co.rays.encapsulation;

public class MovieTicket {
	
	private int ticketId;
	private String movieName;
	private String theaterName;
	private String seatNumber;
	private double ticketPrice;
	
	public void setTicketId(int ticketId) {
		this.ticketId=ticketId;
	}
	
	public void setMovieName(String movieName) {
		this.movieName=movieName;
	}
	
	public void setTheaterName(String theaterName) {
		this.theaterName=theaterName;
	}
	
	public void setSeatNumber(String seatNumber) {
		this.seatNumber=seatNumber;
	}
	
	public void setTicketPrice(double ticketPrice) {
		this.ticketPrice=ticketPrice;
	}

	public int getTicketId() {
		return ticketId;
	}
	
	public String getMovieName() {
		return movieName;
	}
	
	public String getTheaterName() {
			return theaterName;
	}
	
	public String getSeatNumber() {
		return seatNumber;
	}
	
	public double getTicketPrice() {
		return ticketPrice;
	}
}
