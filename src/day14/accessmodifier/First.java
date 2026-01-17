package day14.accessmodifier;

public class First {
   public void methodone() {
	   System.out.println("First class methone");
   }
   protected void methodTwo() {
	   System.out.println("First class methtwo");
   }

   void methodThree() {
	   System.out.println("First class methtthree");
   }

   private void methodFour() {
	   System.out.println("First class methfour");
   }
   public static void main(String[] args) {
	First f=new First();
	f.methodone();
	f.methodTwo();
	f.methodThree();
	f.methodFour();
}


}
