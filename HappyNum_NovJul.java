/* Q1. Write a java program to check whether number is happy number or not.
1² + 9² = 1 + 81 = 82  
8² + 2² = 64 + 4 = 68  
6² + 8² = 36 + 64 = 100  
1² + 0² + 0² = 1
*/
import java.util.*;
class HappyNum_NovJul
{
    public static void main(String args[])
    {
	int num = 19;
	Set<Integer> hs = new HashSet<>();
	int temp = num;
	while(true)
	{
	    int sum = 0;
	    while(temp > 0)
	   {
		int rem = temp % 10;
		sum = sum + (rem * rem);
		temp = temp / 10;
	  }
		//System.out.println(sum);

	    temp = sum;
	  if(!hs.add(sum))
	  {
		System.out.println("number is not happy");
		break;
	  }
	  if(sum == 1){
		System.out.println("number is happy");
		break;
	  }
	}
    }
}