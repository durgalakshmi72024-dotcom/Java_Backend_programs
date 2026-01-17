package day17.finalkey;

public class A {
	final int a=19;
	public final int typeOne() {
		return a;
	}
	public static void main(String[] args) {
		A d=new A();
		d.typeOne();
		System.out.println(d.typeOne());
	
		
	}

}
