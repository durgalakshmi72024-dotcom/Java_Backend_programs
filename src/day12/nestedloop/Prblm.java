package day12.nestedloop;

public class Prblm {
	public static void main(String[] args) {
		int num= 4;
		int n = 0;
		for (int i = 1; i <= num; i++) {
			if (num % i != 0) {
				n++;
			}
		}
		if (n==0) {
			System.out.println("its a prime num");
		} else {
			System.out.println("not a prime num");
		}
	}

}
