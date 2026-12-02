package arraypackages;

import java.util.Scanner;

public class StringPalliNdrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string");
		String s=sc.next();
		int len=s.length();
		String rev="";
		
		for(int i =len-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
		
		}
		
		//System.out.println("REVERSE STRING IS : " +rev);
		
		if(s.equals(rev))
		{
			System.out.println("pallindrome");
		}
		else
		{
			System.out.println("not pallindrome");
		}

	}

}
