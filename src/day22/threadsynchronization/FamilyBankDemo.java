package day22.threadsynchronization;

public class FamilyBankDemo implements Runnable {
	BankingProcess bank;
	String person;

	public FamilyBankDemo(BankingProcess bank, String person) {
		this.bank = bank;
		this.person = person;
	}

	@Override
	public synchronized void run() {
		synchronized (person) {
			synchronized (bank) {

				if (person.equals("Father")) {
					for (int i = 1; i <= 5; i++) {
						bank.deposit(5000, person);
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e) {
						}
					}
				} else {
					for (int i = 1; i <= 5; i++) {
						bank.withdraw(2500, person);
						try {
							Thread.sleep(1500);
						} catch (InterruptedException e) {
				      }
				   }
				}
			}
		}
	}

	public static void main(String[] args) {
		BankingProcess bank = new BankingProcess();

		FamilyBankDemo father = new FamilyBankDemo(bank, "Father");
		FamilyBankDemo mother = new FamilyBankDemo(bank, "Mother");
		FamilyBankDemo daughter = new FamilyBankDemo(bank, "Daughter");

		Thread t1 = new Thread(father);
		Thread t2 = new Thread(mother);
		Thread t3 = new Thread(daughter);

		t1.start();
		t2.start();
		t3.start();
	}
}
