package oopsjava;


class Parent1{
	public void job() {
		System.out.println("doctor");
	}
	
	public void edu()
	{
		System.out.println("mbbs");
	}
}

class Child1 extends Parent1
{

	@Override
	public void job() {
		System.out.println("eng");
		// TODO Auto-generated method stub
		super.job();
	}

	@Override
	public void edu() {
		System.out.println("btech");
		// TODO Auto-generated method stub
		super.edu();
	}
	
}
public class PolyMethodOveriding {

	public static void main(String[] args) {
		
      Child1 ob=new Child1();
      ob.edu();
      ob.job();
	}

}
