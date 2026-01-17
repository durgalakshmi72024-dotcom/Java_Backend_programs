package Inheritance;

public class Son extends Father {
	int myMoney;

	public Son() {
		super();
		this.myMoney = 0;
	}

	public Son(int money, int myMoney) {
		super(money);
		this.myMoney = myMoney;
	}

	// userdefined constructor - money, mymoney

	public void displayTotalAsset() {
		System.out.println("Father Asset Value : " + this.money);
		System.out.println("My asset value is : " + this.myMoney);
	}

	public static void main(String[] args) {
		Son s1 = new Son(50000, 10000);
		s1.displayTotalAsset();
	}

}
