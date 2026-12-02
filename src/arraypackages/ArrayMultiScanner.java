package arraypackages;

import java.util.Scanner;

public class ArrayMultiScanner {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER ROW NUMBER");
		int rowSize=sc.nextInt();
		
		System.out.println("ENTER COLUMN NUMBER");
		int columnSize= sc.nextInt();
		
		int[][] ar =new int[rowSize][columnSize];
		System.out.println("enter numbers");
		for (int i=0;i<rowSize;i++)
		{
			for(int j=0;j< rowSize;j++)
			{
				ar[i][j]=sc.nextInt();
				
			}
		}
		System.out.println("enter number are:");
		for (int i=0;i<rowSize;i++)
		{
			for(int j=0;j< rowSize;j++)
			{
				System.out.println(ar[i][j]);
				
			}
		}
		
		

	}

}
