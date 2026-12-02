package oopsjava;

class Dog
{
	public void dogDetails()
	{
		System.out.println("dog details");
	}
}

class Babydog extends Dog
{
	public void babyDogDetails()
	{
		System.out.println("baby dog details");
	}
}

class Pup extends Babydog
{
	public void pubDetails()
	{
		System.out.println("pup details");
	}
}

public class MultiLevelInheritancePg {

	public static void main(String[] args) {
		Pup ob1=new Pup();
		ob1.babyDogDetails();
		ob1.dogDetails();
		ob1.pubDetails();

	}

}
