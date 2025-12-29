package MovieBooking;

public class MiddleLayer {
	private String name;
	private TicketCounter ticketCounter;
	
	
	
	public MiddleLayer(String name,TicketCounter ticketCounter) {
		super();
		this.name = name;

		this.ticketCounter = ticketCounter;
	}



	public void bookTicket(int tickets) throws InterruptedException {
		ticketCounter.bookTicket(this, tickets);
	}



	public String getName() {
		
		return name;
	}
	
}
