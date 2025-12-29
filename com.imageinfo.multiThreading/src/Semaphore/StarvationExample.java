package Semaphore;

class StarvationTask extends Thread{

	public StarvationTask(String name) {
		super(name);
	}
	
	public void run() {
		for(int i=0;i<1_00_000;i++) {
			if(i%20000==0)
			System.out.println(Thread.currentThread().getName()+" is executing "+ i+" iteration");
		}
	}
}
public class StarvationExample {

	public static void main(String[] args) {
		StarvationTask t1=new StarvationTask("Highest Priority");
		StarvationTask t2=new StarvationTask("Second Highest Priority");
		StarvationTask t3=new StarvationTask("Medium Priority");
		StarvationTask t4=new StarvationTask("Lowest Priority");
		
		t1.setPriority(10);
		t2.setPriority(7);
		t3.setPriority(5);
		t4.setPriority(1);
		
		t4.start();
		t3.start();
		t2.start();
		t1.start();

	}

}
