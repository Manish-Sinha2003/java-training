package MovieBooking;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainController {
	public static void main(String args[]) throws InterruptedException {
		TicketCounter counter=new TicketCounter();
		
//		MiddleLayer counter1=new MiddleLayer("Manish",counter);
//		Thread t1=new Thread(()->{
//			try {
//				counter1.bookTicket(5);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		});
//		t1.start();
//		ExecutorService service = Executors.newFixedThreadPool(3);
		
//		ExecutorService service = Executors.newCachedThreadPool();
		
		ExecutorService service = Executors.newSingleThreadExecutor();
		

     
        MiddleLayer counter1 = new MiddleLayer("Manish", counter);
        MiddleLayer counter2 = new MiddleLayer("Rahul", counter);
        MiddleLayer counter3 = new MiddleLayer("Aman", counter);
        MiddleLayer counter4 = new MiddleLayer("Krishan", counter);
        MiddleLayer counter5 = new MiddleLayer("Deepika", counter);
        MiddleLayer counter6 = new MiddleLayer("Yahvi", counter);


        service.submit(() -> book(counter1, 10));
        service.submit(() -> book(counter2, 20));
        service.submit(() -> book(counter3, 15));
        service.submit(() -> book(counter4, 5));
        service.submit(() -> book(counter5, 8));
        service.submit(() -> book(counter6, 12));

   
        service.shutdown();
	}
	
	 private static void book(MiddleLayer counter, int tickets) {
	        try {
	            counter.bookTicket(tickets);
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	    }
}
