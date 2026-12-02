package arraypackages;

import java.util.Scanner;

public class ArrayMarks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the length");
		int arraySize=sc.nextInt();
		 int marks[]=new int[arraySize];
		 System.out.println("enter marks");
		 for(int i=0;i< arraySize;i++)
		 {
			 marks[i]=sc.nextInt();
		 }
		 
       System.out.println("marks are:");
       
       for(int i=0;i< arraySize;i++)
		 {
			 System.out.println(marks[i]);
		 }
		 
	}

}
