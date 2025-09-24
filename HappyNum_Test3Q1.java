/*Q1. Write a java program to check whether number is happy number or not happy number using function.
  
 n * n = num

Comp
  happy num
*/
import java.util.*;
class HappyNum_Test3Q1
{
	static boolean isHappy(int num)
	{
	   HashSet<Integer> set = new HashSet<>();

	   int sum = 0;
	   int temp = num;   
	   while(true)   // 
	{
	    sum = 0;
	    while(temp > 0)
	    {	     	     
	        int rem = temp % 10;
		sum = sum + rem ;
		temp = temp / 10;
	    }
	     	     
		
		if(sum == 1)
		{
	     	     return true;
		}
		if(!set.add(sum))   		//it will stop if number is repeated
		{
		     return false;
		}
	   temp = sum;
 	}


	}
   
    public static void main(String args[])
    {
	int num = 20;
	

        boolean isHappy = isHappy(num);

	if(isHappy)
	     System.out.println("number is Happy ");
	else
	     System.out.println("number not Happy ");

    }
}