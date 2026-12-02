package arraypackages;

public class StringEqualConcat {

	public static void main(String[] args) {
	  String s1="hello";
	  String s2="HELLO";
	  String s3="world";
	  
	  System.out.println(s1+s3);
	  System.out.println(s1.concat(s3));
	  
	  System.out.println(s1.equals(s2));
	  System.out.println(s1.equalsIgnoreCase(s2));
	  
	  System.out.println(s2.toLowerCase());
	  System.out.println(s3.toUpperCase());
	  
	  System.out.println("length of the word is : "+ s3.length());
	  
	  System.out.println(s2.contains("Equal"));
	  System.out.println(s1.contains(s3)); 
	  System.out.println(s3.contains("ld"));
	  
	  String s4="           Hi";
	  System.out.println(s4.trim());//remove white spaces
	  
	  String s5="hello farzana";
	  System.out.println(s5.replace("hello","hi"));
	  
	  System.out.println(s5.startsWith("h"));
      System.out.println(s5.endsWith("ana"));
      
      //FOR EACH LOOP-FOR(DATATYPE TEMPVAR:ARRAYNAME)
      char[] cArray=s1.toCharArray();
      for(char temp: cArray)
      {
    	 System.out.print(temp + " "); 
    	 
      }
      
      
      System.out.println("");
      String s6="how are you";
      String[] cArra=s6.split(" ");
       for(String temp: cArra)
       {
    	   System.out.println(temp);
       }
      
      
       String[] aArr=s5.split(" ");
       for(String tem:aArr)
       {
    	   System.out.println(tem);
       }
      
	}

}
