package day3.methtypes;

public class MethDemo {
	public static void main(String args[]) {
		MethDemo.Two();
		MethDemo.Addition(19, 5);
		int value=MethDemo.Rate();
		System.out.println(value);
		int result=MethDemo.Mult(100,200);
		System.out.println(result);
		
	}
	public static void Two() {
	System.out.println("Static of method two");
	
	}
	public static void Addition(int a, int b) {
		int c=a+b;
		System.out.println("addition of two nos:"+c);
		
	}
    public static int Rate() {
        int toll=105;
        return toll;
    }
    public static int Mult(int thv1,int thv2) {
    	return(thv1*thv2);
    }
        

}
