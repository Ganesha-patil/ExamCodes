/*Q1. Write a java program to print 1 to nth Strong number.
Example:
145 → 1! + 4! + 5! = 145 ✔
Strong numbers between 1 and 140 are:
1
2
145
*/
 import java.util.*;
class StrongNums_jun
{
    public static void main(String args[])
    {
	Scanner sc = new Scanner(System.in);

	System.out.println("enter the number");
	int num = sc.nextInt();
	
	for(int i=1; i<=145; i++)
	{
	    int sum = 0;
	    int temp = i;

	    while(temp > 0)
	    {
		int rem = temp % 10;
		int start = 1;
		int fact = 1;
		while(start <= rem)
		{
		    fact = fact * start;
		    start++;
		}
		sum = sum + fact;
		temp = temp / 10;
	    }
	    if(sum == i)
	    {
		System.out.println(i);
   	    }

	}
	
	sc.close();
    }
}