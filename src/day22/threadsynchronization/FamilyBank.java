package day22.threadsynchronization;

public class FamilyBank implements Runnable {
 Object obj;
	Bank bank;
	String person;
	public FamilyBank(Object obj){
		this.obj=obj;
		}

	public FamilyBank(Bank bank, String person) {
		this.bank = bank;
		this.person = person;
	}

	public synchronized void run() {
		synchronized(obj) {
			
		
		if (person.equals("Father")) {
			for (int i = 1; i <= 5; i++) {
				bank.deposit(5000, person);
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		} else {
			for (int i = 1; i <= 5; i++) {
				bank.withdraw(2500, person);
				try {
					Thread.sleep(1500);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		}
	}

	public static void main(String[] args) {
		Bank bank = new Bank();

		FamilyBank father = new FamilyBank(bank, "Father");
		FamilyBank mother = new FamilyBank(bank, "Mother");
		FamilyBank daughter = new FamilyBank(bank, "Daughter");

		Thread t1 = new Thread(father);
		Thread t2 = new Thread(mother);
		Thread t3 = new Thread(daughter);

		t1.start();
		t2.start();
		t3.start();
	}
}
