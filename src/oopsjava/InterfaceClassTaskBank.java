package oopsjava;

import java.util.Scanner;

interface Bank{
	public void acdetails();
	public void bal();
	public void withdraw();
	public void deposit();
	
	
}
class BankApp implements Bank{
	
	Scanner sc=new Scanner(System.in);
	int bal=1000;
	int acnum;
	int withdraw;
	int deposit;
	

	@Override
	public void acdetails() {
		System.out.println("ACCOUNT HOLDER NAME:Farzana K R");
		System.out.println("ENTER YOPUR ACCOUNT NUMBER : ");
		acnum=sc.nextInt();
		System.out.println("Your account details : " + acnum );
		System.out.println("balnce : " + bal);
		
	}
	@Override
	public void bal() {
		System.out.println("account balance is : " + bal);
		
	}
	
	@Override
	public void withdraw() {
		System.out.println("enter withdrawal amount :  ");
		withdraw=sc.nextInt();
		bal=bal-withdraw;
		System.out.println("Your final balance is : " +bal);
		
		
		
	}

	@Override
	public void deposit() {
		System.out.println("deposit amount : ");
		deposit=sc.nextInt();
		bal=bal+deposit;
		System.out.println("your final balance is : " + bal);
		
	}

	
	}
	

public class InterfaceClassTaskBank {

	public static void main(String[] args) {
		
 BankApp ba=new BankApp();
 ba.acdetails();
 ba.deposit();
 ba.withdraw();
 ba.bal();
	}

}
