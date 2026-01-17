package Collection;

import java.util.ArrayList;
import java.util.*;

public class LinearSearch {
	public static void main(String args[]) {

		int flag = 0;

		ArrayList<Integer> numbers = new ArrayList<Integer>(Arrays.asList(2, 3, 4, 6, 7, 9, 1));
		Scanner scan = new Scanner(System.in);
		System.out.println("enter the element you want to search");
		int targetelement = scan.nextInt();
		for (int i = 0; i < numbers.size(); i++) {
			if (numbers.get(i) == targetelement) 
			
			{
				flag = 1;
			}

		}

		if (flag == 1) {
			System.out.println("element found");

		} else {
			System.out.println("element not found");
		}
		
		
		System.out.println(numbers);

	}
}