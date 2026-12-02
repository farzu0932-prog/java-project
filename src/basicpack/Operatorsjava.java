package basicpack;

public class Operatorsjava {

	public static void main(String[] args) {
		int a=60,b=30;
		System.out.println("         OPERATORS IN JAVA         ");
		System.out.println("ARITHEMATIC OPERATORS");
		System.out.println("value of a+b =" + (a+b));
		System.out.println("value of a-b =" + (a-b));
		System.out.println("value of a*b =" + (a*b));
		System.out.println("value of a/b =" + (a/b));
		System.out.println("value of a%b =" + (a%b));//MODULUS OPerator,reminder
		System.out.println(5+9+"L"+25+30);

		
		System.out.println("  ");
		System.out.println(" "); 
		System.out.println("RELATIONAL OPERATORS");//true or false
		System.out.println("value of a==b =" + (a==b)); 
		System.out.println("value of a<b =" + (a<b)); 
		System.out.println("value of a>b =" + (a>b)); 
		System.out.println("value of a<=b =" + (a<=b)); 
		System.out.println("value of a>=b =" + (a>=b)); 
		System.out.println("value of a!=b =" + (a!=b)); 
		
		System.out.println(" "); 
		System.out.println(" "); 
		System.out.println("ASSIGNMENT OPERATORS "); 
		System.out.println("value of a=b =" + (a=b));//a=b a=30
		System.out.println("value of a+=b =" + (a+=b));//a=a+b,30+30=60,a=60
		System.out.println("value of a-=b =" + (a-=b));//60-30=30,a=30
		System.out.println("value of a*=b =" + (a*=b));//30*30=90,a=900
		System.out.println("value of a/=b =" + (a/=b));//900/30=30,a=30
		System.out.println("value of a  =" + (a) +"  " + "value of b="+ (b)); 
		
		System.out.println(" "); 
		System.out.println(" "); 
		System.out.println("LOGICAL OPERATORS "); 
		String c="hello",d="world";
		System.out.println("value of c&&d=" + (c=="hello"&&d=="hi"));//both cases are same=true
		System.out.println("value of c!!d=" + (c=="hi" || d=="world"));//if one condition is true
		System.out.println("value of !c=" + !(c=="world"));
		System.out.println("value of !d=" + !(d=="world"));
		
		
		System.out.println(" ");
		System.out.println("" );
		System.out.println("UNARY OPERATORS");
		System.out.println("value of a =" + (a));
		System.out.println("value of post increement a++=" + (a++));
		System.out.println("value of a" + (a));
		System.out.println("value of post decreement a-- =" + (a--));
		System.out.println("value of a" + (a));
		
		System.out.println(" ");
		System.out.println("value of pre increement ++a=" + (++a));
		System.out.println("value of a" + (a));
		System.out.println("value of pre decrement  --a=" + (--a));
		System.out.println("value of a" + (a));
		
		
		System.out.println(" ");
		System.out.println("" );
		System.out.println("TERNARY OPERATOR ");
		//VARIABLE NAME=CONDITION?"EXP1":"EX[P2" (if else conditions)
		String s=a>b?"a is greater":"b is greater";
		System.out.println("value of s="+(s) );
		System.out.println(" ");
		System.out.println("" );
		
		
		
		
		
		
		
		
		
	}

}
