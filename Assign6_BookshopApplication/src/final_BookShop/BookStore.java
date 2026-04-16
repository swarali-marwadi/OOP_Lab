package final_BookShop;

import java.util.Scanner;
import java.util.ArrayList;

class Book
{
	String title;
	String publication;
	int quantity;
	int price;
	
	public Book(String title, String publication, int quantity, int price)
	{
		this.title=title;
		this.publication=publication;
		this.quantity=quantity;
		this.price=price;
	}
}

class TextBook extends Book
{
	String subject;
	
	public TextBook(String subject, String title, String publication, int quantity, int price)
	{
		super(title, publication, quantity, price);
		this.subject=subject;
	}
	
	void display()
	{
		System.out.print("\n-----------------------------");
		System.out.print("\nName: "+this.title);
		System.out.print("\nPublication: "+this.publication);
		System.out.print("\nQuantity: "+this.quantity);
		System.out.print("\nPrice: "+this.price);
		System.out.print("\nSubject: "+this.subject);
		System.out.print("\n-----------------------------");
	}
}

class Novel extends Book
{
	String author;
	
	public Novel(String author, String title, String publication, int quantity, int price)
	{
		super(title, publication, quantity, price);
		this.author=author;
	}
	
	void display()
	{
		System.out.print("\n-----------------------------");
		System.out.print("\nName: "+this.title);
		System.out.print("\nPublication: "+this.publication);
		System.out.print("\nQuantity: "+this.quantity);
		System.out.print("\nPrice: "+this.price);
		System.out.print("\nAuthor: "+this.author);
		System.out.print("\n-----------------------------");
	}
}

public class BookStore {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n------Welcome to the BOOKSTORE-----");
			System.out.print("\n1.Add TextBook");
			System.out.print("\n2.Add Novel");
			System.out.print("\n3.Display All Books");
			System.out.print("\n4.Calculate Total Inventory Value");
			System.out.print("\n0.Exit");
			System.out.print("\nEnter Your Choice :");
			ch=sc.nextInt();
			if(ch<0||ch>4)
			{
				System.out.print("\nEnter Valid Choice!");
			}
		}while(ch<0||ch>4);
		
		return ch;		
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		BookStore t1 = new BookStore();

		int ch=0;
		String title;
		String publication;
		int quantity;
		int price;
		String subject;
		String author;
		int total=0;
		
		ArrayList<TextBook> tb = new ArrayList<>();
		ArrayList<Novel> nv = new ArrayList<>();
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				System.out.print("\nEnter New TextBook Details: ");
				System.out.print("\nName: ");
				title=sc.next();
				System.out.print("Publication: ");
				publication=sc.next();
				System.out.print("Quantity: ");
				quantity=sc.nextInt();
				System.out.print("Price: ");
				price=sc.nextInt();
				System.out.print("Subject: ");
				subject=sc.next();
				
				TextBook t2 = new TextBook(subject, title, publication, quantity, price);
				tb.add(t2);
				
				break;
				
			case 2:	
				System.out.print("\nEnter New Novel Details: ");
				System.out.print("\nName: ");
				title=sc.next();
				System.out.print("Publication: ");
				publication=sc.next();
				System.out.print("Quantity: ");
				quantity=sc.nextInt();
				System.out.print("Price: ");
				price=sc.nextInt();
				System.out.print("Author: ");
				author=sc.next();
				
				Novel t3 = new Novel(author, title, publication, quantity, price);
				nv.add(t3);
				
				break;
				
			case 3:	
				System.out.print("\n------------All Books-------------");
				System.out.print("\nTextBooks-> ");
				if(tb.size()==0)
				{
					System.out.println("\n---------------------------");
					System.out.println("No Textbooks Available");
					System.out.println("---------------------------");
				}
				else
				{
					for (int i = 0; i < tb.size(); i++)
					{
						tb.get(i).display();
					}
				}
				System.out.print("\nNovels-> ");
				if(nv.size()==0)
				{
					System.out.println("\n---------------------------");
					System.out.println("No Novels Available");
					System.out.println("---------------------------");
				}
				else
				{
					for (int i = 0; i < nv.size(); i++)
					{
						nv.get(i).display();
					}
				}
				break;
				
			case 4:	
				for (int i = 0; i < tb.size(); i++)
				{
					total+=tb.get(i).price*tb.get(i).quantity;
				}
				for (int i = 0; i < nv.size(); i++)
				{
					total+=nv.get(i).price*nv.get(i).quantity;
				}
				System.out.print("\nTotal Inventory Price = "+total);
				
				break;	
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}
}



//------Welcome to the BOOKSTORE-----
//1.Add TextBook
//2.Add Novel
//3.Display All Books
//4.Calculate Total Inventory Value
//0.Exit
//Enter Your Choice :1
//
//Enter New TextBook Details: 
//Name: EGC
//Publication: S&C
//Quantity: 20
//Price: 300
//Subject: English
//
//
//------Welcome to the BOOKSTORE-----
//1.Add TextBook
//2.Add Novel
//3.Display All Books
//4.Calculate Total Inventory Value
//0.Exit
//Enter Your Choice :3
//
//------------All Books-------------
//TextBooks-> 
//-----------------------------
//Name: EGC
//Publication: S&C
//Quantity: 20
//Price: 300
//Subject: English
//-----------------------------
//Novels-> ---------------------------
//No Novels Available
//---------------------------
//
//
//------Welcome to the BOOKSTORE-----
//1.Add TextBook
//2.Add Novel
//3.Display All Books
//4.Calculate Total Inventory Value
//0.Exit
//Enter Your Choice :4
//
//Total Inventory Price = 6000
//
//------Welcome to the BOOKSTORE-----
//1.Add TextBook
//2.Add Novel
//3.Display All Books
//4.Calculate Total Inventory Value
//0.Exit
//Enter Your Choice :0
//
//Thank You
