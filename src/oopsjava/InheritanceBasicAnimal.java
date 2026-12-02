package oopsjava;
class Basic 
{
	public void eat()
	{
		System.out.println("eat-basicanimal");
	}
	public void sleep()
	{
		System.out.println("sleep-basicanimal");
	}
}

class Monkey extends Basic
{
	public void jump()
	{
		System.out.println("jump-monkey");
	}
	public void bite()
	{
		System.out.println("bite-monkey");
	}
}
class Human extends Monkey
{
	public void speak()
	{
		System.out.println("speak-human");
	}
}



public class InheritanceBasicAnimal {

	public static void main(String[] args) {
		
            Human ob=new Human();
            ob.jump();
            ob.bite();
            ob.speak();
            ob.sleep();
            ob.eat();
	}

}
