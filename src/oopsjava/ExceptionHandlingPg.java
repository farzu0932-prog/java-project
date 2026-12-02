package oopsjava;

//throwable-exception-inbuild exception(array , int (arithematic),null(nullexception))

public class ExceptionHandlingPg {

	public static void main(String[] args) {
		
		try {
			int a=10 ,b=0 ;
			int c=a/10;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
			
		}
		System.out.println("hello");
		
		try {
			String s=null;
			int sl=s.length();
			System.out.println(sl);
		}
		catch(NullPointerException e1) {
			System.out.println(e1.getMessage());
		}
		System.out.println("hi");
		
		int ar[]=new int[1];
		ar[0]=10;
		ar[1]=20;
		

	}

}
