package oopsjava;

class Stud{
	public int a=10;
	protected int b=20;
	private int c=30;
	int d=40; //default constructor
	
	void display() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
	}
	
}

public class AcessModifierExample {

	public static void main(String[] args) {
		Stud s=new Stud();
		 s.display();
		

	}

}
