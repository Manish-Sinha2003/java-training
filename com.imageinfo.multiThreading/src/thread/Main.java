package thread;



public class Main {
	public static void main(String[] args) {
		 
		Thread[] t1=new Thread[100_00_000];
		
		for(Thread thread: t1) {
			new Thread(()->{
				System.out.println(Thread.currentThread().getName());
			}).start();
		}
		
	}
}
