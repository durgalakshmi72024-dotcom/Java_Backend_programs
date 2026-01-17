package Inheritance;

public class A {
		int x;
		int m;

		public A() {
			super();
			this.x = 0;
		}
		
		public A(int x) {
			super();
			this.x = x;
		}
		
		public A(int x, int m) {
			super();
			this.x = x;
			this.m = m;
		}

		public void displayX() {
			System.out.println("Class A : X value " + this.x);
		}
		
		public void methOfAClass() {
			System.out.println("inside class A  method");
		}

		public static void main(String args[]) {
			A a = new A(100); // object of class A
			a.displayX();
		}

	}


