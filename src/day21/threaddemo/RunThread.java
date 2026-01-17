package day21.threaddemo;

public class RunThread implements Runnable{

	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for(int i=0;i<50;i++) {
			System.out.println(Thread.currentThread().getName() + "value is:"+i);
		}
		
	}
	public static void main(String[] args) {
	
		RunThread rt1 = new RunThread();
		Thread td1 = new Thread(rt1);
		Thread td2 = new Thread(rt1);
		Thread td3 = new Thread(rt1);
		Thread td4 = new Thread(rt1);
		td1.start();
		td2.start();
		td3.start();
		td4.start();
		
		
	}

	

}
