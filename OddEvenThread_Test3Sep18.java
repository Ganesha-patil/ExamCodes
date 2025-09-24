/*Q6. Create a Java program to process a range of numbers using multithreading.
Requirements:
1. Accept a number N from the user.
2. Create two threads:
EvenThread: Prints all even numbers from 1 to N and calculates their sum.
OddThread: Prints all odd numbers from 1 to N and calculates their product.
3. Use Thread.join() to ensure both threads complete before the main thread prints results.
4. Display the sum of even numbers and product of odd numbers at the end.
Logic Operations Involved:
• Thread creation and execution order
• Mathematical sum and product calculations
• Thread

COMP
*/

import java.util.*;
class EvenThread extends Thread
{    int sum = 0;
     int n;
     void setNum(int n)
     {
	this.n = n;
     }
     public void run()
     {
	try
	{
		     System.out.println("Even thread Printing Even number : ");

	    for(int i=0; i<n; i++)
	    {
		Thread.sleep(100);
		if(i % 2 == 0)
		{    sum = sum + i;
		     System.out.print("  "+i);
		}
	    }
	     System.out.println("\n sum even numbers is : "+sum);
	}
	catch(Exception ex)
	{
	     System.out.println("Exception occur ");
	}
     }

}
class OddThread extends Thread
{    int prod = 1;
     int n;
     void setNum(int n)
     {
	this.n = n;
     }

     public void run()
     {
	try
	{
            System.out.println("Odd thread Printing odd number : "+prod);
	    for(int i=0; i<n; i++)
	    {
		Thread.sleep(100);
		if(i % 2 != 0)
		{    prod = prod * i;
		     System.out.print("  "+i);
		}
	    }
	     System.out.println("\n product of odd numbers is : "+prod);
	}
	catch(Exception ex)
	{
	     System.out.println("Exception occur ");
	}
     }

}

class OddEvenThread_Test3Sep18
{
    public static void main(String args[]) throws Exception
    {
	int n = 20;

	EvenThread t1 = new EvenThread();
	t1.setNum(n);
	t1.start();
	t1.join();
	OddThread t2 = new OddThread();
	t2.setNum(n);
	t2.start();
	t2.join();
    }
}