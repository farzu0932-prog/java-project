package basicprograms;

import java.util.Scanner;

public class AmstrongTen {

	public static void main(String[] args) {
		   Scanner sc=  new Scanner (System.in);
		      System.out.println("enter your numbers");
		      int n = sc.nextInt();
		      int temp=n;
		      int sum=0;
		      
		      while(n>0)
		      {
		    	  int d=n%10;
		    	  sum=sum+(d*d*d);
		    	  n=n/10;
		      }
		      if(sum==temp)
		      {
		    	  System.out.println("amstrong number");
		    	  
		      }
		      else
		      {
		    	  System.out.println("not a amstrong number");
		      }
		   

	}

}
