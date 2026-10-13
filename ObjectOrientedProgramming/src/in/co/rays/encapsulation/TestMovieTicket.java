package in.co.rays.encapsulation;

public class TestMovieTicket {
	
	public static void main(String[] args) {
		MovieTicket mt = new MovieTicket();
		
		mt.setTicketId(1);
		mt.setMovieName("3 idiots");
		mt.setTheaterName("PVR");
		mt.setSeatNumber("B1");
		mt.setTicketPrice(400);
		
		System.out.println(mt.getTicketId());
		System.out.println(mt.getMovieName());
		System.out.println(mt.getTheaterName());
		System.out.println(mt.getSeatNumber());
		System.out.println(mt.getTicketPrice());
	}

}
