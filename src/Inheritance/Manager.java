package Inheritance;

public class Manager extends Employee {
	int Teamsize;
	double bonus, total;

	public Manager() {

	}

	public Manager(int Teamsize, double bonus, int empId, String empname, double salary) {
		super(empId, empname, salary);
		this.Teamsize = Teamsize;
		this.bonus = bonus;
	}

	public void displaymanagerDetails() {
		System.out.println("Team Size:" + this.Teamsize);
		System.out.println("Bonus:" + this.bonus);
		System.out.println("Total:" + total);
	}

	public double findtotalCompensation() {
		return total = annualsalary + bonus;
	}

	public static void main(String[] args) {
		Manager m = new Manager(5, 5000, 1905, "Abirami", 50000);
		m.callingMethods();
	}
	public void callingMethods() {
		findannualsalary();
		displayemployeeDetails();
		findtotalCompensation();
		displaymanagerDetails();
	}
}
