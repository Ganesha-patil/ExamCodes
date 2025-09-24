/*
Input: nums = [1, 3, -1, -3, 5, 3, 6, 7], k = 3 
Windows and maximums: 
[1, 3, -1]       → 3   
[3, -1, -3]      → 3   
[-1, -3, 5]      → 5   
[-3, 5, 3]       → 5   
[5, 3, 6]        → 6   
[3, 6, 7]        → 7   
Output: [3, 3, 5, 5, 6, 7] 
*/
class MaxFromWindow
{
  public static void main(String args[])
  {
     int arr[] = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
     int k = 3;

	for(int i=0; i<= arr.length-k; i++)//8 - 3 =5
	{
	  int max = arr[i];
	  int start = i ;
	    while( start < i + k)
	    {
		if( arr[start] > max )
		  max = arr[start];
		System.out.print(" "+arr[start]+"  ");
		start++;
	    }
	  System.out.println("      -> "+max);
	}
  }
}