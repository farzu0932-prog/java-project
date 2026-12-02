package arraypackages;

import java.util.Scanner;

public class StringVowels {

	public static void main(String[] args) {
		
           Scanner sc=new Scanner (System.in);
           System.out.println("enter a string");
           String s=sc.next();
           char[] c=s.toCharArray();
           int vc=0;
           
           for(char temp:c)
           {
        	   if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u' )
        	   {
        		   vc++;
        	   }
           }
           System.out.println("vowel count=" + vc);
	}

}
