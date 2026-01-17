package day13.oops;
import java.util.*;
public class Paraa {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter");
		String n= "(),{},[]";
		String x=scan.next();
		if(x.contains(n)) {
			System.out.println("inValid");
		}else {
			System.out.println("valid");
		}
		
	}
}
