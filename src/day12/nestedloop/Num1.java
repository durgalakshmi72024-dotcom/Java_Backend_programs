package day12.nestedloop;

public class Num1 {
	public static void main(String[] args) {
		int val = 1;
		for (int i = 1; i < 5; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(val + " ");
				val++;
			}
			System.out.println();
		}
	}

}
