package Vehicle;
import java.util.Scanner;

interface movable 
{
	void start();
	void stopped();
	void turned();
	void accelerated();
	void decelerated();
}

class Vehicle implements movable
{
	int EngineNo;
	int ChassisNo;
	
	public Vehicle(int EngineNo,int ChassisNo)
	{
		this.EngineNo = EngineNo;
		this.ChassisNo = ChassisNo;
	}
	
	void unlock()
	{
		System.out.println("Vehicle has Unlocked");
	}
	
	public void start()
	{
		System.out.println("Vehicle has Started");
	}
	
	public void accelerated()
	{
		System.out.println("Vehicle has Accelerated");
	}
	
	public void turned()
	{
		System.out.println("Vehicle has Turned");
	}
	
	public void decelerated()
	{
		System.out.println("Vehicle has Decelerated");
	}
	
	public void stopped()
	{
		System.out.println("Vehicle has Stopped");
	}
	
	void lock()
	{
		System.out.println("Vehicle has Locked");
	}
}

class Car extends Vehicle
{
	int SteeringWheel = 1;
	
	public Car(int EngineNo,int ChassisNo)
	{
		super(EngineNo,ChassisNo);
	}
	
	void displayDetails()
	{
		System.out.println("\n======== Car Details ========");
		System.out.println("EngineNo. : "+super.EngineNo);
		System.out.println("ChassisNo. : "+super.ChassisNo);
		System.out.println("Has a Steering Wheel");
		System.out.println("------------------------------\n");
	}
	
	void unlock()
	{
		System.out.println("Car has Unlocked");
		start();
	}
	
	public void start()
	{
		System.out.println("Car has Started");
		accelerated();
	}
	
	public void accelerated()
	{
		System.out.println("Car has Accelerated");
		turned();
	}
	
	public void turned()
	{
		System.out.println("Car has Turned");
		decelerated();
	}
	
	public void decelerated()
	{
		System.out.println("Car has Decelerated");
		stopped();
	}
	
	public void stopped()
	{
		System.out.println("Car has Stopped");
		lock();
	}
	
	void lock()
	{
		System.out.println("Car has Locked");
	}
}

class Airplane extends Vehicle
{
	int Wings = 2;
	
	public Airplane(int EngineNo,int ChassisNo)
	{
		super(EngineNo,ChassisNo);
	}
	
	void displayDetails()
	{
		System.out.println("\n====== Airplane Details =======");
		System.out.println("EngineNo. : "+super.EngineNo);
		System.out.println("ChassisNo. : "+super.ChassisNo);
		System.out.println("Has 2 Wings");
		System.out.println("------------------------------\n");
	}
	
	void unlock()
	{
		System.out.println("Airplane has Unlocked");
		start();
	}
	
	public void start()
	{
		System.out.println("Airplane has Started");
		accelerated();
	}
	
	public void accelerated()
	{
		System.out.println("Airplane has Accelerated");
		turned();
	}
	
	public void turned()
	{
		System.out.println("Airplane has Turned");
		decelerated();
	}
	
	public void decelerated()
	{
		System.out.println("Airplane has Decelerated");
		stopped();
	}
	
	public void stopped()
	{
		System.out.println("Airplane has Stopped");
		lock();
	}
	
	void lock()
	{
		System.out.println("Airplane has Locked");
	}
}

class Boat extends Vehicle
{
	int Propeller = 4;
	
	public Boat(int EngineNo,int ChassisNo)
	{
		super(EngineNo,ChassisNo);
	}
	
	void displayDetails()
	{
		System.out.println("\n======== Boat Details =========");
		System.out.println("EngineNo. : "+super.EngineNo);
		System.out.println("ChassisNo. : "+super.ChassisNo);
		System.out.println("Has 4 Propellers");
		System.out.println("------------------------------\n");
	}
	
	void unlock()
	{
		System.out.println("Boat has Unlocked");
		start();
	}
	
	public void start()
	{
		System.out.println("Boat has Started");
		accelerated();
	}
	
