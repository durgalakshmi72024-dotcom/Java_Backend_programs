package day18.exceptionhandling;

public class NullPointerDemo {
	String s;
	public void display() {
		try {
		System.out.println(s.charAt(1));
		}catch(NullPointerException npe) {
			System.out.println(npe);
		}
	}
		public static void main(String[] args) {
			NullPointerDemo n=new NullPointerDemo();
			n.display();
		}
			
		
	}


