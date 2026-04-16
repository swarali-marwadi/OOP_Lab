package ExceptionHandling;
//import java.util.Scanner;

public class MainM {
	public static void main(String[] args)
	{		
		try
		{	int a=10,b=0;
			int c;
			
			c=a/b;
			System.out.println(" "+c);
		}
		catch(ArithmeticException e)
		{
			System.out.println("\n/ by zero exception ");
		}
		catch(Exception e)
		{
			System.out.println("\nParent Exception ");
		}
		finally
		{
			System.out.println("Finally after Arithmetic Exception catch block");
		}
		
		try
		{
			int arr[] = {2,5,6};
			
			System.out.println("\n"+arr[5]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("\nOut of Bound Array Index Exception ");
		}
		catch(Exception e)
		{
			System.out.println("\nParent Exception ");
		}
		finally
		{
			System.out.println("Finally after Array Index Out Of Bounds Exception catch block");
		}
		
		try
		{
			String str = null;
		    
			System.out.println("\n"+str.length());
		}
		catch(NullPointerException e)
		{
			System.out.println("\nCannot invoke 'String.length()' because 'str' is null ");
		}
		catch(Exception e)
		{
			System.out.println("\nParent Exception ");
		}
		finally
		{
			System.out.println("Finally after Null Pointer Exception catch block");
		}
	}
}

// / by zero exception 
//Finally after Arithmetic Exception catch block
//
//Out of Bound Array Index Exception 
//Finally after Array Index Out Of Bounds Exception catch block
//
//Cannot invoke 'String.length()' because 'str' is null 
//Finally after Null Pointer Exception catch block
