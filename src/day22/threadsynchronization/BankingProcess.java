package day22.threadsynchronization;

public class BankingProcess {
	private int balance = 10000;

		public synchronized void deposit(int amount, String name) {
			balance += amount;
			System.out.println(name + " deposited ₹" + amount + " and Current Balance: ₹" + balance);
		}

		public synchronized void withdraw(int amount, String name) {
			if (balance < amount) {
				System.out.println(name + " wants to withdraw ₹" + amount + " but balance is low. Withdrawal denied.");
			}

			balance -= amount;
			System.out.println(name + " withdraw ₹" + amount + " Current Balance: ₹" + balance);
		}
	


}
