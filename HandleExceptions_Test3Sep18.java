/*
Q7. Create a menu-driven program where the user can select an option to simulate different exceptions and handle them using try-catch blocks.
1. ArithmeticException:
2. NullPointerException:
3. NumberFormatException:
4. ArrayIndexOutOfBoundsException:
5. ClassNotFoundException:
COMP
*/
import java.util.*;

public class HandleExceptions_Test3Sep18
{
    public static void main(String args[])
    {
	Scanner sc = new Scanner(System.in);
	System.out.println(" enter your choice \n 1. ArithmeticException: \n 2. NullPointerException: \n 3. NumberFormatException: \n 4. ArrayIndexOutOfBoundsException: \n 5. ClassNotFoundException: ");

	int choice = sc.nextInt();
	switch (choice)
	{
	    case 1 :
		System.out.println(" Handing  ArithmeticException: ") ;
		try
		{
		    int c = 10 / 0;
		}
		catch(Exception ex)
		{
		    System.out.println(" exception : "+ex);
		}
	    break;

	    case 2 :
		System.out.println(" Handing  NullPointerException: ") ;
		try
		{
		    int arr[] = null;
		    System.out.println(arr[0]);
		}
		catch(Exception ex)
		{
		    System.out.println(" exception : "+ex);
		}

	    break;

	    case 3 :
		System.out.println(" Handing  NumberFormatException: ") ;
		try
		{
		     System.out.println(" enter name "); 
		     String name = sc.nextLine(); 
		     int id = Integer.parseInt(name);
		}
		catch(Exception ex)
		{
		    System.out.println(" exception : "+ex);
		}


	    break;

	    case 4 :
		System.out.println(" Handing  ArrayIndexOutOfBoundsException: ") ;
		try
		{
			int arr[] = new int[] {1,2,3};
		       System.out.println(arr[3]);

		}
		catch(Exception ex)
		{
		    System.out.println(" exception : "+ex);
		}


	    break;

	    case 5 :
		System.out.println(" Handing  ClassNotFoundException:") ;
		try
		{
		     Class.forName("example");
		}
		catch(Exception ex)
		{
		    System.out.println(" exception : "+ex);
		}


	    break;


	}

    sc.close();
    }
}