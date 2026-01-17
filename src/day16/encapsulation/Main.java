package day16.encapsulation;

public class Main {
	public static void main(String[] args) {
		Customer c=new Customer();
		c.setCustomerNmae("Asvin");
		c.setAccNum(105009);
		c.setBalance(10.0);
		c.setBankNmae("SBI bank");
		c.setBranchName("Velrampet");
		c.setInterestRate(1.5);
		System.out.println(c.getCustomerNmae());
		System.out.println(c.getAccNum());
		System.out.println(c.getBalance());
		System.out.println(c.getBankNmae());
		System.out.println(c.getBranchName());
		System.out.println(c.getInterestRate());
	}

}
