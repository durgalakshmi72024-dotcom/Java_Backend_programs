package day12.nestedloop;

public class NumPrblm {
	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				System.out.print(" ");
				if (i == 1 || i == 5 || j == 1 || j == 5) {
					System.out.print(i + " ");
				} else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}

}
