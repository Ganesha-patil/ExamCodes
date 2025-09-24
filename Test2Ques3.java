/*Q3. Write a java program to find the largest missing number from an integer array.
Input Array : arr = {3, 7, 1, 9, 4}
Range: From 1 to 9 All numbers in range: 1 2 3 4 5 6 7 8 9
Present in array: 1 3 4 7 9 Missing numbers: 2, 5, 6, 8
Output : 8 (This is the largest missing number)

try this :2 ,6 ,8 ,4 ,9
*/

import java.util.*;

class Test2Ques3
{

  public static int  getMissing(int [] arr,int max)
  {	int num = max;
	for(int i=0; i<arr.length;i++)
	{
	   if(num == arr[i])
	   {  System.out.println("\t "+num);
	      return getMissing(arr,num-1);
 	   }
	}
	return num;
  }


  public static void main(String args[])
  {
     int arr[] = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9};
     Scanner sc = new Scanner(System.in);
  //   System.out.println("enter elements in aray");
  //     for(int i=0;i<arr.length;i++)
  //    {
	// arr[i] = sc.nextInt();	
  //    }

     int max = arr[0];
     for(int i=0;i<arr.length;i++)
     {
	if(max < arr[i])
	   max = arr[i];
     }
	int result = getMissing(arr,max-1);
	System.out.println("largest missing number :"+result);
sc.close();

  }
}