package basicprograms;

import java.util.Scanner;

public class IntegerandavgEight {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum=0;
		
		for(int i=1;i<=10;i++)
		{
			System.out.println("enter integer  " + i);
		    sum=sum+sc.nextInt();
			
		}
       float avg= sum/10 ;
       System.out.println(" ");
       System.out.println("AVERAGE VALUE =" + avg);
       
	}

}
