/*Q3. We are asked to find the smallest element to the right of every element in the array.
•
If a smaller element exists on the right, store that.
•
If no element is smaller, store -1.
Input: {8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28}

Output:{3, 18, 18, 3, 25, 25, 43, 43, 3, -1, 25, 25, 28, 28, -1}
  
	3  18  18  3  3  3  43  43  3  -1  25  25  -1  28  -1 ( small > arr[j] && arr[i] <= arr[j-1] )
	
	3, 3, 3, 3, 3, 3, 3, 3, 3, -1, 25, 25, -1, 28, -1
*/
import java.util.*;
class SmallEleAtRight_Test3Sep18
{
    public static void main(String args[])
    {
	int arr[] = new int [] {8, 58, 71, 18, 31, 32, 63, 92, 43, 3, 91, 93, 25, 80, 28};

	int smallArr[] = new int[arr.length];
	int k = 0;
	for(int i = 0; i< arr.length; i++)
	{  boolean found = false;
	   int small = arr[i];
	    for(int j = i + 1; j<arr.length; j++)
	    {
		if( small > arr[j])
		{   found = true;
		    small = arr[j];		   
		}
	    }
	    if(found)
	        smallArr[k++] = small;
	    else
		smallArr[k++] = -1;

	
	}

	for(int i = 0; i< smallArr.length; i++)
	{
	    System.out.print("  "+smallArr[i]);
	}
    }
}