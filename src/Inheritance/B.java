package Inheritance;
	
	public class B extends A{

		int y;
		
		static int z=12; 
		
		//defaultly injected
		public B() {
			super();  //superclass default constructor call  A();
			this.y = 0;
		}
		
		public B(int y, int x, int m) {
		    super(x, m); //A();
			this.y = y;
		}
		
		public void displayY() {
			System.out.println("Inside B class : y Value : " + this.y); //this is default injected
			System.out.println("Inside B class calling x : " + this.x);
			System.out.println("Inside B pritng m value : " + this.m);
			
			System.out.println("Inside B class z value " + z); //B.z  defauly injected
		} 
		
		public void methOfBClass() {
			System.out.println("inside class B  method");
		}
		
		public static void main(String[] args) {
			B b = new B(55, 75, 85);
			
			// A(); 
			
			b.methOfBClass();
			b.methOfAClass();
			
			b.displayY();
			//b.displayX();
			
		}
		
		
	}


