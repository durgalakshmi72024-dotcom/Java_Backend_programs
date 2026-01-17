package day13.oops;

public class StudentDetails {
	String name;
	int regNo,m1,m2,m3;
	String college;
	int totalMarks;
	double avg;
public void findTotalMarks(){
	totalMarks=m1+m2+m3;
}
public void findAverage() {
	avg=totalMarks/3;
}
public void displayStudentDetails() {
	System.out.println("Student name:"+name);
	System.out.println("Reg no:"+regNo);
	System.out.println("Mark1:"+m1);
	System.out.println("Mark2:"+m2);
	System.out.println("Mark3:"+m3);
	System.out.println("College name:"+college);
	System.out.println("Total Marks:"+totalMarks);
	System.out.println("Average:"+avg);
}
public static void main(String args[]) {
    StudentDetails butti=new StudentDetails();
    butti.name="butti";
    butti.college="CCET";
    butti.regNo=36;
    butti.m1=0;
    butti.m2=1;
    butti.m3=2;
    butti.findTotalMarks();
    butti.findAverage();
    butti.displayStudentDetails();
    
}
}