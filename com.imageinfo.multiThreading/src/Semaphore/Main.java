package Semaphore;

import java.util.concurrent.Semaphore;

class Printer{
	private Semaphore semaphore;
	
	public Printer(int permits) {
		semaphore=new Semaphore(permits); 
	}
	
	public void printf(String documents) throws InterruptedException {
		semaphore.acquire();
		
		System.out.println(Thread.currentThread().getName()+" is printing: "+documents);
		
		Thread.sleep(2000);
		
		System.out.println(Thread.currentThread().getName()+" finished printing  "+documents);
		
		semaphore.release();
	}
}
public class Main {

	public static void main(String[] args) {
		Printer printer=new Printer(2);
		
		for(int i=0;i<=10;i++) {
			String docName="Document"+ i;
			new Thread(()-> {
				try {
					printer.printf(docName);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			},"user-" + i).start();
		}

	}

}
