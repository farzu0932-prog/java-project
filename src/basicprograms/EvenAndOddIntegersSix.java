package basicprograms;

import java.util.Scanner;

public class EvenAndOddIntegersSix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        System.out.println("enter how many number");
		int num= sc.nextInt();
		
		int even=0,odd=0;
	
		System.out.println("enter a number");
		for(int i=0;i < num;i++)
		{
			int val = sc.nextInt();
			if(val % 2 == 0)
			{
				even=even+val;
			}
			else
			{
				odd=odd+val;
			}
			
		}
			System.out.println("sum of even number is:" + even);
			System.out.println("sum of odd number is:" + odd);
			
		
	}

}

