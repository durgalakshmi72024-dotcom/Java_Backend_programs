package day11.switchbasic;

import java.util.Scanner;

public class Guess {
	public static void main(String[] args) {
		int n = 19, chance = 5, time = 0, guess;
		do {
			Scanner scan = new Scanner(System.in);
			System.out.println("Enter your guess value:");
			guess = scan.nextInt();
			chance--;
			time++;
			if (n < 100 && n > 0) {
				if (chance > 0) {
					if (guess < n) {
						System.out.println("Try bigger you've chance");
					} else if (guess > n) {
						System.out.println("Try smaller you've chance");
					} else {
						switch (time) {
						case 1:
							System.out.println("Genious,You've guessed in your first try");
							break;
						case 2:
							System.out.println("Amazing,You've guessed in your Second try");
							break;
						case 3:
							System.out.println("Very good,You've guessed in your third try");
							break;
						case 4:
							System.out.println("Good,You've guessed in your fourth try");
							break;
						case 5:
							System.out.println("Not bad,You've guessed in your fifth try");
							break;
						default:
						}
					}
				} else {
					System.out.println("You've missed");

				}
			} else {
				System.out.println("Try the num between 1 and 99");
			}

		} while (chance != 0 && guess != 19);
	}

}
