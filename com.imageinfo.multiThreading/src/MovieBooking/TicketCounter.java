package MovieBooking;

public class TicketCounter {
	private int totalTickets=50;
	
	public synchronized void bookTicket(MiddleLayer middleLayer,int tickets) throws InterruptedException {
		System.out.println(middleLayer.getName()+" "+tickets+" Tickets...");
		
		if(tickets<=totalTickets) {
			Thread.sleep(1000);
			totalTickets-=tickets;
			
			System.out.println("Ticket Booked Successfully...."+totalTickets+" ticket left");
		}
		else {
			System.out.println("Sorry Not Enough Tickets...."+totalTickets+" ticket left");
		}
	}

}
