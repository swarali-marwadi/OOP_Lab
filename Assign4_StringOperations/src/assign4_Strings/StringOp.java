package assign4_Strings;
import java.util.Scanner;

public class StringOp {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n--Operations on Strings--");
			System.out.print("\n1.Print first, last and middle characters");
			System.out.print("\n2.Display Monogram");
			System.out.print("\n0.Exit");
			System.out.print("\nEnter Your Choice:");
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
		int ch=0;
		StringOp t1 = new StringOp();
		StringHelper s = new StringHelper();		
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				s.firstMiddleLast(sc);
				break;
				
			case 2:	
				
				break;
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}	
}

class StringHelper {
	String s;
	String words;
	
	void firstMiddleLast(Scanner sc)
	{
		String s;
		System.out.print("\nEnter String :");
		s = sc.next();
		
		System.out.print("\nFirst Chracter :"+s.charAt(0));
		System.out.print("\nLast Chracter :"+s.charAt(s.length()-1));
		System.out.print("\nMiddle Chracters :"+s.substring(1,s.length()-1));
	}
	
	void monogram(Scanner sc)
	{
		String words;
		System.out.print("\nEnter string to get monogram of :");
		words = sc.next();
			
		
	}
}
