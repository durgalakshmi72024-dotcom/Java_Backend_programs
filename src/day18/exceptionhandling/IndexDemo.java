package day18.exceptionhandling;

public class IndexDemo {
	public static void main(String[] args) {
		int a[] = { 10, 20 };
		try {
			System.out.println(a[3]);
		} catch (ArrayIndexOutOfBoundsException ai) {
			System.out.println(ai);
		}
	}

}
