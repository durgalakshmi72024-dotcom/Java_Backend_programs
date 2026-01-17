package day1.basics;

public class ArithPractice {
	public void methodOne() {
		System.out.println("me,myself and i");
		
	}
public void methodTwo() {
	System.out.println("hear me out");
}
public static void main(String args[]) {
	int a = 10;
	int b = 5;
	int c = a+b;
	int d = a-b;
	int e = a*b;
	int f = a/b;
	System.out.println("addition:"+c);
    System.out.println("sub:"+d);
    System.out.println("mul:"+e);
    System.out.println("did:"+f);

    ArithPractice jk=new ArithPractice();
    jk.methodOne();
    jk.methodTwo();
}
}

