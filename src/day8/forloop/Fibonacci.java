package day8.forloop;

public class Fibonacci {
  public static void main(String[] args) {
     int a=0,b=1,i;
    for(i=0;i<10;i++) {
    	int c=a+b;
    	a=b;
    	b=c;
    	System.out.println("the result"+c);
    }	
}
}
