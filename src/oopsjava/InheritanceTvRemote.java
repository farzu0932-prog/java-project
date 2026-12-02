package oopsjava;
class TvRemote
{
	public void button()
	{
		System.out.println("button-tvremote");
	}
	public void color()
	{
		System.out.println("color-tvremote");
	}
}
class SmartTv extends TvRemote
{
	public void powerButton()
	{
		System.out.println("powerbutton-smarttv");
	}
}
class Tv extends SmartTv
{
	public void menuButton()
	{
		System.out.println("menubutton-tv");
	}
}

public class InheritanceTvRemote {

	public static void main(String[] args) {
		Tv ob=new Tv();
		ob.menuButton();
		ob.powerButton();
		ob.color();
		ob.button();

	}

}
