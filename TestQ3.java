/*
Q3. Write a Java program to repeatedly multiply all non-zero digits of a number until it becomes a single 
digit.  
Sample Input :  
Input: 679  Output: 6  
Explanation: This question involves a while loop inside another loop, extracting digits using 
modulus/division, skipping zeros, and calculating product until a single-digit number is reached. It checks 
your grasp on loop control and digit-level processing. 

*/
import java.util.*;
class TestQ3
{
   public static void main(String args[])
   {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number");
	int num = sc.nextInt();
	while(num >= 10) // cheking number single digi or not
	{
	   int temp = num;   // store num into temp variable
	   int sum = 1;
	   while(temp > 0)  // checking temp is greater than 0
	   {
              int rem = temp % 10;
	      if(rem != 0){ //cheking rem bcz if rem=0 then it ultimetly form 0 which is single digit when multiply
	      sum = sum * rem;
	      }
	      temp = temp /10;
	   }
	  num = sum;    // storing sum into num
	  
	}
	System.out.println("single digit formed is : "+num);
 sc.close();
   }

}