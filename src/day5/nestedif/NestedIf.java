package day5.nestedif;

public class NestedIf {
	public static void main(String args[]) {
		int unit=128;
		int bcp=15;
		double a=0;
		if(unit<=10) {
			a=(unit*0.50);
		} 
		else if(unit>10 && unit<=100) {
			a=(10*0.50)+(unit-10)*2.00;
		}
		else if(unit>100 && unit<=200) {
			a=(10*0.50)+(90*2.00)+(unit-100)*4.00;
		}
		else if(unit>200 && unit<=300) {
			a=(10*0.50)+(90*2.00)+(100*4.00)+(unit-200)*6.00;
		}
		else if(unit>300 && unit<=400) {
			a=(10*0.50)+(90*2.00)+(100*4.00)+(100*6.00)+(unit-300)*10.00;
		}
		else if(unit>400 && unit<=500) {
			a=(10*0.50)+(90*2.00)+(100*4.00)+(100*6.00)+(100*10.00)+(unit-400)*12.00;
		}
		else if(unit>500) {
	a=(10*0.50)+(90*2.00)+(100*4.00)+(100*6.00)+(100*10.00)+(100*12.00)+(unit-500)*14;
		}
	a=a+bcp;
	System.out.println("EB amount:"+a);
}
}
