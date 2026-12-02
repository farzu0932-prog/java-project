package oopsjava;

public class PolymorphismAdd {
	public void add()
	{
		int a=20,b=10;
		int sum=a+b;
		System.out.println(sum);
	}
	public void add(int a,int b)
	{
	  System.out.println(a+b);	
	}
	public void add(int a,int b,int c)
	{
		 System.out.println(a+b+c);
	}
    public void add(double a,double b)
    {
    	System.out.println(a+b);
    }
	public static void main(String[] args) {
		
    PolymorphismAdd ob= new PolymorphismAdd();
    ob.add();
    ob.add(10, 20);
    ob.add(10,10,10);
    ob.add(10.0, 20.0);
    
	}

}
