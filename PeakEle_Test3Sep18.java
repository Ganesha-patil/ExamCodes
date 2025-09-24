/*Q4. Problem: An element is a peak if it is not smaller than its neighbors. Print any peak element.
•
Input: {10, 20, 15, 2, 23, 90, 67}
•
Output: 20 or 90 (both are peaks).
Concept: Traverse or use binary search for efficient solution.
*/

class PeakEle_Test3Sep18
{
    public static void main(String args[])
    {
	int arr[] = new int[] {10, 20, 15, 2, 23, 90, 67};

     System.out.println(" peak elements are : " );

	for(int i=0; i<arr.length; i++)
	{
	    for(int j = i+1; j<arr.length - 1; j++)
	    {
		if(arr[j] > arr[j-1] && arr[j] > arr[j+1])
		{
		     System.out.print("  "+arr[j]);
		     break;
    		}
		else
		   break;
		
	    }
	}

    }
}