	public void accelerated()
	{
		System.out.println("Boat has Accelerated");
		turned();
	}
	
	public void turned()
	{
		System.out.println("Boat has Turned");
		decelerated();
	}
	
	public void decelerated()
	{
		System.out.println("Boat has Decelerated");
		stopped();
	}
	
	public void stopped()
	{
		System.out.println("Boat has Stopped");
		lock();
	}
	
	void lock()
	{
		System.out.println("Boat has Locked");
	}
}

public class MainM {
	int menu(Scanner sc)
	{
		int ch=0;
		
		do
		{	
			System.out.print("\n\n------Vehicles List-----");
			System.out.print("\n1.Car");
			System.out.print("\n2.Airplane");
			System.out.print("\n3.Boat");
			System.out.print("\n0.Exit");
			System.out.print("\nChoose Your Vehicle :");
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

		int ch=0;
		int EngineNo = 0;
		int ChassisNo= 0;
		
		do
		{
			ch=t1.menu(sc);
			switch(ch)
			{
			case 1:
				System.out.println("\nEnter Engine No. :");
				EngineNo = sc.nextInt();
				System.out.println("\nEnter Chassis No. :");
				ChassisNo = sc.nextInt();
				
				Car t2 = new Car(EngineNo, ChassisNo);
				
				t2.displayDetails();
				t2.unlock();				

				break;
				
			case 2:	
				System.out.println("\nEnter Engine No. :");
				EngineNo = sc.nextInt();
				System.out.println("\nEnter Chassis No. :");
				ChassisNo = sc.nextInt();
				
				Airplane t3 = new Airplane(EngineNo, ChassisNo);
				
				t3.displayDetails();
				t3.unlock();
				
				break;
				
			case 3:	
				System.out.println("\nEnter Engine No. :");
				EngineNo = sc.nextInt();
				System.out.println("\nEnter Chassis No. :");
				ChassisNo = sc.nextInt();
				
				Boat t4 = new Boat(EngineNo, ChassisNo);
				
				t4.displayDetails();
				t4.unlock();
				
				break;
				
			case 0:
				System.out.print("\nThank You");
				break;	
			}
			
		}while(ch!=0);
		
		sc.close();
	}
}

//------Vehicles List-----
//1.Car
//2.Airplane
//3.Boat
//0.Exit
//Choose Your Vehicle :1
//
//Enter Engine No. :
//54565
//
//Enter Chassis No. :
//78765
//
//======== Car Details ========
//EngineNo. : 54565
//ChassisNo. : 78765
//Has a Steering Wheel
//------------------------------
//
//Car has Unlocked
//Car has Started
//Car has Accelerated
//Car has Turned
//Car has Decelerated
//Car has Stopped
//Car has Locked
//
//
//------Vehicles List-----
//1.Car
//2.Airplane
//3.Boat
//0.Exit
//Choose Your Vehicle :2
//
//Enter Engine No. :
//7576
//
//Enter Chassis No. :
//1324
//
//====== Airplane Details =======
//EngineNo. : 7576
//ChassisNo. : 1324
//Has 2 Wings
//------------------------------
//
//Airplane has Unlocked
//Airplane has Started
//Airplane has Accelerated
//Airplane has Turned
//Airplane has Decelerated
//Airplane has Stopped
//Airplane has Locked
//
//
//------Vehicles List-----
//1.Car
//2.Airplane
//3.Boat
//0.Exit
//Choose Your Vehicle :3
//
//Enter Engine No. :
//4546
//
//Enter Chassis No. :
//8976
//
//======== Boat Details =========
//EngineNo. : 4546
//ChassisNo. : 8976
//Has 4 Propellers
//------------------------------
//
//Boat has Unlocked
//Boat has Started
//Boat has Accelerated
//Boat has Turned
//Boat has Decelerated
//Boat has Stopped
//Boat has Locked
//
//
//------Vehicles List-----
//1.Car
//2.Airplane
//3.Boat
//0.Exit
//Choose Your Vehicle :0
//
//Thank You
