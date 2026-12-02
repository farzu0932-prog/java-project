package oopsjava;

public class EmployeeTask {
	int empId;
	String empName;
	String empDesgn;
	
	public void disDetails()
	{
		System.out.println("employee id: " + empId);
		System.out.println("employee name: " + empName);
		System.out.println("employee designation: " + empDesgn);
		
	}
	

	public static void main(String[] args) {
		EmployeeTask ob1=new EmployeeTask();
		ob1.empId=101;
		ob1.empName="anu";
		ob1.empDesgn="tester";
		
		ob1.disDetails();
		
		System.out.println(" ");
		
		EmployeeTask ob2=new EmployeeTask();
		ob2.empId=102;
		ob2.empName="binu";
		ob2.empDesgn="tester";
		
		ob2.disDetails();
		
		

	}

}
