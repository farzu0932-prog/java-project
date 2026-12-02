package oopsjava;

public class ConstStud {
	int stdId;
	String stName;
	String sQual;
	
	public ConstStud(int stdId,String stName,String sQual)
	{
		this.stdId=stdId;
		this.stName=stName;
		this.sQual=sQual;
	}
	 public void display()
	 {
		 System.out.println("student is =" + stdId);
		 System.out.println("student name=" + stName);
		 System.out.println("student qualification= " + sQual);
	 }

	public static void main(String[] args) {
		
     ConstStud ob1=new ConstStud(101,"anna","bcom");
     ob1.display();
     
	}

}
