package day21.threaddemo;

public class Tstate extends Thread {
	public void run() {
		System.out.println(Thread.currentThread().getState());
		try {
			Thread.currentThread().sleep(5000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		System.out.println(Thread.currentThread().getState());

	
	}
	public static void main(String[] args) {
		Tstate ts1=new Tstate();
		System.out.println(ts1.getState());
		try {
			Thread.currentThread().sleep(1000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		ts1.start();
		try {
			Thread.currentThread().sleep(2000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		System.out.println(ts1.getState());
		try {
			Thread.currentThread().sleep(5000);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		System.out.println(ts1.getState());

	}

}
