/*Q4. Problem: 
Given an array of positive integers and a target sum S, find the length of the smallest contiguous 
subarray whose sum is greater than or equal to S. If no such subarray exists, return 0. 
Example: 
Input: arr = [2,3,1,2,4,3], S = 7 
Output: 2 (subarray [4,3]). 
Explanation: 
Expand window until the sum ≥ S. Then shrink from the left while maintaining the condition to 
minimize length. 
*/

class MinLenSumSubArr_jun
{
    public static void main(String args[])
    {
	int [] arr = new int[] {2,3,1,2,4,3};
	int target = 7;
	int min = Integer.MAX_VALUE;
 	int start = 0;
	for(int i=0; i<arr.length; i++)
	{   
	    int count = 0;
	    int sum = 0;
	    int left = i;
	    while(left < arr.length)
	    {   sum = sum + arr[left];
		count++;
		if( sum == target)
		{   //count = left - i;
		    break;
		}
		if(sum > target)
		{
		    break;
		}
		left++;
	    }
	    if(sum==target && count < min)
	    {	start = i;
		min = count;
	    }

	}
    	System.out.println("min length where "+target+" is found length : "+min);

	for(int i=start; i<start+min; i++)
	{
	    System.out.print("  "+arr[i]);
	}
   }
}