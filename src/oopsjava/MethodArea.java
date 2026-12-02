package oopsjava;

public class MethodArea {
	//SQUARE-WITHOUT PARAMETERS AND RETURN VALUE
	public void squ()
	{
		int a=4;
		int as=a*a;
		System.out.println(as);
		
	}
	
	//RECTANGLE-WITHOUT PARAMETER AND WITH RETURN TYPE
	public int rec()
	{
		//area of rectangle=l*b
	  int l=4, b=2;
	  int ar=l*b;
	  return ar;
	}
	
	//TRIANGLE-WITHOUT RETURN TYPE AND WITH PARAMETER
	public void tri(double b,double h)
	{
		//area of triangle=1/2*b*h
		double at=0.5*b*h;
		System.out.println(at);
		
		
	}
	
	
	//CIRCLE-WITH RETURN TYPE AND WITH PARAMETER
	 public double cir(double r)
	 {
		//area of circle=3.14*r*r
		double ac= 3.14*r*r;
		return ac;
		
	 }

	public static void main(String[] args) {
		MethodArea ob=new MethodArea();
		ob.squ();
		System.out.println(ob.rec());
		ob.tri(3, 2);
		System.out.println(ob.cir(4));
		
	}

}
