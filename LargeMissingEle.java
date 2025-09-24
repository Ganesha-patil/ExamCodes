/* Write a Java program to find the largest missing number from an integer array. 
Input Array : 
arr = {3, 7, 1, 9, 4} 
Range: 
From 1 to 9 
All numbers in range: 1 2 3 4 5 6 7 8 9 
Present in array: 1 3 4 7 9 
Missing numbers: 2, 5, 6, 8 
Output : 
8 (This is the largest missing number)
*/

class LargeMissingEle
{
    
    static int checkPresent(int num , int [] a)
    {
	for(int i=0; i<a.length; i++)
	{
	    if(a[i] == num)
	    {
		num = num - 1;
		return checkPresent(num , a);
	    }
	}
	return num;
    }
  
  public static void main(String args[])
  {
     
     int arr[] = new int[]{3, 7, 1, 8, 9, 4};
     int max = arr[0];
     for(int i=0; i<arr.length; i++)
     {
	if(max < arr[i])
	  max = arr[i];
     }
	int ans = checkPresent(max-1,arr);
 	System.out.println("largest missing element : "+ans);
  }
}