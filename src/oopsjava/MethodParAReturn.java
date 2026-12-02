package oopsjava;

public class MethodParAReturn {
	//method without parameters and return type-void;does not return any value-add():no parameters
	public void add1()
	{
		int a=10,b=20;
		int c=a+b;
		System.out.println("added value:" + c);
	}
	
	 //method with return type and without parameter
	public int add2() {
		int a=20,b=10;
		int c=a+b;
		return c;
		
	}
	
	//method without return type and with parameters
	public void add3(int a,int b)
	{
		int c=a+b;
		System.out.println("added value:" + c);
	}
	
	//method with return type and with parameters
	public int add4(int a, int b)
	{
		int c=a+b;
		return c;
	
	}

	public static void main(String[] args) {
		MethodParAReturn ob=new MethodParAReturn();
		ob.add1(); //no need of sop ,bcz void return no value
		
		//int marks=ob.sub();
		//System.out.println(marks);-another way for output
		
		System.out.println("added value:"+ ob.add2());
		
		ob.add3(20,10 );
		
		System.out.println("added value:" + ob.add4(20,10));
		
		

	}

}
