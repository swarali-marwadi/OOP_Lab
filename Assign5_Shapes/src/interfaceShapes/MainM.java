package interfaceShapes;

import java.util.Scanner;

public class MainM {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n------Operations on Shapes-----");
			System.out.print("\n1.Circle");
			System.out.print("\n2.Square");
			System.out.print("\n3.Right Angled Triangle");
			System.out.print("\n0.Exit");
			System.out.print("\nEnter Your Choice Shape to operate on :");
			ch=sc.nextInt();
			if(ch<0||ch>3)
			{
				System.out.print("\nEnter Valid Choice!");
			}
		}while(ch<0||ch>3);
		
		return ch;		
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		MainM t1 = new MainM();
		double radius;
		double side;
		double base;
		double height;
		int ch=0;
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				//circle
				System.out.print("\nEnter radius of Circle :");
				radius=sc.nextDouble();
				Shape c = new Circle(radius);
				c.area();
				c.peri();

				break;
				
			case 2:	
				//square
				System.out.print("\nEnter side of Square :");
				side=sc.nextDouble();
				Shape s = new Square(side);
				s.area();
				s.peri();
				
				break;
				
			case 3:	
				//triangle
				System.out.print("\nEnter base of Triangle :");
				base=sc.nextDouble();
				System.out.print("\nEnter height of Triangle :");
				height=sc.nextDouble();
				Shape t = new Triangle(base,height);
				t.area();
				t.peri();
				
				break;
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}
}

interface Shape
{
	void area();
	
	void peri();
	
}

class Circle implements Shape
{
	double radius;
	
	public Circle(double radius)
	{
		this.radius=radius;
	}
	
	public void area()
	{
		System.out.println("\nArea of Circle = "+3.14*radius*radius);
	}
	
	public void peri()
	{
		System.out.println("\nPerimeter/Circumference = "+2*3.14*radius);
	}
}

class Square implements Shape
{
	double side;
	
	public Square(double side)
	{
		this.side=side;
	}
	
	public void area()
	{
		System.out.println("\nArea of Square = "+side*side);
	}
	
	public void peri()
	{
		System.out.println("\nPerimeter of Square = "+4*side);
	}
}

class Triangle implements Shape
{
	double base;
	double height;
	
	public Triangle(double base, double height)
	{
		this.base=base;
		this.height=height;
	}
	
	public void area()
	{
		System.out.println("\nArea of Triangle = "+0.5*base*height);
	}
	
	public void peri()
	{
		System.out.println("\nPerimeter of Triangle = "+(base+height+(Math.sqrt(base*base + height*height))));
	}
}

//------Operations on Shapes-----
//1.Circle
//2.Square
//3.Right Angled Triangle
//0.Exit
//Enter Your Choice Shape to operate on :1
//
//Enter radius of Circle :5
//
//Area of Circle = 78.5
//
//Perimeter/Circumference = 31.400000000000002
//
//
//------Operations on Shapes-----
//1.Circle
//2.Square
//3.Right Angled Triangle
//0.Exit
//Enter Your Choice Shape to operate on :2
//
//Enter side of Square :7
//
//Area of Square = 49.0
//
//Perimeter of Square = 28.0
//
//
//------Operations on Shapes-----
//1.Circle
//2.Square
//3.Right Angled Triangle
//0.Exit
//Enter Your Choice Shape to operate on :3
//
//Enter base of Triangle :3
//
//Enter height of Triangle :4
//
//Area of Triangle = 6.0
//
//Perimeter of Triangle = 12.0
//
//
//------Operations on Shapes-----
//1.Circle
//2.Square
//3.Right Angled Triangle
//0.Exit
//Enter Your Choice Shape to operate on :0
//
//Thank You