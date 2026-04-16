package Assign2_ComplexNumbers;
import java.util.Scanner;

public class complexNumbers {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n--Operations on Complex Numbers--");
			System.out.print("\n1.Calculate Magnitude");
			System.out.print("\n2.Display Conjugate");
			System.out.print("\n3.Add two Complex Numbers");
			System.out.print("\n4.Sub two Complex Numbers");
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
		complexNumbers t1 = new complexNumbers();
		int ch;
		double r1=0,i1,r2=0,i2=0;
		
		System.out.print("\nEnter real part of ComplexNo.1 :");
		r1=sc.nextDouble();
		System.out.print("\nEnter imaginary part of ComplexNo.1 :");
		i1=sc.nextDouble();
		Complex c1 = new Complex(r1,i1);
		
		System.out.print("\nEnter real part of ComplexNo.2 :");
		r2=sc.nextDouble();
		System.out.print("\nEnter imaginary part of ComplexNo.2 :");
		i2=sc.nextDouble();
		Complex c2 = new Complex(r2,i2);
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				System.out.print("\nMagnitude of ComplexNo.1 : "+c1.magnitude());
				System.out.print("\nMagnitude of ComplexNo.2 : "+c2.magnitude());
				break;
				
			case 2:	
				System.out.print("\nConjugate of ComplexNo.1 : ");
				c1.conjugate().display();
				System.out.print("\nConjugate of ComplexNo.2 : ");
				c2.conjugate().display();
				break;
				
			case 3:	
				Complex sum = c1.add(c2);
				System.out.print("\nAddition of Complex Numbers is: "+sum.r+"+"+sum.i+"i");
				break;
				
			case 4:	
				System.out.print("\nSubtraction of Complex Numbers is: ");
				c1.sub(c2).display(); //method chaining
				break;	
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}
}

class Complex
{
	double r;
	double i;
	
	Complex(double r,double i)
	{
		this.r=r;
		this.i=i;
	}
	
	double magnitude()
	{
		return Math.sqrt(r*r + i*i);
	}
	
	Complex conjugate()
	{
		return new Complex((this.r),(-this.i));
	}
	
	Complex add(Complex c)
	{
		return new Complex((this.r+c.r),(this.i+c.i));
	}
	
	Complex sub(Complex c)
	{
		return new Complex((this.r-c.r),(this.i-c.i));
	}
	
	void display()
	{
		System.out.print("("+this.r+")+("+this.i+")i");		
	}
}

//Enter real part of ComplexNo.1 :5
//
//Enter imaginary part of ComplexNo.1 :2
//
//Enter real part of ComplexNo.2 :6
//
//Enter imaginary part of ComplexNo.2 :3
//
//
//--Operations on Complex Numbers--
//1.Calculate Magnitude
//2.Display Conjugate
//3.Add two Complex Numbers
//4.Sub two Complex Numbers
//0.Exit
//Enter Your Choice:1
//
//Magnitude of ComplexNo.1 : 5.385164807134504
//Magnitude of ComplexNo.2 : 6.708203932499369
//
//--Operations on Complex Numbers--
//1.Calculate Magnitude
//2.Display Conjugate
//3.Add two Complex Numbers
//4.Sub two Complex Numbers
//0.Exit
//Enter Your Choice:2
//
//Conjugate of ComplexNo.1 : (5.0)+(-2.0)i
//Conjugate of ComplexNo.2 : (6.0)+(-3.0)i
//
//--Operations on Complex Numbers--
//1.Calculate Magnitude
//2.Display Conjugate
//3.Add two Complex Numbers
//4.Sub two Complex Numbers
//0.Exit
//Enter Your Choice:3
//
//Addition of Complex Numbers is: 11.0+5.0i
//
//--Operations on Complex Numbers--
//1.Calculate Magnitude
//2.Display Conjugate
//3.Add two Complex Numbers
//4.Sub two Complex Numbers
//0.Exit
//Enter Your Choice:4
//
//Subtraction of Complex Numbers is: (-1.0)+(-1.0)i
//
//--Operations on Complex Numbers--
//1.Calculate Magnitude
//2.Display Conjugate
//3.Add two Complex Numbers
//4.Sub two Complex Numbers
//0.Exit
//Enter Your Choice:0
//
//Thank You
