package Assign3_StudentResult;
import java.util.Scanner;

public class topgrade {
	int roll;
	String name;
	int[] marks= new int[5];
	
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n--Student Data Operations--");
			System.out.print("\n1.Display TopGrade Student");
			System.out.print("\n2.Display All");
			System.out.print("\n3.Update Data");
			System.out.print("\n4.Delete Data");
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
	
	void update(Scanner sc)
	{		
		System.out.print("\nNew Student Name: ");
		name=sc.next();
		
		for(int j=0;j<5;j++)
		{
			System.out.print("\nNew Student Subject "+(j+1)+" marks (out of 100) :");
			sc.nextInt();
		}
	}
	
	void delete()
	{		
		roll=-1;
		name=null;
		
		for(int j=0;j<5;j++)
		{
			marks[j]=-1;
		}
	}
	
	
	double calculateGrade()
	{
		int sum=0;
		double grade=0;
		
		for(int i=0;i<5;i++)
		{
			sum += marks[i];
		}
		grade=(sum/5)/10;
		return grade;
	}
	
	void display()
	{
		System.out.print("\n"+name+"\t"+roll);
	}
	
	public static void main(String[] args)
	{
		int ch=0,r=0;
		topgrade t1=new topgrade();
		
		Scanner sc = new Scanner(System.in);
		
		topgrade[] students= new topgrade[2];
		
		for(int i=0;i<2;i++)
		{
			topgrade s = new topgrade();
			
			System.out.print("\n");
			System.out.print("\nStudent "+(i+1)+" RollNo: ");
			s.roll=sc.nextInt();
			
			System.out.print("\nStudent "+(i+1)+" Name: ");
			s.name=sc.next();
			
			for(int j=0;j<5;j++)
			{
				System.out.print("\nStudent "+(i+1)+" Subject "+(j+1)+" marks (out of 100) :");
				s.marks[j]=sc.nextInt();
			}
			
			students[i] = s;
		}
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				System.out.print("\nTop Band Students: ");
				System.out.print("\nName \tRollNo: ");
				for(int i=0;i<2;i++)
				{
					double grade=0;
					grade=students[i].calculateGrade();
					
					if(grade>=8)
					{
						students[i].display();
					}
				}
				break;
				
			case 2:	
				System.out.print("\nAll Students: ");
				System.out.print("\nName \tRollNo: ");
				for(int i=0;i<2;i++)
				{
					students[i].display();
				}
				break;
				
			case 3:	
				System.out.print("\nEnter RollNo to Update it's Data: ");
				r=sc.nextInt();
				for(int i=0;i<2;i++)
				{
					if(r==students[i].roll)
					{
						students[i].update(sc);
					}
				}
				break;
				
			case 4:	
				System.out.print("\nEnter RollNo to Update it's Data: ");
				r=sc.nextInt();
				for(int i=0;i<2;i++)
				{
					if(r==students[i].roll)
					{
						students[i].delete();
					}
				}
				break;
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		
		sc.close();
	}
}

//Enter Student Data (2 Students):
//Student 1 RollNo: 901
//
//Student 1 Name: swara
//
//Student 1 Subject 1 marks (out of 100) :88
//
//Student 1 Subject 2 marks (out of 100) :88
//
//Student 1 Subject 3 marks (out of 100) :88
//
//Student 1 Subject 4 marks (out of 100) :88
//
//Student 1 Subject 5 marks (out of 100) :88
//
//
//Student 2 RollNo: 902
//
//Student 2 Name: maya
//
//Student 2 Subject 1 marks (out of 100) :66
//
//Student 2 Subject 2 marks (out of 100) :66
//
//Student 2 Subject 3 marks (out of 100) :66
//
//Student 2 Subject 4 marks (out of 100) :66
//
//Student 2 Subject 5 marks (out of 100) :66
//
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:1
//
//Top Band Students: 
//Name 	RollNo: 
//swara	901
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:2
//
//All Students: 
//Name 	RollNo: 
//swara	901
//maya	902
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:3
//
//Enter RollNo to Update it's Data: 901
//
//New Student Name: ram
//
//New Student Subject 1 marks (out of 100) :99
//
//New Student Subject 2 marks (out of 100) :99
//
//New Student Subject 3 marks (out of 100) :99
//
//New Student Subject 4 marks (out of 100) :99
//
//New Student Subject 5 marks (out of 100) :99
//
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:2
//
//All Students: 
//Name 	RollNo: 
//ram	901
//maya	902
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:4
//
//Enter RollNo to Update it's Data: 902
//
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:2
//
//All Students: 
//Name 	RollNo: 
//ram	901
//null	-1
//
//--Student Data Operations--
//1.Display TopGrade Student
//2.Display All
//3.Update Data
//4.Delete Data
//0.Exit
//Enter Your Choice:0
//
//Thank You