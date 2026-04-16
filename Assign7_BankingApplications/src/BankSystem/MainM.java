package BankSystem;

import java.util.ArrayList;
import java.util.Scanner;

class Account
{
	int accID;
	int balance;
	int deposit;
	int withdraw;
	
	public Account(int accID, int balance)
	{
		this.accID=accID;
		this.balance=balance;
	}
	
	void display()
	{
		System.out.println("\n-------Account Details------");
		System.out.println("Account ID: "+this.accID);
		System.out.println("Account Balance: "+this.balance);
	}
	
	void deposit(Scanner sc)
	{
		System.out.println("Enter amount to deposit: ");
		deposit=sc.nextInt();
		this.balance+=deposit;
		System.out.println("Amount Deposited!");
		System.out.println("Updated Account Balance: "+this.balance);
	}
	
	void withdraw(Scanner sc)
	{
		System.out.println("Enter amount to withdraw: ");
		withdraw=sc.nextInt();
		if(withdraw<=balance)
		{
			this.balance-=withdraw;
			System.out.println("Amount Withdrawn!");
			System.out.println("Updated Account Balance: "+this.balance);
		}
		else
		{
			System.out.println("Insufficient account balance!");
		}
	}
	
	int getAccID()
	{
		return this.accID;
	}
}

class Savings extends Account
{
	int intRate;
	int intAmt;
	
	public Savings(int accID, int balance, int intRate)
	{
		super(accID, balance);
		this.intRate=intRate;
	}
	
	void disIntrest()
	{
		intAmt = (super.balance*this.intRate)/100;
		System.out.println("Intrest Amount (after a year on existing balance) : "+this.intAmt);
	}
	
	void display()
	{
		System.out.println("\n-------Account Details------");
		System.out.println("Account ID: "+super.accID);
		System.out.println("Account Type: Savings");
		System.out.println("Intrest Rate: "+this.intRate);
		System.out.println("Account Balance: "+super.balance);
	}

}

class Current extends Account
{	
	public Current(int accID, int balance)
	{
		super(accID, balance);
	}
	
	void display()
	{
		System.out.println("\n-------Account Details------");
		System.out.println("Account ID: "+super.accID);
		System.out.println("Account Type: Current");
		System.out.println("Account Balance: "+super.balance);
	}
}

public class MainM {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n------Welcome to the BANK desk-----");
			System.out.print("\n1.Create Savings Account");
			System.out.print("\n2.Create Current Account");
			System.out.print("\n3.Deposit");
			System.out.print("\n4.Withdraw");
			System.out.print("\n5.Display All Accounts");
//			System.out.print("\n6.Calculate Savings Acc Intrest");
			System.out.print("\n0.Exit");
			System.out.print("\nEnter Your Choice :");
			ch=sc.nextInt();
			if(ch<0||ch>5)
			{
				System.out.print("\nEnter Valid Choice!");
			}
		}while(ch<0||ch>5);
		
		return ch;		
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		MainM t1 = new MainM();

		int ch=0;
		int accID=0;
		int balance=0;
		int intRate=0;
		
		ArrayList<Account> acc = new ArrayList<>();
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				System.out.print("\nEnter New Savings Account Details: ");
				System.out.print("\nAccID: ");
				accID=sc.nextInt();
				System.out.print("Starting Balance: ");
				balance=sc.nextInt();
				System.out.print("IntRate: ");
				intRate=sc.nextInt();
				
				Savings t2 = new Savings(accID,balance,intRate);
				acc.add(t2);
				
				break;
				
			case 2:	
				System.out.print("\nEnter New Current Account Details: ");
				System.out.print("\nAccID: ");
				accID=sc.nextInt();
				System.out.print("Starting Balance: ");
				balance=sc.nextInt();
				
				Current t3 = new Current(accID,balance);
				acc.add(t3);
				
				break;
				
			case 3:
				System.out.print("\nEnter AccID to Deposit into: ");
				accID=sc.nextInt();
				for(int i=0;i<acc.size();i++)
				{
					if(acc.get(i).getAccID() == accID)
					{
						acc.get(i).deposit(sc);
					}
				}
				break;
				
			case 4:
				System.out.print("\nEnter AccID to Withdraw from: ");
				accID=sc.nextInt();
				for(int i=0;i<acc.size();i++)
				{
					if(acc.get(i).getAccID() == accID)
					{
						acc.get(i).withdraw(sc);
					}
				}
				break;	
			
			case 5:
				System.out.print("\n------------All Accounts-------------\n");
				for (int i = 0; i < acc.size(); i++)
				{
					acc.get(i).display();
				}
				break;
			
//			case 6:	
//				System.out.print("\nEnter AccID to Calculate Intrest of: ");
//				accID=sc.nextInt();
//				for(int i=0;i<acc.size();i++)
//				{
//					if(acc.get(i).getAccID() == accID)
//					{
//						acc.get(i).disIntrest(sc);
//					}
//				}
//				break;
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}
}



//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :1
//
//Enter New Savings Account Details: 
//AccID: 001
//Starting Balance: 100
//IntRate: 5
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :2
//
//Enter New Current Account Details: 
//AccID: 002
//Starting Balance: 200
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :3
//
//Enter AccID to Deposit into: 001
//Enter amount to deposit: 
//1000
//Amount Deposited!
//Updated Account Balance: 1100
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :4
//
//Enter AccID to Withdraw from: 002
//Enter amount to withdraw: 
//500
//Insufficient account balance!
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :4
//
//Enter AccID to Withdraw from: 001
//Enter amount to withdraw: 
//500
//Amount Withdrawn!
//Updated Account Balance: 600
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :5
//
//------------All Accounts-------------
//-------Account Details------
//Account ID: 1
//Account Type: Savings
//Intrest Rate: 5
//Account Balance: 600
//
//-------Account Details------
//Account ID: 2
//Account Type: Current
//Account Balance: 200
//
//
//------Welcome to the BANK desk-----
//1.Create Savings Account
//2.Create Current Account
//3.Deposit
//4.Withdraw
//5.Display All Accounts
//0.Exit
//Enter Your Choice :0
//
//Thank You