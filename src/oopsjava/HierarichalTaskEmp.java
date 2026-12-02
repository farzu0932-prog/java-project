package oopsjava;

	
	class Member {
	    String name;
	    int age;
	    long phoneno;
	    String address;
	    double salary;

	    void printDetails() {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("Phone Number: " + phoneno);
	        System.out.println("Address: " + address);
	        System.out.println("Salary: " + salary);
	    }
	}

	class Employee extends Member 
	{
	    String specialization;
	}

	class Manager extends Member
	{
	    String department;
	}

	public class HierarichalTaskEmp {
	    public static void main(String[] args) {

	        Employee e = new Employee();
	        e.name = "Rahul";
	        e.age = 25;
	        e.phoneno = 9876543210L;
	        e.address = "Kochi";
	        e.salary = 30000;
	        e.specialization = "Testing";

	        System.out.println("Employee Details");
	        e.printDetails();
	        System.out.println("Specialization: " + e.specialization);

	        System.out.println();

	        Manager m = new Manager();
	        m.name = "Anu";
	        m.age = 35;
	        m.phoneno = 9876543211L;
	        m.address = "Thrissur";
	        m.salary = 50000;
	        m.department = "IT";

	        System.out.println("Manager Details");
	        m.printDetails();
	        System.out.println("Department: " + m.department);
	    }
	}
	
	
	
	
	
	





