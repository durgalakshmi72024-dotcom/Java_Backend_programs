package day16.encapsulation;

public class Bank {
	private String bankNmae;
	private String branchName;
	private double interestRate;
	public String getBankNmae() {
		return bankNmae;
	}
	public void setBankNmae(String bankNmae) {
		this.bankNmae = bankNmae;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public double getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(double interestRate) {
		this.interestRate = interestRate;
	}
	

}
