package oopsjava;
class Animal
{
	public void eat()
	{
		System.out.println("eat-animal");
	}
	public void sleep()
	{
		System.out.println("sleep-animal");
	}
}
class Lion extends Animal
{
	public void lionMethod()
	{
		System.out.println("lionmethod");
		
	}
}
class Tiger extends Animal
{
	public void tigerMethod()
	{
		System.out.println("TIGERMETHOD");
	}
}

public class HierarichalAnimal {

	public static void main(String[] args) {
		
     Lion l=new Lion();
     l.eat();
     l.sleep();
     l.lionMethod();
     
     System.out.println(" ");
     
     Tiger t=new Tiger();
     t.eat();
     t.sleep();
     t.tigerMethod();
    		 
	}

}
