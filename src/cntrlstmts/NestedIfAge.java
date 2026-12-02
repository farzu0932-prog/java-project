package cntrlstmts;

public class NestedIfAge {

	public static void main(String[] args) {
		int age=23,wght=55;
		if(age>=18)
		{
			if(wght>=50)
			{
				System.out.println("eligible for blood donation");
			}
			else
			{
				System.out.println("not eligible :under weight");
			}
			
		}
		else
		{
			System.out.println("not eligible:minor");
		}
			

	}

}
