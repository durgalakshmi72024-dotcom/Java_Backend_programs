package Inheritance;

public class Father {

	public Father(int money) {
		super();
		this.money = money;
	}

	public Father() {
		super();
		this.money = 0;
	}

	int money;

	public void displayMoney() {
		System.out.println(money);
	}

	public static void main(String[] args) {

		Father f = new Father(50000);
		f.displayMoney();

	}

}
