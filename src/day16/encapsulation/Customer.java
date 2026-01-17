package day16.encapsulation;

public class Customer extends Bank {
	
	private String customerNmae;
	private long accNum;
	private double balance;
	public String getCustomerNmae() {
		return customerNmae;
	}
	public void setCustomerNmae(String customerNmae) {
		this.customerNmae = customerNmae;
	}
	public long getAccNum() {
		return accNum;
	}
	public void setAccNum(long accNum) {
		this.accNum = accNum;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	

}
