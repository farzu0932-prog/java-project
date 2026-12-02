package basicprograms;

import java.util.Scanner;

public class ReverseFive {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter a number");
		int n=sc.nextInt();
		
		int r=0;
		while(n>0)
		{
			int d=n%10;
			r=r*10+d;
			n=n/10;
			
		}
		System.out.println("reverse number ="+ r);


	}

}
