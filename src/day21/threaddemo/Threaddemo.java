package day21.threaddemo;

public class Threaddemo extends Thread{
	public void run() {
		System.out.println(Thread.currentThread().getName());
		for(int i=0;i<50;i++) {
			System.out.println(Thread.currentThread().getName() + "value is:"+i);
		}
	
	}
	public static void main(String[] args) {
		System.out.println(Thread.currentThread().getName());
		Threaddemo td1=new Threaddemo();
		Threaddemo td2=new Threaddemo();
		Threaddemo td3=new Threaddemo();
		Threaddemo td4=new Threaddemo();
		td1.start();
		td2.start();
		td3.start();
		td4.start();
		

	}

}
