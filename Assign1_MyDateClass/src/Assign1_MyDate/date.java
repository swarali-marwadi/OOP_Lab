package Assign1_MyDate;
import java.util.Scanner;

public class date {
	
	int day;
	int month;
	int year;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in); 
		
		date h1 = new date();
		System.out.println("Enter Birthdate : ");
		System.out.print("Day= ");
		h1.day=sc.nextInt();
		System.out.print("Month= ");
		h1.month=sc.nextInt();
		System.out.print("Year= ");
		h1.year=sc.nextInt();
		System.out.println("Birth-Date : "+h1.day+"/"+h1.month+"/"+h1.year);
		
		date h2 = new date();
		h2.day=23;
		h2.month=1;
		h2.year=2006;
		System.out.println("Birth-Date : "+h2.day+"/"+h2.month+"/"+h2.year);
		
		date h3 = new date();
		h3.day=9;
		h3.month=2;
		h3.year=2006;
		System.out.println("Birth-Date : "+h3.day+"/"+h3.month+"/"+h3.year);
		
		date h4 = new date();
		h4.day=7;
		h4.month=10;
		h4.year=2006;
		System.out.println("Birth-Date : "+h4.day+"/"+h4.month+"/"+h4.year);
		
		sc.close();	

	}

}

//Enter Birthdate : 
//Day= 12
//Month= 1
//Year= 2006
//Birth-Date : 12/1/2006
//Birth-Date : 23/1/2006
//Birth-Date : 9/2/2006
//Birth-Date : 7/10/2006
