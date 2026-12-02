package basicpack;

public class Task1swap {

	public static void main(String[] args) {
		int x=40,y=30;
		System.out.println("value of x= " + (x));
		System.out.println("value of y=" + (y) );
		System.out.println(" ");
        int  temp=x;//temp is a temporary variable
        x=y;
        y=temp;
        System.out.println("USING TEMPORARY VARIABLE");
    	System.out.println("value of x= "+ (x));
    	System.out.println("value of y= "+ (y));
    	//System.out.println("value of temp= "+ (temp));
		System.out.println("" );
		System.out.println(" ");
		System.out.println("WITHOUT USING TEMPORARY VARIABLE");
		x+=y;//x=30,y=40-x=x+y=30+40=70 so x=70
		y=x-y;//70-30=40,so y=40
		x=x-y;//70-40=30,so x=30
		System.out.println("value of x=" + (x));
		System.out.println("value of y=" + (y));
	}

}
