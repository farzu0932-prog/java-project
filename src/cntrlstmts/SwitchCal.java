package cntrlstmts;

public class SwitchCal {

	public static void main(String[] args) {
		int a=8,b=4;
		char s='%';
		switch (s)
		{
		case '+':System.out.println(a+b);
		break;
		case '-' :System.out.println(a-b);
		break;
		case '*' :System.out.println(a*b);
		break;
		case  '/':System.out.println(a/b);
		break;
		case '%' :System.out.println(a%b);
		break;
		default : System.out.println("invalid");
		}

	}

}
