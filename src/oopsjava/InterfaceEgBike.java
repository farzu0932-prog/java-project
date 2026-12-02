package oopsjava;

interface BikeAcc{
	public void bikAcce();
}
 interface Bike extends BikeAcc{
	 public void wheels();
 }
 
 class Yamaha implements Bike{

	@Override
	public void bikAcce() {
		System.out.println("yamaha-bikeaccelaration");
		
	}

	@Override
	public void wheels() {
		System.out.println("yamaha-wheels");
		
	}
	 
 }
public class InterfaceEgBike {

	public static void main(String[] args) {
		Yamaha y=new Yamaha();
		y.wheels();
		y.bikAcce();

	}

}
