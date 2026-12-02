package oopsjava;

//SINGLE LEVEL INHERITANCE
class Parent
{
	int age;
	//METHOD NAME
	public void famName()
	{
		System.out.println("family name");
	}
}

class Child extends Parent
{
	public void insta()
	{
		System.out.println("instgram name");
	}
}
public class SingleLevelInheritancePg {

	public static void main(String[] args) {
		Child ob = new Child();
		//ob.age;
		ob.famName();
		ob.insta();
		
		

	}

}
