/*Q6. Given an integer array nums, return all the triplets [nums[i], nums[j], nums[k]] such that i != j, i != k, 
and j != k, and nums[i] + nums[j] + nums[k] == 0. Notice that the solution set must not contain duplicate 
triplets. 
 
 Example 1:  
Input: nums = [-1,0,1,2,-1,-4]  
Output: [[-1,-1,2],[-1,0,1]] 
Example 2:  
Input: nums = [0,1,1]  
Output: []  
Explanation: The only possible triplet does not sum up to 0. 
int nums[] = new int[]{-1,0,1,2,-1,-4};
            for(int i=0; i<nums.length-2; i++)
      {  if(nums[i] != nums[i+1] && nums[i+1] != nums[i+2] && nums[i] != nums[i+2] )
	 {   int total = nums[i] + nums[i+1] + nums[i+2];
	 	
		list.add(nums[i]);
		list.add(nums[i+1]);
		list.add(nums[i+2]);

		if(total == 0)
			al.addAll(list);
	}	
     }

NOT COMPLETE
*/
import java.util.*;

class TestQ6
{  
   public static void main(String args[])
   {
      ArrayList<Integer> al = new ArrayList<Integer>();
      ArrayList<Integer> list = new ArrayList<Integer>();

      int nums[] = new int[]{-1,0,1,2,-1,-4};
       for(int i=0; i<nums.length; i++)
      {  if(nums[i] != nums[i+1] && nums[i+1] != nums[i+2] && nums[i] != nums[i+2] )
	 {   int total = nums[i] + nums[i+1] + nums[i+2];
	 	
		list.add(nums[i]);
		list.add(nums[i+1]);
		list.add(nums[i+2]);

		if(total == 0)
			al.addAll(list);
	}	
     }

	System.out.println(al);
   }
}