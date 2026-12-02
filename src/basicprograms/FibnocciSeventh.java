package basicprograms;

import java.util.Scanner;

public class FibnocciSeventh {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter  how many number");
		int n=sc.nextInt();
		
		int a=0,b=1;
		System.out.println("FIBONACCI SERIES");
		
		for(int i=1;i<=n;i++)
		{
			System.out.print(a + " ");
			int temp=a + b;
			a=b;
			b=temp;
			
		}
		System.out.println( );

	}

}
