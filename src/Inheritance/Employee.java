package Inheritance;

public class Employee {

	int empId;
	String empname;
	double salary;
	double annualsalary;
	public Employee() {

	}

	public Employee(int empId, String empname, double salary) {
		this.empId = empId;
		this.empname = empname;
		this.salary = salary;
	}

	public void displayemployeeDetails() {
		System.out.println("Employee Id:" + this.empId);
		System.out.println("Employee name:" + this.empname);
		System.out.println("Employee salary:" + this.salary);
		System.out.println("annual salary:" + annualsalary);
	}

	public double findannualsalary() {
		return annualsalary = 12 * salary;
	}

}
